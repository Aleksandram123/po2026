package agh.po.dmp.stats;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Kolejność w tabeli ligowej: najpierw więcej punktów,
 * a przy równych punktach – większa suma pinów z handicapem.
 */
public class LeagueTableSorter {

    public static final Comparator<TeamStanding> ORDER =
            Comparator.comparingInt(TeamStanding::points).reversed()
                    .thenComparing(Comparator
                            .comparingInt(TeamStanding::pinsWithHandicap).reversed());

    /** Zwraca NOWĄ posortowaną listę; lista wejściowa się nie zmienia. */
    public List<TeamStanding> sort(List<TeamStanding> standings) {
        List<TeamStanding> sorted = new ArrayList<>(standings);
        sorted.sort(ORDER);
        return sorted;
    }
}
