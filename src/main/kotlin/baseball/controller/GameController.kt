package baseball.controller

import baseball.constant.OutputMessage
import baseball.model.Game
import baseball.view.InputView
import baseball.view.OutputView

class GameController {
    fun run() {
        OutputView.printMessage(OutputMessage.GAME_START.toString())
        val game = startGame()
        val numbers = inputNumbers()
    }

    private fun startGame(): Game {
        val game = Game()
        game.generateNumbers()
        return game
    }

    private fun inputNumbers(): String {
        val numbers = InputView.inputNumbers()
        return numbers
    }
}