package com.example.grawkosci;

public class Punktacja {
    public static int oblicz(int[] liczby) {
        int[] wystapienia = new int[7];
        for (int liczba : liczby) {
            wystapienia[liczba]++;
        }
        int punkty = 0;
        for (int i = 1; i <= 6; i++) {
            if (wystapienia[i] >= 2) {
                punkty += i * wystapienia[i];
            }
        }
        return punkty;
    }
}
