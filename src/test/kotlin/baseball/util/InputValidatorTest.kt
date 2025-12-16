package baseball.util

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `문자가 포함되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> { InputValidator.validateNumbers("24e") }
    }

    @Test
    fun `3자리가 아니면 예외가 발생한다 - 3자리 미만`() {
        assertThrows<IllegalArgumentException> { InputValidator.validateNumbers("3") }
    }

    @Test
    fun `3자리가 아니면 예외가 발생한다 - 3자리 초과`() {
        assertThrows<IllegalArgumentException> { InputValidator.validateNumbers("35454") }
    }
}