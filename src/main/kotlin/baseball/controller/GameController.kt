package baseball.controller

import baseball.constant.OutputMessage
import baseball.model.Game
import baseball.view.OutputView

class GameController {
    fun run() {
        OutputView.printMessage(OutputMessage.GAME_START.toString())
        val game = startGame()
    }

    private fun startGame(): Game {
        val game = Game()
        game.generateNumbers()
        return game
    }
}