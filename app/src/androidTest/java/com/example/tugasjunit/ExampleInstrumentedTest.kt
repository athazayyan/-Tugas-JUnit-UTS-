package com.example.tugasjunit

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.junit.Rule
import org.junit.Test

/* * PENJELASAN UNIT TEST CASE (INSTRUMENTAL TEST):
 * 1. checkActivityIsVisible: Memastikan MainActivity berhasil dijalankan dan layout utama
 * (dengan ID 'main') terlihat oleh user.
 * 2. checkHelloWorldIsDisplayed: Memastikan teks default "Hello World!" tampil di layar
 * saat aplikasi pertama kali dibuka.
 * 3. testEmailInput: Hanya Memastikan tampil di layar dan menerima inputan (di sini bentuknya klik)
 *
 */
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun checkActivityIsVisible() {
        // 'main' adalah ID default di layout activity_main.xml
        onView(withId(R.id.main)).check(matches(isDisplayed()))
    }

    @Test
    fun testEmailInput() {
        // Mengetik teks "atha@gmail.com" ke EditText dengan ID et_email
        onView(withId(R.id.et_email)).perform(typeText("atha@gmail.com"), closeSoftKeyboard())
        // Klik tombol validate
        onView(withId(R.id.btn_validate)).perform(click())
        onView(withText("Email Valid")).check(matches(isDisplayed()))
    }
}