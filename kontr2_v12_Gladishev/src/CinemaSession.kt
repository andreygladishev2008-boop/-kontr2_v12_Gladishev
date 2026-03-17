import kotlinx.coroutines.delay

class CinemaSession(
    filmName: String,
    private val sessionTime: String,
    private val ticketPrice: Double,
    private val hall: String,
    private val viewers: Int
) : CinemaEntity(filmName) {
    override fun showInfo() {
        println("Фильм: $filmName")
        println("Сеанс: $sessionTime")
        println("Зал: $hall")
        println("Цена билета: $ticketPrice руб")
        println("Зртелей: $viewers")
        Thread.sleep(1500)
        val total = ticketPrice * viewers
        println("Прибыль за сеанс: ${"%.2f".format(total)} руб\n")
    }
    override suspend fun repeatProfit(count: Int) {
        repeat(count) { i ->
            val total = ticketPrice * viewers
            println("[$filmName] Расчет ${i+1}/$count: прибиль = ${"%.2f".format(total)} руб")
        }
    }
    override suspend fun repeatCalculation(count: Int) {
        repeat (count) { i ->
            delay(1000)
            val total = ticketPrice * viewers
            println("[$filmName] Расчет ${i + 1}/count: прибыль = ${"%.2f".format(total)} руб")
        }
    }
}