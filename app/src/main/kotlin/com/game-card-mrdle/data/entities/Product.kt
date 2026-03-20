@Entity
data class Product(
    @PrimaryKey val id: Int,
    val title: String
)
