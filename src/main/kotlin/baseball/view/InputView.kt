package baseball.view

import baseball.constant.InputMessage
import camp.nextstep.edu.missionutils.Console

object InputView {

    fun inputNumbers(text: String): String {
        print(text)
        return Console.readLine()
    }
}