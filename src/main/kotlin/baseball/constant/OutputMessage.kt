package baseball.constant

enum class OutputMessage(val text: String) {
    RESULT_NOTHING("낫싱"),
    RESULT_STRIKE_OUT("3개의 숫자를 모두 맞히셨습니다! 게임 종료"),
    RESULT_GAME_END("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요."),
    GAME_START("숫자 야구 게임을 시작합니다.");

    override fun toString(): String {
        return text
    }
}