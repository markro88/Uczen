public class TestUczen {
    public static void main(String[] args) {

        // 1. Utworzenie obiektu Uczen za pomocą konstruktora
        Uczen uczeń1 = new Uczen("Anna", "Nowak");

        System.out.println("--- PRZYPADEK 1: UCZEŃ Z OCENAMI ---");

        // 2. Dodawanie ocen (użycie metody z logiką walidacji)
        uczeń1.dodajOcene(5);
        uczeń1.dodajOcene(4);
        uczeń1.dodajOcene(6);
        uczeń1.dodajOcene(3);

        // Próba dodania niepoprawnej oceny
        uczeń1.dodajOcene(10);

        System.out.println("\n--- WYNIKI DLA " + uczeń1.getImie() + " ---");

        // 3. Wyświetlenie informacji i średniej
        System.out.println(uczeń1.uzyskajInformacje());

        // --- PRZYPADEK 2: UCZEŃ BEZ OCEN ---
        Uczen uczeń2 = new Uczen("Marek", "Zieliński");
        System.out.println("\n--- WYNIKI DLA " + uczeń2.getImie() + " ---");
        System.out.println(uczeń2.uzyskajInformacje()); // Średnia powinna być 0.0
    }
}