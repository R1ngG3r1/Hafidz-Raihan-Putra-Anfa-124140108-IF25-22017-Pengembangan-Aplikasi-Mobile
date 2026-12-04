package com.itera.pam.p11.latihan

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

// Hands-on 1: Unit Test Dasar — Counter (Arrange-Act-Assert)
// Tugas: lengkapi 3 test di bawah mengikuti pola AAA.
// Jalankan lewat IDE (klik ikon ▶️ di sebelah class/fun) atau
// `./gradlew :composeApp:desktopTest`.
class CounterTest {
    @Test
    fun incrementMenambahNilaiCounter() {
        // Arrange
        val counter = Counter()
        // Act
        counter.increment()
        counter.increment()
        // Assert
        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakBolehMembuatNilaiDiBawahNol() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        val counter = Counter()
        repeat(3) { counter.increment() }
        counter.reset()
        assertEquals(0, counter.value.value)
    }
}
