@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val users by viewModel.users.collectAsState()
    val products by viewModel.products.collectAsState()
    val orders by viewModel.orders.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Usuarios", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        users.forEach { user ->
            Text("• ${user.id}: ${user.name}")
        }

        Spacer(Modifier.height(16.dp))

        Text("Productos", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        products.forEach { product ->
            Text("• ${product.id}: ${product.title}")
        }

        Spacer(Modifier.height(16.dp))

        Text("Pedidos", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        orders.forEach { order ->
            Text("• Pedido ${order.id}: user=${order.userId}, product=${order.productId}")
        }
    }
}
