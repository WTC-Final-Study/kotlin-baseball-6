package baseball.model

data class MatchResult(
    val strike: Int,
    val ball: Int
) {
    val nothing get() = (ball + strike) == 0
    val isEnd get() = strike == 3
}
