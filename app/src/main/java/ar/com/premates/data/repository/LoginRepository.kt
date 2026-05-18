package ar.com.premates.data.repository

import ar.com.premates.domain.repository.LoginRepository

class LoginRepositoryInMemoryImpl : LoginRepository {
    override fun login(usuario: String, password: String): Boolean =
        usuario == "admin" && password == "123456"
}