package baseball.controller

import baseball.constant.InputMessage
import baseball.constant.OutputMessage
import baseball.model.Game
import baseball.model.GameStatus
import baseball.util.InputValidator
import baseball.view.InputView
import baseball.view.OutputView

class GameController {
    fun run() {
        OutputView.printMessage(OutputMessage.GAME_START.toString())
        val game = startGame()
        while (true) {
            val numbers = inputAndValidateNumbers()
            val roundResult = game.calculateNumbers(numbers)
            OutputView.printRoundResult(roundResult)
            if (isGameEnd(roundResult.second, game)) break
        }
    }

    private fun startGame(): Game {
        val game = Game()
        game.generateNumbers()
        return game
    }

    private fun inputAndValidateNumbers(): String {
        val numbers = InputView.inputNumbers(InputMessage.NUMBER.toString())
        InputValidator.validateNumbers(numbers)
        return numbers
    }

    private fun isGameEnd(strike: Int, game: Game): Boolean {
        if (strike != 3) return false

        val value = InputView.inputNumbers(InputMessage.RESULT_GAME_END.toString())
        InputValidator.validateResetNumber(value)

        if (value.toInt() == 1) game.generateNumbers()
        else if (value.toInt() == 2) return true
        return false
    }
}