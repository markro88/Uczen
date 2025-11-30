import java.util.ArrayList;
import java.util.List;

public class Uczen {
    // 1. Pola Prywatne (Hermetyzacja)
    private String imie;
    private String nazwisko;
    private List<Integer> oceny; // Używamy List do przechowywania zmiennej liczby ocen

    // --- 2. Konstruktor ---
    public Uczen(String imie, String nazwisko) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        // Inicjalizujemy listę ocen, aby uniknąć błędu NullPointerException
        this.oceny = new ArrayList<>();
    }

    // --- 3. Metody Dostępowe i Logika (Gettery/Settery) ---

    // Metoda do dodawania ocen (wymagane w zadaniu)
    public void dodajOcene(int ocena) {
        // Możemy sprawdzić, czy ocena jest poprawna, zanim ją dodamy!
        if (ocena >= 1 && ocena <= 6) {
            this.oceny.add(ocena);
            System.out.println("Dodano ocenę: " + ocena);
        } else {
            System.out.println("BŁĄD: Ocena musi być w zakresie 1-6.");
        }
    }

    // Metoda do obliczania średniej ocen (wymagane w zadaniu)
    public double obliczSredniaOcen() {
        if (oceny.isEmpty()) {
            return 0.0; // Zwróć 0, jeśli nie ma ocen, aby uniknąć dzielenia przez zero
        }

        int suma = 0;
        // Pętla for-each do sumowania wszystkich ocen
        for (int ocena : oceny) {
            suma += ocena;
        }

        // Obliczamy i zwracamy średnią (używamy (double) do precyzyjnego dzielenia)
        return (double) suma / oceny.size();
    }

    // Metoda do uzyskania informacji o uczniu (wymagane w zadaniu)
    public String uzyskajInformacje() {
        return "Imię: " + imie +
                "\nNazwisko: " + nazwisko +
                "\nOceny: " + oceny +
                "\nŚrednia Ocen: " + String.format("%.2f", obliczSredniaOcen());
        // String.format("%.2f") formatuje średnią do dwóch miejsc po przecinku
    }

    // Proste Gettery do odczytu imienia i nazwiska (dla pełnej hermetyzacji)
    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }
}