package com.eca.aldia.core.domain.model

/** Categoría para agrupar recordatorios (RF-11). Las iniciales tienen [isBuiltIn] = true. */
data class Category(
    val id: Long = 0L,
    val name: String,
    val isBuiltIn: Boolean = false,
) {
    init {
        require(name.isNotBlank()) { "El nombre de la categoría no puede estar vacío" }
        require(name.length <= MAX_NAME_LENGTH) { "El nombre es muy largo (máx. $MAX_NAME_LENGTH)" }
    }

    companion object {
        const val MAX_NAME_LENGTH = 30
    }
}
