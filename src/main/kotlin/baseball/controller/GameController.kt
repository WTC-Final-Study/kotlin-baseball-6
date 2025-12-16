package baseball.controller

import baseball.model.Game

class GameController {
    fun run() {
        val game = startGame()
    }

    private fun startGame(): Game {
        val game = Game()
        game.generateNumbers()
        return game
    }
}