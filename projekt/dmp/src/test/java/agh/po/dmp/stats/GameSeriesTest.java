package agh.po.dmp.stats;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class GameSeriesTest {

    @Test
    void averageOfSevenGames() {
        GameSeries s = new GameSeries(List.of(180, 190, 175, 200, 185, 192, 185));
        assertThat(s.totalPins()).isEqualTo(1307);
        assertThat(s.average()).isCloseTo(186.71, within(0.01));
    }

    @Test
    void gamesNotPlayedAreSkipped() {
        GameSeries s = new GameSeries(
                Arrays.asList(null, null, null, null, 235, null, 156));
        assertThat(s.gamesPlayed()).isEqualTo(2);
        assertThat(s.totalPins()).isEqualTo(391);
        assertThat(s.average()).isCloseTo(195.50, within(0.001));
        assertThat(s.bestGame()).isEqualTo(235);
    }

    @Test
    void zeroIsAPlayedGame() {
        GameSeries s = new GameSeries(Arrays.asList(0, 200, null));
        assertThat(s.gamesPlayed()).isEqualTo(2);
        assertThat(s.average()).isCloseTo(100.0, within(0.001));
    }
}
