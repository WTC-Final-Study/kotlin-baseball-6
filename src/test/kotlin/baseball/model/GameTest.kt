package baseball.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class GameTest {

    @Test
    fun `1-9 랜덤 3자리 수 생성`() {
        val game = Game()
        game.generateNumbers()
        val numbers = game.numbers

        assertEquals(3, numbers.size)
        assertTrue(numbers.all { it in 1..9 })
        assertEquals(3, numbers.distinct().size)
    }
}