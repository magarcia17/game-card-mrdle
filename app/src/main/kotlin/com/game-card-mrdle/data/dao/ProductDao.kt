@Dao
interface ProductDao {
    @Query("SELECT * FROM Product")
    fun getAll(): List<Product>
}
