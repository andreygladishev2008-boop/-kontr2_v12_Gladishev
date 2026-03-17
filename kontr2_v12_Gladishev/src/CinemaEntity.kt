abstract class CinemaEntity(protected val filmName: String) : CinemaProcess {
    abstract override fun showInfo()
    abstract override suspend fun repeatProfit(count:Int)
    abstract override suspend fun repeatCalculation(count: Int)
}