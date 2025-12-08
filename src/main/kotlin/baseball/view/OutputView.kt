package baseball.view

import baseball.model.MatchResult
import baseball.model.MatchType

object OutputView {

    fun displayStart() {
        println(OutputMessage.START)
    }

    fun displayNumberPrompt() {
        print(OutputMessage.NUMBER_PROMPT)
    }

    fun displayMatchResult(matchResult: MatchResult) {
        if (matchResult.nothing) {
            println(MatchType.Nothing.label)
            return
        }
        val result = matchResult.result
        println(
            result.entries.filter { it.value > 0 }.joinToString(" ") { "${it.value}${it.key.label}" }
        )
    }

    fun displayEnd() {
        println(OutputMessage.END)
    }

    fun displayRestartPrompt() {
        println(OutputMessage.RESTART_PROMPT)
    }
}
