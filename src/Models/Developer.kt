package Models

import Enums.Role

data class Developer(
    val id: Int,
    val name: String,
    val email: String,
    val role: Role,
    val active: Boolean = true
)