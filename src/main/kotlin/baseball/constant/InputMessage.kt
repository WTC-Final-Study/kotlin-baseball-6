package baseball.constant

enum class InputMessage(val text: String) {
    RESULT_GAME_END("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요."),
    NUMBER("숫자를 입력해주세요 : ");

    override fun toString(): String {
        return text
    }
}