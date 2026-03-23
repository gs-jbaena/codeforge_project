package Enums

enum class Status(val label: String) {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    IN_REVIEW("In Review"),
    COMPLETED("Completed"),
    CANCELED("Canceled")
}