import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.*
fun main() = runBlocking {
    val sessions = arrayOf(
        CinemaSession("", "", 0.0, "", 0),
        CinemaSession("", "", 0.0, "", 0),
        CinemaSession("", "", 0.0, "", 0)
    )
    println("Введите данные о 3 киносеансах:")
    for (i in sessions.indices){
        println("\nСеанс ${i+1}")
        print(" Название фильма: ")
        val film = readln()
        print(" Время сеанса (ч): ")
        val time = readln()
        print(" Зал: ")
        val hall = readln()
        print(" Стоимость билета (руб): ")
        val price = readln().toDouble()
        print(" Количество зрителей: ")
        val viewers = readln().toInt()
        sessions[i] = CinemaSession(film, time, price, hall, viewers)
    }
    println("\nИнформация по сеансам\n")
    for (s in sessions) {
        s.showInfo()
    }
    print("Сколько раз повторить расчет прибыли? ")
    val n = readln().toInt()
    println("Запуск программы")
    val jobs = sessions.map {session ->
        launch {
            session.repeatCalculation(n)
        }
    }
    jobs.forEach {it.join() }
    println("\nпрограмма завершена.")
}