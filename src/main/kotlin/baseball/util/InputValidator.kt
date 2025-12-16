package baseball.util

import baseball.constant.ErrorMessage

object InputValidator {

    fun validateNumbers(input: String) {
        val numbers = input.toIntOrNull()
        require(numbers != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(input.length == 3) { ErrorMessage.INVALID_FORMAT.toString() }
    }

    fun validateResetNumber(input: String) {
        val number = input.toIntOrNull()
        require(number != null) { ErrorMessage.INVALID_RESET_NUMBER.toString() }
        require(number == 1 || number == 2) { ErrorMessage.INVALID_RESET_NUMBER.toString() }
    }
}