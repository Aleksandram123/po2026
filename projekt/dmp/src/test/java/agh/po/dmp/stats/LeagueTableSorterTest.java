package agh.po.dmp.stats;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LeagueTableSorterTest {

    @Test
    void morePointsFirst_thenMorePins() {
        List<TeamStanding> sorted = new LeagueTableSorter().sort(List.of(
                new TeamStanding("A", 80, 9000),
                new TeamStanding("B", 95, 8800),
                new TeamStanding("C", 80, 9100)));

        assertThat(sorted).extracting(TeamStanding::team).containsExactly("B", "C", "A");
    }
}
