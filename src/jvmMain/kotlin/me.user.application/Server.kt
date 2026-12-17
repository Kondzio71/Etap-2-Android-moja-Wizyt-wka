fun obliczGodziny(godzinyTygodniowo: Int, liczbaTygodni: Int): Int {
    return godzinyTygodniowo * liczbaTygodni
}

fun main() {
    val imie = "Jan"
    val klasa = "4TI"
    val kierunek = "Technik Informatyk"

    println("=== DANE UCZNIA ===")
    println("Imię: $imie")
    println("Klasa: $klasa")
    println("Kierunek: $kierunek")

    val wynik1 = obliczGodziny(30, 10)
    val wynik2 = obliczGodziny(35, 15)

    println()
    println("=== WYNIKI ===")
    println("Zestaw 1: $wynik1 godzin")
    println("Zestaw 2: $wynik2 godzin")
}