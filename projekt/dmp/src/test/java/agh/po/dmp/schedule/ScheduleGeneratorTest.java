package agh.po.dmp.schedule;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ScheduleGeneratorTest {

    private final ScheduleGenerator generator = new ScheduleGenerator();
    private final Numbering k1 = new Numbering(List.of(
            "ZSB", "WKB", "Diverse", "KB", "Retro", "Zorza", "BT", "Falcon"));

    @Test
    void generates28Matches() {
        assertThat(generator.generate()).hasSize(28);
    }

    @Test
    void everyTeamPlaysExactlyOnceInEachGame() {
        for (int game = 1; game <= 7; game++) {
            Set<Integer> numbers = new HashSet<>();
            for (ScheduledMatch m : generator.generate()) {
                if (m.game() == game) {
                    numbers.add(m.numberA());
                    numbers.add(m.numberB());
                }
            }
            assertThat(numbers).hasSize(8);
        }
    }

    @Test
    void everyTeamMeetsEveryOtherTeamOnce() {
        for (int team = 1; team <= 8; team++) {
            Set<Integer> opponents = new HashSet<>();
            for (ScheduledMatch m : generator.matchesOf(team)) {
                opponents.add(m.numberA() == team ? m.numberB() : m.numberA());
            }
            assertThat(opponents).hasSize(7).doesNotContain(team);
        }
    }

    @Test
    void zsbCardInRound1MatchesPaperCard() {
        int zsb = k1.numberOf("ZSB");
        List<String> card = generator.matchesOf(zsb).stream()
                .map(m -> {
                    boolean onOdd = m.numberA() == zsb;
                    int lane = onOdd ? m.laneA() : m.laneB();
                    String rival = k1.teamWithNumber(onOdd ? m.numberB() : m.numberA());
                    return "Gra " + m.game() + " tor " + lane + " vs " + rival;
                })
                .toList();

        assertThat(card).containsExactly(
                "Gra 1 tor 1 vs WKB",
                "Gra 2 tor 7 vs Diverse",
                "Gra 3 tor 3 vs Falcon",
                "Gra 4 tor 5 vs Retro",
                "Gra 5 tor 2 vs BT",
                "Gra 6 tor 6 vs KB",
                "Gra 7 tor 4 vs Zorza");
    }

    @Test
    void shiftingRound1GivesRound2() {
        assertThat(k1.shifted().teams()).containsExactly(
                "WKB", "Diverse", "KB", "Retro", "Zorza", "BT", "Falcon", "ZSB");
    }

    @Test
    void shiftingRound3GivesRound4() {
        Numbering k3 = new Numbering(List.of(
                "KB", "ZSB", "Perfekt", "BT", "Retro", "Falcon", "Milez Zorza", "WKB"));
        assertThat(k3.shifted().teams()).containsExactly(
                "ZSB", "Perfekt", "BT", "Retro", "Falcon", "Milez Zorza", "WKB", "KB");
    }
}
