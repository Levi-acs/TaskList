class TaskManager {
    private val tasks = mutableListOf<Task>()

    // adicionando tarefa
    fun addTask(title: String, description: String? = null): TaskResult {
        return try {

            require(title.isNotBlank()) { "O Titulo não pode estar vazio" }

            val task = Task.create(title, description)
            tasks.add(task)

            TaskResult.Success("Tarefa adicionada com sucesso! ID: ${task.id}")

        } catch (e: IllegalArgumentException) {
            TaskResult.Erro(e.message ?: "Erro ao adicionar tarefa !")
        }


    }

    // listando tarefas
    fun listAllTask() {
        if (tasks.isEmpty()) {
            println("nenhuma tarefa cadastrada")  // vendo se a tarefas cadastradas
            return
        }

        println("\nTarefas:")
        tasks.forEach { task ->
            val (_, title, _, isCompleted, _) = task   // correndo lista de tarefas
            println("$title, $isCompleted")
        }
    }

     // fazendo buscas por ID
    fun findTaskById(id: Int): TaskResult {
        val task = tasks.find { it.id == id }

        return if (task != null) {
            TaskResult.Success("Tarefa econtrada ${task.id}")
        } else {
            TaskResult.Erro("Tarefa com Id $id não econtrada")
        }
    }

    // atualizando status
    fun updateTaskStatus(id: Int, isCompleted: Boolean): TaskResult {
        return try {
            val task = tasks.find { it.id == id }
            require(task != null){"Tarefa com ID $id não existe"}

            task.isCompleted = isCompleted

            TaskResult.Success("Status da tarefa ID $id atualizado para $isCompleted")
        }catch (e: IllegalArgumentException){
            TaskResult.Erro(e.message ?: "Erro ao atualizar tarefa tarefa !")
        }
    }
    // excluindo tarefas
    fun deleteTask(id: Int): TaskResult {
        return try {
            val task = tasks.find { it.id == id }
            require(task != null){" tarefa com o ID $id não existe"}

            tasks.removeIf { it.id == id }

            TaskResult.Success("Tafera ID $id deletado com sucesso!")
        }catch (e: IllegalArgumentException){
            TaskResult.Erro(e.message ?: "Erro ao deletar tarefa !")
        }
    }

    fun FilterTask(completed: Boolean): List<Task>{
        return tasks.filter { it.isCompleted == completed }
    }

    fun getCompletedTasks(): List<Task> = FilterTask(true)
    fun getPendigTasks(): List<Task> = FilterTask(false)

     // convertendo tas em strings formatadas
    fun formatTask(task: Task): String{
        val status = if (task.isCompleted) "✅ Concluída" else "⏳ Pendente"
        return """
            |ID: ${task.id}
            |Título: ${task.title}
            |Descrição: ${task.description ?: "Sem descrição"}
            |Status: $status
            |Criada em: ${task.createdAt}
        """.trimMargin()
    }

    // obtendo contagem de tarefas
    fun getTaskCount(): Int = tasks.size

}