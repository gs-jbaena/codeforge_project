package Enums

enum class Priority(val level: Int, val icon: String) {
    CRITICAL(1, "🔥"),
    HIGH(2, "⚠️"),
    MEDIUM(3, "📌"),
    LOW(4, "✅")
}