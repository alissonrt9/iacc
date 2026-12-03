package com.example.data.model

enum class TheoryCluster(
    val id: String,
    val title: String,
    val shortTitle: String,
    val description: String
) {
    ECONOMY_CONTRACTS(
        id = "economy",
        title = "Economia & Contratos",
        shortTitle = "Economia",
        description = "Incentivos, agência, divulgação e mercado informacional"
    ),
    SOCIETY_INSTITUTIONS(
        id = "society",
        title = "Sociedade & Instituições",
        shortTitle = "Instituições",
        description = "Legitimidade, isomorfismo, stakeholders e socioambiental"
    ),
    ORGANIZATION_BEHAVIOR(
        id = "organization",
        title = "Organização & Cultura",
        shortTitle = "Organização",
        description = "Contingência, racionalidade limitada, cultura e estruturação"
    ),
    CRITICAL_EVOLUTIONARY(
        id = "critical",
        title = "Crítica & Evolução",
        shortTitle = "Crítica",
        description = "Economia política, poder e evolução de rotinas contábeis"
    )
}

enum class StudyStatus(val storageKey: String, val label: String) {
    NOT_STARTED("not_started", "A estudar"),
    REVIEWING("reviewing", "Em revisão"),
    MASTERED("mastered", "Dominada");

    companion object {
        fun fromKey(key: String?): StudyStatus =
            entries.firstOrNull { it.storageKey == key } ?: NOT_STARTED
    }
}

enum class FlashcardRating(val score: Int, val label: String) {
    AGAIN(1, "Rever"),
    GOOD(2, "Bom"),
    MASTERED(3, "Dominei")
}

data class TheoryContent(
    val id: Int,
    val title: String,
    val cluster: TheoryCluster,
    val authorsAndYear: String,
    val executiveSummary: String,
    val coreIdea: String,
    val accountingApplication: String,
    val practicalExample: String,
    val keyConcepts: List<String>
)

data class FlashcardItem(
    val id: Int,
    val theoryId: Int,
    val theoryTitle: String,
    val cluster: TheoryCluster,
    val prompt: String,
    val correctOption: String,
    val distractors: List<String>,
    val directAnswer: String,
    val whyOthersAreWrong: String,
    val practicalExample: String
)

data class QuizQuestionItem(
    val id: Int,
    val theoryId: Int,
    val theoryTitle: String,
    val cluster: TheoryCluster,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class TheoryWithProgress(
    val theory: TheoryContent,
    val status: StudyStatus,
    val isBookmarked: Boolean,
    val masteredCardsCount: Int,
    val totalCardsCount: Int
)

data class FlashcardWithProgress(
    val card: FlashcardItem,
    val masteryScore: Int,
    val reviewCount: Int
)
