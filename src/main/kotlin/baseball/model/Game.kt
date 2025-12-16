package baseball.model

import camp.nextstep.edu.missionutils.Randoms

class Game() {
    val numbers = mutableListOf<Int>()

    fun generateNumbers() {
        numbers.clear()
        while (numbers.size < 3) {
            val randomNumber = Randoms.pickNumberInRange(1,9)
            if(!numbers.contains(randomNumber)) {
                numbers.add(randomNumber)
            }
        }
    }

    fun calculateNumbers(input: String): Pair<Int, Int> {
        var strike = 0
        var ball = 0

        input.forEachIndexed { index, ch ->
            val number = ch.digitToInt()
            if(numbers[index] == number) strike++
            else if(numbers.contains(number)) ball++
        }

        return Pair(ball, strike)
    }

    fun strikeout() {

    }
}