package ar.com.premates.domain.repository

interface LoginRepository {
    fun login(usuario: String, password: String): Boolean
}