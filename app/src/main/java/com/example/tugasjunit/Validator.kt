package com.example.tugasjunit

class Validator {
    // Fungsi 1: Cek apakah input email mengandung '@'
    fun validateEmail(email: String): Boolean {
        return email.contains("@")
    }

    // Fungsi 2: Cek apakah password minimal 6 karakter
    fun validatePassword(password: String): Boolean {
        return password.length >= 6
    }
}