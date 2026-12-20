package btcrenaud.dialogmenu.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class FillMacrosTest {
    @Test
    fun `replaces every macro with its answer`() {
        val answers = mapOf("name" to "Steve", "amount" to "5")

        val command = fillMacros("give $(name) diamond $(amount)") { answers[it].orEmpty() }

        assertEquals("give Steve diamond 5", command)
    }

    @Test
    fun `unknown macro becomes empty`() {
        assertEquals("say hi", fillMacros("say hi $(missing)") { "" })
    }

    @Test
    fun `typed line breaks cannot split the command`() {
        assertEquals("msg hello op Steve", fillMacros("msg $(input)") { "hello\r\nop Steve" })
    }

    @Test
    fun `typed percent signs cannot form a placeholder`() {
        assertEquals("say player_ip", fillMacros("say $(input)") { "%player_ip%" })
    }

    @Test
    fun `author placeholders around a macro are kept for PlaceholderAPI`() {
        assertEquals("say %objective_gold%", fillMacros("say %objective_$(choice)%") { "gold" })
    }
}

class InputRuleTest {
    @Test
    fun `text is cut to its max length`() {
        assertEquals("abc", InputRule.Text(3).accept("abcdef", null, null))
    }

    @Test
    fun `choice outside the offered options is dropped`() {
        val rule = InputRule.Choice(setOf("red", "blue"))

        assertEquals("red", rule.accept("red", null, null))
        assertNull(rule.accept("@a diamond 64", null, null))
    }

    @Test
    fun `range answer is kept within bounds and text is ignored`() {
        val rule = InputRule.Range(1, 10)

        assertEquals("10", rule.accept(null, null, 64f))
        assertNull(rule.accept("@a", null, null))
    }

    @Test
    fun `toggle maps to its configured values only`() {
        val rule = InputRule.Toggle("on", "off")

        assertEquals("off", rule.accept(null, false, null))
        assertNull(rule.accept("anything", null, null))
    }
}
