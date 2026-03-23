package Interfaces

import Models.Developer

interface Assignable {
    fun assignTo(developer: Developer)
    fun unassign()

    fun isAssigned(): Boolean {
        return false
    }
}