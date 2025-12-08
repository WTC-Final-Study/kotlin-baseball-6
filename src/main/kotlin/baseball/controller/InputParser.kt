package baseball.controller

object InputParser {

    fun parseNumbers(input: String): List<Int> {
        require(input.isNotBlank())

        return input
            .replace(" ", "")
            .toList()
            .map {
                requireNotNull(it.digitToIntOrNull())
            }
    }

    fun parseRestart(input: String): Boolean {
        require(input.isNotBlank())
        val parsed = requireNotNull(input.toIntOrNull())
        require(parsed == 1 || parsed == 2)
        return parsed == 1
    }
}
