package com.demacia.cysigns.data

/** How many questions a game has. [count] is null for "every sign in the set". */
enum class QuizLength(val count: Int?) {
    Ten(10),
    Twenty(20),
    Fifty(50),
    All(null),
    ;

    companion object {
        fun fromName(name: String?): QuizLength = entries.firstOrNull { it.name == name } ?: All
    }
}
