package agh.po.dmp.stats;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Seria gier jednego zawodnika (np. w kolejce albo w sezonie).
 * null w liście = gra nierozegrana (pomijamy), 0 = gra rozegrana z wynikiem 0 (liczymy).
 */
public class GameSeries {

    private final List<Integer> games;

    public GameSeries(List<Integer> games) {
        // List.copyOf nie przyjmuje null, dlatego kopiujemy przez ArrayList
        this.games = Collections.unmodifiableList(new ArrayList<>(games));
    }

    /** Ile gier zawodnik faktycznie zagrał. */
    public int gamesPlayed() {
        int count = 0;
        for (Integer pins : games) {
            if (pins != null) {
                count++;
            }
        }
        return count;
    }

    /** Suma pinów ze wszystkich rozegranych gier. */
    public int totalPins() {
        int sum = 0;
        for (Integer pins : games) {
            if (pins != null) {
                sum += pins;
            }
        }
        return sum;
    }

    /** Średnia: suma pinów / liczba rozegranych gier; 0.0, gdy nie ma gier. */
    public double average() {
        int played = gamesPlayed();
        if (played == 0) {
            return 0.0;
        }
        return (double) totalPins() / played;
    }

    /** Najlepszy wynik albo null, gdy zawodnik nie zagrał żadnej gry. */
    public Integer bestGame() {
        Integer best = null;
        for (Integer pins : games) {
            if (pins != null && (best == null || pins > best)) {
                best = pins;
            }
        }
        return best;
    }
}
