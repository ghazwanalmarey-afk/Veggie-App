package de.syntax_institut.theveggieapp.ui

/**

 * Hilfsfunktion zum Kürzen langer Texte

 * Ist der Text länger als 20 Zeichen, wird er gekürzt und mit "..." ergänzt.

 */
fun String.truncate(maxLength: Int = 20): String {
    return if (this.length > maxLength) {
        this.take(maxLength) + "..."
    } else {
        this
    }
}