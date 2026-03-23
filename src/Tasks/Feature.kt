package Tasks

import Enums.Priority
import Models.Task

class Feature(
    id: Int,
    title: String,
    shortDescription: String,
    priority: Priority,
    val userStory: String,
    val estimatedPoints: Int
) : Task(id, title, shortDescription, priority) {

    override fun description(): String {
        return "Feature ($estimatedPoints pts): $shortDescription | $userStory"
    }
}