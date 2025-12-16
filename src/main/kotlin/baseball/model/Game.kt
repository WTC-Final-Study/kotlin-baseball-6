package baseball.model

import camp.nextstep.edu.missionutils.Randoms

class Game {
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
}