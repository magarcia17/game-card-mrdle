class FlywayLikeMigrator(private val context: Context) {

    fun migrate(db: SupportSQLiteDatabase) {
        ensureHistoryTable(db)

        val executed = getExecutedVersions(db)
        val scripts = context.assets.list("migrations")!!
            .filter { it.startsWith("V") }
            .sorted()

        for (file in scripts) {
            val version = extractVersion(file)
            if (version !in executed) {
                val sql = loadSql(file)
                runScript(db, version, file, sql)
            }
        }
    }

    private fun ensureHistoryTable(db: SupportSQLiteDatabase) {
        val sql = loadSql("schema_history.sql")
        db.execSQL(sql)
    }

    private fun getExecutedVersions(db: SupportSQLiteDatabase): Set<Int> {
        val cursor = db.query("SELECT version FROM schema_history")
        val versions = mutableSetOf<Int>()
        while (cursor.moveToNext()) versions.add(cursor.getInt(0))
        cursor.close()
        return versions
    }

    private fun extractVersion(filename: String): Int =
        filename.substringAfter("V").substringBefore("__").toInt()

    private fun loadSql(filename: String): String =
        context.assets.open("migrations/$filename")
            .bufferedReader().use { it.readText() }

    private fun runScript(
        db: SupportSQLiteDatabase,
        version: Int,
        file: String,
        sql: String
    ) {
        db.beginTransaction()
        try {
            sql.split(";")
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .forEach { statement ->
                    db.execSQL(statement)
                }

            db.execSQL(
                "INSERT INTO schema_history(version, description, installed_on) VALUES (?, ?, ?)",
                arrayOf(version, file, System.currentTimeMillis())
            )

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }
}
