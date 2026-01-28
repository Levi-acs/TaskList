import java.time.LocalDateTime

data class Task(
    val id: Int,                                       // campo obrigatorio
    val title: String,                                 // campo obrigatorio
    val description: String? = null,                   // campo opicional pós contem ? pode ser nulo
    var isCompleted: Boolean = false,                  // começa falso e pode ser mudado futuramente a pós efetuar a atividade
    val createdAt: LocalDateTime = LocalDateTime.now()   // data de criação automatica
) {
    companion object {
        private var nextId = 1

         // fazendo gerar o id automaticamente
        fun create(title: String,description: String? = null): Task {
            return Task(
                id = nextId,  // ira pegar o id atual e icrementar
                title = title,
                description = description
                )


        }
    }

}