package ar.com.premates.domain.usecase

import ar.com.premates.domain.repository.LoginRepository

class LoginUseCase(
    private val repository: LoginRepository
) {
    operator fun invoke(usuario: String, password: String): Boolean =
        repository.login(usuario, password)
}