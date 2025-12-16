package baseball.util

import baseball.constant.ErrorMessage

object InputValidator {

    fun validateNumbers(input: String){
        val numbers = input.toIntOrNull()
        require(numbers != null) { ErrorMessage.INVALID_FORMAT.toString() }
    }
}