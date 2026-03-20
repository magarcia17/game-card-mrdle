@Entity
data class Order(
    @PrimaryKey val id: Int,
    val userId: Int,
    val productId: Int
)
