sealed class TaskResult {
    data class Success(val mensagem: String) : TaskResult()
    data class Erro(val error: String) : TaskResult()
}