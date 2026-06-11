public class Wyszukiwanie {
    public static int znajdzpaczke(long[] Numer, long Paczkadocelowa) {
        int lewo = 0;
        int prawo = Numer.length - 1;

        while (lewo <= prawo) {
            int mid = lewo + (prawo - lewo) / 2;

            if (Numer[mid] == Paczkadocelowa) {
                return mid;
            }

            if (Numer[mid] < Paczkadocelowa) {
                lewo = mid + 1;
            } else {
                prawo = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        long[] Numer = {
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        };

        long Istniejaca = 9;
        int wynik1 = znajdzpaczke(Numer, Istniejaca);

        if (wynik1 != -1) {
            System.out.println("paczka o numerze " + Istniejaca + " jest w magazynie o indeksie: " + wynik1);
        } else {
            System.out.println("paczka o numerze " + Istniejaca + " nie jest znaleziona.");
        }

        long zgubiona = 22;
        int wynik2 = znajdzpaczke(Numer, zgubiona);

        if (wynik2 != -1) {
            System.out.println("paczka o numerze " + zgubiona + " jest w magazynie o indeksie: " + wynik2);
        } else {
            System.out.println("paczka o numerze " + zgubiona + " nie jest znaleziona.");
        }
    }
}