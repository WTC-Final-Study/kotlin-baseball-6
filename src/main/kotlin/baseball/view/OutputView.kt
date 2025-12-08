package baseball.view

object OutputView {

    fun displayStart() {
        println(OutputMessage.START)
    }

    fun displayNumberPrompt() {
        print(OutputMessage.NUMBER_PROMPT)
    }

    fun displayMatchResult(result: String) {
        println(result)
    }

    fun displayEnd() {
        println(OutputMessage.END)
    }

    fun displayRestartPrompt() {
        println(OutputMessage.RESTART_PROMPT)
    }
}
