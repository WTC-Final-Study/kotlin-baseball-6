package baseball.controller

import baseball.constant.OutputMessage
import baseball.model.Game
import baseball.model.GameStatus
import baseball.util.InputValidator
import baseball.view.InputView
import baseball.view.OutputView

class GameController {
    fun run() {
        OutputView.printMessage(OutputMessage.GAME_START.toString())
        var status = GameStatus.START
        val game = startGame()
        while (status == GameStatus.START) {
            val numbers = inputAndValidateNumbers()
            val roundResult = game.calculateNumbers(numbers)
            OutputView.printRoundResult(roundResult)
            if(roundResult.first == 3) {

            }
        }
    }

    private fun startGame(): Game {
        val game = Game()
        game.generateNumbers()
        return game
    }

    private fun inputAndValidateNumbers(): String {
        val numbers = InputView.inputNumbers()
        InputValidator.validateNumbers(numbers)
        return numbers
    }
}