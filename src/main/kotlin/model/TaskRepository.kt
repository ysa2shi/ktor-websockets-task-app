package model

object TaskRepository {
    private val tasks: MutableList<Task> =
        mutableListOf(
            Task("cleaning", "Clean the house", Priority.Low),
            Task("gardening", "Mow the lawn", Priority.Medium),
            Task("shopping", "Buy the groceries", Priority.High),
            Task("painting", "Paint the fence", Priority.Medium),
        )

    fun allTasks(): List<Task> = tasks

    fun taskByPriority(priority: Priority): List<Task> = tasks.filter {
        it.priority == priority
    }

    fun taskByName(name: String): Task? = tasks.find {
        it.name.equals(name, ignoreCase = true)
    }

    fun addTask(task: Task) {
        if (taskByName(task.name) != null) {
            throw IllegalStateException("Cannot duplicate task names!")
        }
        tasks.add(task)
    }

    fun removeTask(name: String): Boolean {
        return tasks.removeIf { it.name == name }
    }
}