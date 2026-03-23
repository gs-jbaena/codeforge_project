package Models

import Enums.Priority
import Enums.Status
import Interfaces.Assignable

abstract class Task(
    val id: Int,
    val title: String,
    val shortDescription: String,
    val priority: Priority,
    var status: Status = Status.PENDING
) : Assignable {

    var assignedTo: Developer? = null
    val comments: MutableList<Comment> = mutableListOf()

    override fun assignTo(developer: Developer) {
        assignedTo = developer
        if (status == Status.PENDING) {
            status = Status.IN_PROGRESS
        }
    }

    override fun unassign() {
        val name = assignedTo?.name ?: "no one"
        println("Unassigning task from $name")
        assignedTo = null
    }

    override fun isAssigned(): Boolean {
        return assignedTo != null
    }

    fun addComment(comment: Comment) {
        comments.add(comment)
    }

    abstract fun description(): String

    fun showSummary() {
        println("ID: $id | $title")
        println("Status: ${status.label} | Priority: ${priority.icon}")

        assignedTo?.let {
            println("Assigned to: ${it.name}")
        } ?: println("Unassigned")

        println("Comments: ${comments.size}")
        println("---------------------------")
    }
}