package com.example.tugasjunit

/* * PENJELASAN (VALIDATOR):
 * Class ini berfungsi sebagai objek pembantu untuk memvalidasi input pengguna.
 * 1. validateEmail: Memastikan string yang dimasukkan memiliki karakter '@'.
 * 2. validatePassword: Memastikan panjang string minimal adalah 6 karakter.
 * Class ini akan diuji menggunakan Local Unit Test.
 */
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