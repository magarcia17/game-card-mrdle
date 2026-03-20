@Dao
interface OrderDao {
    @Query("SELECT * FROM `Order`")
    fun getAll(): List<Order>
}
