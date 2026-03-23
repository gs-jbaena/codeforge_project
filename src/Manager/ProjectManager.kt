package Manager

import Enums.Priority
import Enums.Status
import Models.Developer
import Models.Task
import Tasks.Bug
import Tasks.Feature
import Tasks.Improvement

class ProjectManager(val projectName: String) {

    private val tasks: MutableList<Task> = mutableListOf()
    private val team: MutableMap<Int, Developer> = mutableMapOf()
    private var nextTaskId = 1

    fun addDeveloper(dev: Developer) {
        team[dev.id] = dev
    }

    fun findDeveloper(id: Int): Developer? {
        return team[id]
    }

    fun addBug(title: String, desc: String, priority: Priority,
               steps: String, severity: String): Bug {
        val bug = Bug(nextTaskId++, title, desc, priority, steps, severity)
        tasks.add(bug)
        return bug
    }

    fun addFeature(title: String, desc: String, priority: Priority,
                   story: String, points: Int): Feature {
        val feature = Feature(nextTaskId++, title, desc, priority, story, points)
        tasks.add(feature)
        return feature
    }

    fun addImprovement(title: String, desc: String, priority: Priority,
                       area: String): Improvement {
        val improvement = Improvement(nextTaskId++, title, desc, priority, area)
        tasks.add(improvement)
        return improvement
    }

    fun changeStatus(taskId: Int, newStatus: Status) {
        tasks.find { it.id == taskId }?.let {
            it.status = newStatus
        } ?: println("Models.Task not found")
    }

    // Higher-order functions

    fun tasksByStatus(status: Status) =
        tasks.filter { it.status == status }

    fun getBugs() = tasks.filterIsInstance<Bug>()

    fun tasksByPriority() =
        tasks.sortedBy { it.priority.level }

    fun tasksGroupedByStatus() =
        tasks.groupBy { it.status }

    fun countByPriority(p: Priority) =
        tasks.count { it.priority == p }

    fun hasCriticalTasks() =
        tasks.any { it.priority == Priority.CRITICAL && it.status != Status.COMPLETED }

    fun tasksSummary() =
        tasks.map { "${it.id} - ${it.title}" }

    fun generateReport() {
        println("=== REPORT ===")
        println("Total tasks: ${tasks.size}")
        println("Total team members: ${team.size}")

        println("\nBy status:")
        tasks.groupBy { it.status }.forEach {
            println("${it.key}: ${it.value.size}")
        }

        println("\nBy priority:")
        Priority.values().forEach {
            println("$it: ${countByPriority(it)}")
        }

        println("\nBugs: ${tasks.filterIsInstance<Bug>().size}")
        println("Features: ${tasks.filterIsInstance<Feature>().size}")

        if (hasCriticalTasks()) {
            println("⚠️ There are critical pending tasks")
        }

        println("\nSorted by priority:")
        tasksByPriority().forEach {
            println(it.title)
        }

        println("\nSummary:")
        tasksSummary().forEachIndexed { i, s ->
            println("${i + 1}. $s")
        }

        val totalPoints = tasks.filterIsInstance<Feature>()
            .map { it.estimatedPoints }
            .sum()

        println("\nTotal feature points: $totalPoints")
    }
}