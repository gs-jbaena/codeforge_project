package Tasks

import Enums.Priority
import Models.Task

class Bug(
    id: Int,
    title: String,
    shortDescription: String,
    priority: Priority,
    val reproductionSteps: String,
    val severity: String
) : Task(id, title, shortDescription, priority) {

    override fun description(): String {
        return "Bug [$severity]: $shortDescription | Steps: $reproductionSteps"
    }
}