import Enums.Priority

class Improvement(
    id: Int,
    title: String,
    shortDescription: String,
    priority: Priority,
    val affectedArea: String
) : Task(id, title, shortDescription, priority) {

    override fun description(): String {
        return "Improvement in [$affectedArea]: $shortDescription"
    }
}