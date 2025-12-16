package baseball.constant

enum class OutputMessage(val text: String) {
    RESULT_NOTHING("낫싱"),
    GAME_START("숫자 야구 게임을 시작합니다.");

    override fun toString(): String {
        return text
    }
}