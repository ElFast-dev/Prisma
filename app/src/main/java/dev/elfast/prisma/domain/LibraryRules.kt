package dev.elfast.prisma.domain

object LibraryRules {
    const val MIN_RATING = 1
    const val MAX_RATING = 10

    fun requireValidRating(rating: Int?) {
        require(rating == null || rating in MIN_RATING..MAX_RATING) {
            "La valoración debe estar entre 1 y 10."
        }
    }

    fun requireValidTitle(title: String) {
        require(title.isNotBlank()) {
            "El título no puede estar vacío."
        }
    }
}
