fun main() {
    // 1. Criar o gerenciador de tarefas
    val taskManager = TaskManager()

    // 2. Adicionar tarefas
    println(taskManager.addTask("Comprar pão"))
    println(taskManager.addTask("Estudar Kotlin"))
    println(taskManager.addTask("Fazer exercícios"))

    // 3. Listar todas as tarefas
    taskManager.listAllTask()

    // 4. Atualizar status da tarefa ID 1
    println(taskManager.updateTaskStatus(1, true))

    // 5. Listar tarefas concluídas
    println("\nTarefas concluídas:")
    val completedTasks = taskManager.getCompletedTasks()
    completedTasks.forEach { task ->
        val (_, title, _, isCompleted, _) = task
        println("($title, $isCompleted)")
    }
}