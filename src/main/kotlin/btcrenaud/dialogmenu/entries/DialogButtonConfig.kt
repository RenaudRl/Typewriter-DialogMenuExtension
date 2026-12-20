package btcrenaud.dialogmenu.entries

import com.typewritermc.core.books.pages.Colors
import com.typewritermc.core.entries.Ref
import com.typewritermc.core.extension.annotations.AlgebraicTypeInfo
import com.typewritermc.core.extension.annotations.Help
import com.typewritermc.core.extension.annotations.Max
import com.typewritermc.core.extension.annotations.Min
import com.typewritermc.core.extension.annotations.Placeholder
import com.typewritermc.engine.paper.entry.TriggerableEntry
import com.typewritermc.engine.paper.entry.entries.ConstVar
import com.typewritermc.engine.paper.entry.entries.Var

sealed interface DialogButtonConfig

/** A simple action button executing a command. */
@AlgebraicTypeInfo("action_button", Colors.BLUE, "fa6-solid:arrow-right")
data class ActionButtonConfig(
    @Placeholder
    @Help("Text displayed on the button.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Command executed when the button is clicked.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
) : DialogButtonConfig

/** A button firing Typewriter triggers directly, without going through a command. */
@AlgebraicTypeInfo("trigger_button", Colors.CYAN, "fa6-solid:bolt")
data class TriggerButtonConfig(
    @Placeholder
    @Help("Text displayed on the button.")
    val label: Var<String> = ConstVar(""),
    @Help("Entries triggered when the button is clicked.")
    val triggers: List<Ref<TriggerableEntry>> = emptyList(),
) : DialogButtonConfig

/** Exit button closing the dialog. */
@AlgebraicTypeInfo("exit_button", Colors.RED, "fa6-solid:door-open")
data class ExitButtonConfig(
    @Placeholder
    @Help("Text displayed on the exit button.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Command executed when the exit button is clicked.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
)

/** Text input paired with a confirmation button. */
@AlgebraicTypeInfo("text_input_button", Colors.GREEN, "fa6-solid:keyboard")
data class TextInputButtonConfig(
    @Placeholder
    @Help("Label displayed above the text input.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Key used to insert the value in the command. Default: 'input'.")
    val key: Var<String> = ConstVar(DialogKey.INPUT.key),
    @Placeholder
    @Help("Command template executed when the confirmation button is clicked. Use $(<key>) to insert the value.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
    @Placeholder
    @Help("Label for the confirmation button.")
    val buttonLabel: Var<String> = ConstVar("OK"),
    @Help("Width of the text field, in pixels (1 to 1024).")
    @Min(1)
    @Max(1024)
    val width: Var<Int> = ConstVar(200),
    @Help("Whether the label is shown above the text field.")
    val labelVisible: Var<Boolean> = ConstVar(true),
    @Help("Text already filled in when the dialog opens.")
    val initial: Var<String> = ConstVar(""),
    @Help("Maximum number of characters the player can type. Longer answers sent by a modified client are cut.")
    @Min(1)
    val maxLength: Var<Int> = ConstVar(256),
    @Help("Maximum number of lines. 0 keeps a single-line field unless a height is set.")
    val maxLines: Var<Int> = ConstVar(0),
    @Help("Height of a multiline field, in pixels. 0 lets the client decide.")
    val height: Var<Int> = ConstVar(0),
) : DialogButtonConfig

/** Boolean toggle input. */
@AlgebraicTypeInfo("boolean_button", Colors.PURPLE, "fa6-solid:toggle-on")
data class BooleanButtonConfig(
    @Placeholder
    @Help("Label displayed next to the toggle.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Key used to insert the value in the command. Default: 'boolean'.")
    val key: Var<String> = ConstVar(DialogKey.BOOLEAN.key),
    @Help("Toggle state when the dialog opens.")
    val initial: Var<Boolean> = ConstVar(false),
    @Placeholder
    @Help("Value inserted in the command when the toggle is true.")
    val onTrue: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Value inserted in the command when the toggle is false.")
    val onFalse: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Command template executed when the confirmation button is clicked. Use $(<key>) to insert the value.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
    @Placeholder
    @Help("Label for the confirmation button.")
    val buttonLabel: Var<String> = ConstVar("OK"),
) : DialogButtonConfig

/** Multiple choice input. */
@AlgebraicTypeInfo("multiple_choice_button", Colors.YELLOW, "fa6-solid:list")
data class MultipleChoiceButtonConfig(
    @Placeholder
    @Help("Label displayed above the options.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Key used to insert the selected option in the command. Default: 'choice'.")
    val key: Var<String> = ConstVar(DialogKey.CHOICE.key),
    @Placeholder
    @Help("Comma separated options. Append * to mark the initial option.")
    val options: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Command template executed when the confirmation button is clicked. Use $(<key>) to insert the selected option.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
    @Placeholder
    @Help("Label for the confirmation button.")
    val buttonLabel: Var<String> = ConstVar("OK"),
) : DialogButtonConfig

/** Number range slider input. */
@AlgebraicTypeInfo("number_range_button", Colors.ORANGE, "fa6-solid:sliders")
data class NumberRangeButtonConfig(
    @Placeholder
    @Help("Label displayed above the slider.")
    val label: Var<String> = ConstVar(""),
    @Placeholder
    @Help("Key used to insert the value in the command. Default: 'value'.")
    val key: Var<String> = ConstVar(DialogKey.VALUE.key),
    @Help("Lowest value of the slider.")
    val start: Var<Int> = ConstVar(0),
    @Help("Highest value of the slider. Must be greater than start, otherwise the slider is skipped.")
    val end: Var<Int> = ConstVar(0),
    @Help("Slider value when the dialog opens, clamped to start..end. Leave the default to start at the lowest value.")
    val initial: Var<Int> = ConstVar(Int.MIN_VALUE),
    @Help("Step between two slider values. 0 or less allows any value.")
    val step: Var<Int> = ConstVar(1),
    @Placeholder
    @Help("Command template executed when the confirmation button is clicked. Use $(<key>) to insert the value.")
    val command: Var<String> = ConstVar(""),
    @Help("Whether to execute the command as OP.")
    val asOp: Var<Boolean> = ConstVar(false),
    @Placeholder
    @Help("Label for the confirmation button.")
    val buttonLabel: Var<String> = ConstVar("OK"),
) : DialogButtonConfig


