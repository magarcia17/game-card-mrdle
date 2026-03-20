@Entity
data class User(
    @PrimaryKey val id: Int,
    val name: String
)