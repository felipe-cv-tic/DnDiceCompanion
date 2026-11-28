package com.dsa.dndicecompanion

object UserRepository {

    fun getAll(): List<User> = emptyList()

    fun getOneByName(nom: String): User? = null

    fun getOneByEmail(email: String): User? = null

    fun add(user: User) {}

    fun update(user: User) {}

    fun delete(user: User) {}
}
