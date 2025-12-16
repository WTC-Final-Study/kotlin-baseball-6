package baseball.view

import baseball.constant.OutputMessage

object OutputView {

    fun printMessage(message: String) {
        println(message)
    }

    fun printRoundResult(result: Pair<Int, Int>) {
        val strike = result.first
        val ball = result.second

        if(strike == 0 && ball == 0) println(OutputMessage.RESULT_NOTHING.toString())
        else {
            println("${ball}볼 ${strike}스트라이크")
            if(strike == 3) {
                println(OutputMessage.RESULT_STRIKE_OUT.toString())
                println(OutputMessage.RESULT_GAME_END.toString())
            }
        }
    }
}