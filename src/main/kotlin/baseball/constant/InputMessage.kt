package baseball.constant

enum class InputMessage(val text: String) {
    NUMBER("숫자를 입력해주세요 : ");

    override fun toString(): String {
        return text
    }
}