import Enums.Priority
import Enums.Role
import Enums.Status
import Manager.ProjectManager
import Models.Comment
import Models.Developer

fun main() {

    val manager = ProjectManager("Mobile App v2.0")

    // Developers
    val dev1 = Developer(1, "John", "john@mail.com", Role.BACKEND)
    val dev2 = Developer(2, "Anna", "anna@mail.com", Role.FRONTEND)
    val dev3 = Developer(3, "Luis", "luis@mail.com", Role.QA)
    val dev4 = Developer(4, "Sofia", "sofia@mail.com", Role.FULLSTACK)

    manager.addDeveloper(dev1)
    manager.addDeveloper(dev2)
    manager.addDeveloper(dev3)
    manager.addDeveloper(dev4)

    // Data class demo
    println(dev1)
    val copy = dev1.copy(active = false)
    println(copy)

    val (id, name, email, role, active) = dev1
    println("$id $name $email $role $active")

    // Tasks
    val bug1 = manager.addBug("Login fails", "Login error", Priority.CRITICAL, "Open app", "High")
    val bug2 = manager.addBug("Crash", "App crashes", Priority.HIGH, "Click button", "Medium")

    val f1 = manager.addFeature("Register", "New register", Priority.MEDIUM, "As a user...", 5)
    val f2 = manager.addFeature("Profile", "Edit profile", Priority.HIGH, "As a user...", 8)
    val f3 = manager.addFeature("Notifications", "Push system", Priority.LOW, "As a user...", 3)

    val m1 = manager.addImprovement("UI", "Improve UI", Priority.MEDIUM, "Frontend")
    val m2 = manager.addImprovement("DB", "Optimize queries", Priority.HIGH, "Backend")

    // Assign tasks
    bug1.assignTo(dev1)
    bug2.assignTo(dev2)
    f1.assignTo(dev3)
    f2.assignTo(dev4)
    m1.assignTo(dev1)

    // Comments
    bug1.addComment(Comment("QA", "Reproduced", "2026"))
    f1.addComment(Comment("PM", "High priority", "2026"))

    // Change status
    manager.changeStatus(1, Status.IN_REVIEW)
    manager.changeStatus(2, Status.COMPLETED)
    manager.changeStatus(3, Status.IN_PROGRESS)

    // Summaries
    bug1.showSummary()
    f1.showSummary()
    m1.showSummary()

    // Unassign
    bug1.unassign()
    println("Assigned? ${bug1.isAssigned()}")

    // Queries
    println(manager.tasksByStatus(Status.IN_PROGRESS))
    println(manager.getBugs())
    println(manager.tasksByPriority())
    println(manager.tasksGroupedByStatus())
    println(manager.countByPriority(Priority.HIGH))
    println(manager.hasCriticalTasks())
    println(manager.tasksSummary())

    // Final report
    manager.generateReport()
}