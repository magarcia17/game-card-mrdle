class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.getInstance(this)
        val viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(db) as T
                }
            }
        )[HomeViewModel::class.java]

        setContent {
            MaterialTheme {
                HomeScreen(viewModel)
            }
        }
    }
}
