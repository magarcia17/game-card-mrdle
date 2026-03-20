@Dao
interface UserDao {
    @Query("SELECT * FROM User")
    fun getAll(): List<User>
}
