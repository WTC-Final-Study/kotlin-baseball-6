package baseball.model

import camp.nextstep.edu.missionutils.Randoms

class ResultCalculator {
    private val computer = createNumbers()

    private fun createNumbers(): List<Int> {
        val numbers = mutableListOf<Int>()
        while (numbers.size < 3) {
            val randomNumber = Randoms.pickNumberInRange(1, 9)
            if (!numbers.contains(randomNumber)) {
                numbers.add(randomNumber)
            }
        }

        return numbers
    }

    fun getMatchResult(user: List<Int>): MatchResult {
        validNumber(user)

        var strike = 0
        for (i in 0 until 3) {
            if (user[i] == computer[i]) strike++
        }
        val ball = user.count { computer.contains(it) } - strike

        return MatchResult(
            mapOf(MatchType.Ball to ball, MatchType.Strike to strike)
        )
    }

    private fun validNumber(user: List<Int>) {
        require(user.distinct().size == 3)
        require(!user.contains(0))
    }
}
