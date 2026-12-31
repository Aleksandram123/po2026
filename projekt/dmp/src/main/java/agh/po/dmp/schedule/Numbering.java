package agh.po.dmp.schedule;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Numeracja drużyn w kolejce: która drużyna ma który numer 1–8.
 * Element 0 listy ma numer 1, element 1 – numer 2 itd.
 */
public class Numbering {

    public static final int TEAMS = 8;

    private final List<String> teams;

    public Numbering(List<String> teams) {
        if (teams.size() != TEAMS) {
            throw new IllegalArgumentException(
                    "Numeracja musi mieć dokładnie " + TEAMS + " drużyn, podano: " + teams.size());
        }
        if (new HashSet<>(teams).size() != TEAMS) {
            throw new IllegalArgumentException(
                    "Drużyny w numeracji nie mogą się powtarzać: " + teams);
        }
        this.teams = List.copyOf(teams);
    }

    /** Nazwa drużyny, która ma podany numer (1–8). */
    public String teamWithNumber(int number) {
        if (number < 1 || number > TEAMS) {
            throw new IllegalArgumentException(
                    "Numer drużyny musi być w zakresie 1–" + TEAMS + ", podano: " + number);
        }
        return teams.get(number - 1);
    }

    /** Numer (1–8) podanej drużyny. */
    public int numberOf(String team) {
        int index = teams.indexOf(team);
        if (index == -1) {
            throw new IllegalArgumentException("Drużyny nie ma w numeracji: " + team);
        }
        return index + 1;
    }

    /** Nowy numer po przesunięciu na drugi dzień weekendu: 1 → 8, k → k − 1. */
    public static int shiftedNumber(int number) {
        return number == 1 ? TEAMS : number - 1;
    }

    /** Nowa numeracja przesunięta o jeden: pierwsza drużyna idzie na koniec. */
    public Numbering shifted() {
        List<String> newOrder = new ArrayList<>(teams.subList(1, TEAMS));
        newOrder.add(teams.get(0));
        return new Numbering(newOrder);
    }

    public List<String> teams() {
        return teams;
    }
}
