package btcrenaud.dialogmenu.util

import com.typewritermc.engine.paper.extensions.placeholderapi.parsePlaceholders
import com.typewritermc.engine.paper.logger
import com.typewritermc.engine.paper.plugin
import io.papermc.paper.dialog.DialogResponseView
import io.papermc.paper.registry.data.dialog.action.DialogAction
import net.kyori.adventure.text.event.ClickCallback
import org.bukkit.entity.Player
import kotlin.math.roundToInt

private val macroRegex = Regex("\\$\\(([^\\)]+)\\)")
private val unsafeAnswerChars = Regex("[\\r\\n%]+")

/**
 * What the server accepts for one dialog input. The client sends the answers, so a
 * modified client could send anything for any key: an answer outside its rule
 * becomes empty.
 */
sealed interface InputRule {
    data class Text(val maxLength: Int) : InputRule
    data class Toggle(val onTrue: String, val onFalse: String) : InputRule
    data class Choice(val ids: Set<String>) : InputRule
    data class Range(val start: Int, val end: Int) : InputRule
}

/** Returns the value inserted for this input, or null when the client sent something the input cannot produce. */
internal fun InputRule.accept(text: String?, flag: Boolean?, number: Float?): String? = when (this) {
    is InputRule.Text -> text?.take(maxLength)
    is InputRule.Toggle -> flag?.let { if (it) onTrue else onFalse }
    is InputRule.Choice -> text?.takeIf { it in ids }
    is InputRule.Range -> number?.roundToInt()?.coerceIn(start, end)?.toString()
}

/**
 * Builds a dialog action that resolves `$(key)` macros against the dialog
 * response and executes the resulting command as the clicking player.
 *
 * Answers are checked against their [InputRule] and stripped of `%` and line
 * breaks before insertion, so text typed by a player can neither form a
 * PlaceholderAPI placeholder nor split the command. Placeholders written by the
 * author, including ones built around a macro such as `%objective_$(choice)%`,
 * are resolved after insertion.
 * The command is dispatched on the player's scheduler so it is safe on both
 * Paper and Folia regardless of which thread delivers the dialog response.
 */
fun commandAction(
    command: String?,
    asOp: Boolean,
    rules: Map<String, InputRule>,
    clickOptions: ClickCallback.Options,
    onDone: (Player) -> Unit,
): DialogAction {
    val template = command?.trim().orEmpty()
    return DialogAction.customClick({ response: DialogResponseView, audience ->
        val player = audience as? Player ?: return@customClick
        if (template.isBlank()) {
            onDone(player)
            return@customClick
        }
        val withAnswers = fillMacros(template) { key -> rules[key]?.let { response.answer(key, it) }.orEmpty() }

        player.scheduler.run(plugin, { _ ->
            val parsed = withAnswers.parsePlaceholders(player).trim()
            if (parsed.isNotBlank()) player.runCommand(parsed, asOp)
            onDone(player)
        }, null)
    }, clickOptions)
}

/** Replaces every `$(key)` with its answer, minus the characters that could form a placeholder or split the command. */
internal fun fillMacros(template: String, answerOf: (String) -> String): String =
    macroRegex.replace(template) { answerOf(it.groupValues[1]).replace(unsafeAnswerChars, " ").trim() }.trim()

private fun DialogResponseView.answer(key: String, rule: InputRule): String? =
    rule.accept(getText(key), getBoolean(key), getFloat(key))

private fun Player.runCommand(command: String, asOp: Boolean) {
    val wasOp = isOp
    try {
        if (asOp && !wasOp) isOp = true
        performCommand(command)
    } catch (e: Exception) {
        logger.warning("Dialog command '$command' failed for $name: ${e.message}")
    } finally {
        if (asOp && !wasOp) isOp = false
    }
}
