package Interfaces

import Developer

interface Assignable {
    fun assignTo(developer: Developer)
    fun unassign()

    fun isAssigned(): Boolean {
        return false
    }
}