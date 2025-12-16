package baseball.view

import baseball.constant.OutputMessage

object OutputView {

    fun printMessage(message: String) {
        println(message)
    }

    fun printRoundResult(result: Pair<Int, Int>) {
        val ball = result.first
        val strike = result.second

        if (strike == 0 && ball == 0) println(OutputMessage.RESULT_NOTHING.toString())
        else if (strike == 0) println("${ball}볼")
        else if (ball == 0) println("${strike}스트라이크")
        else println("${ball}볼 ${strike}스트라이크")

        if (strike == 3) {
            println(OutputMessage.RESULT_STRIKE_OUT.toString())
        }
    }
}