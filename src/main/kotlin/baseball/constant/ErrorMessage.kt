package baseball.constant

enum class ErrorMessage(val text: String) {
    INVALID_RESET_NUMBER("숫자 1 또는 2를 입력해주세요"),
    INVALID_FORMAT("3자리 숫자만 입력해 주세요.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}