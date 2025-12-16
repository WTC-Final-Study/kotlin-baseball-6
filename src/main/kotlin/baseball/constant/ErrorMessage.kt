package baseball.constant

enum class ErrorMessage(val text: String) {
    INVALID_FORMAT("3자리 숫자만 입력해 주세요.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}