package com.filkom.mycv2.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    var nim = mutableStateOf("")
    var nama = mutableStateOf("")
    var email = mutableStateOf("")
    var alamat = mutableStateOf("")
    var password = mutableStateOf("")

    fun daftar(nimInput: String, namaInput: String, emailInput: String, alamatInput: String) {
        nim.value = nimInput
        nama.value = namaInput
        email.value = emailInput
        alamat.value = alamatInput
    }

    fun login(emailInput: String, passwordInput: String) {
        email.value = emailInput
        password.value = passwordInput
    }
}
