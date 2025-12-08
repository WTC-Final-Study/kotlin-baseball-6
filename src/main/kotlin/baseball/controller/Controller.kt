package baseball.controller

import baseball.model.ResultCalculator
import baseball.view.InputView
import baseball.view.OutputView

class Controller {
    private lateinit var calculator: ResultCalculator
    fun run() {
        do {
            calculator = ResultCalculator()
            playGame()
        } while (getRestart())
    }

    private fun playGame() {
        OutputView.displayStart()
        while(true){
            if(playRound()) break
        }
        OutputView.displayEnd()
    }

    private fun playRound(): Boolean {
        val numbers = getNumbers()
        val result = calculator.getMatchResult(numbers)
        OutputView.displayMatchResult(result)

        return result.isEnd
    }

    private fun getNumbers(): List<Int> {
        OutputView.displayNumberPrompt()
        val input = InputView.read()
        return InputParser.parseNumbers(input)
    }

    private fun getRestart(): Boolean {
        OutputView.displayRestartPrompt()
        val input = InputView.read()
        return InputParser.parseRestart(input)
    }
}
