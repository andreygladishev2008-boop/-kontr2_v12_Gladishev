interface CinemaProcess {
    fun showInfo()
    suspend fun repeatProfit(count: Int)
    suspend fun repeatCalculation(count: Int)
}