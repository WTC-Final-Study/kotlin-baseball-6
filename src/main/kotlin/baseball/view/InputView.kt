package baseball.view

import baseball.constant.InputMessage
import camp.nextstep.edu.missionutils.Console

object InputView {

    fun inputNumbers(): String {
        print(InputMessage.NUMBER.toString())
        return Console.readLine()
    }
}