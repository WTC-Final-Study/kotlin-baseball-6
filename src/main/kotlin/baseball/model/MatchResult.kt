package baseball.model

data class MatchResult(
    val result: Map<MatchType, Int>,
) {
    val nothing get() = result.values.sum() == 0
    val isEnd get() = result[MatchType.Strike] == 3
}
