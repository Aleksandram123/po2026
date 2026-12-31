package agh.po.dmp.schedule;

import java.util.ArrayList;
import java.util.List;

/**
 * Zamienia stałą tabelę ScheduleTemplate na listę meczów kolejki.
 */
public class ScheduleGenerator {

    /** Wszystkie mecze kolejki: 7 gier × 4 pary torów = 28 meczów. */
    public List<ScheduledMatch> generate() {
        List<ScheduledMatch> matches = new ArrayList<>();
        for (int game = 1; game <= ScheduleTemplate.GAMES; game++) {
            for (int pair = 1; pair <= ScheduleTemplate.LANE_PAIRS; pair++) {
                int numberA = ScheduleTemplate.numberOnOddLane(game, pair);
                int numberB = ScheduleTemplate.numberOnEvenLane(game, pair);
                int laneA = 2 * pair - 1;   // para 1 → tor 1, para 2 → tor 3 ...
                int laneB = 2 * pair;       // para 1 → tor 2, para 2 → tor 4 ...
                matches.add(new ScheduledMatch(game, numberA, numberB, laneA, laneB));
            }
        }
        return matches;
    }

    /** 7 meczów jednej drużyny – jej „karta” na kolejkę. */
    public List<ScheduledMatch> matchesOf(int number) {
        List<ScheduledMatch> result = new ArrayList<>();
        for (ScheduledMatch match : generate()) {
            if (match.involves(number)) {
                result.add(match);
            }
        }
        return result;
    }

    /** Zadanie dodatkowe: wypisuje terminarz kolejki 1 z nazwami drużyn. */
    public static void main(String[] args) {
        Numbering k1 = new Numbering(List.of(
                "ZSB", "WKB", "Diverse", "KB", "Retro", "Zorza", "BT", "Falcon"));
        ScheduleGenerator generator = new ScheduleGenerator();

        int currentGame = 0;
        StringBuilder line = new StringBuilder();
        for (ScheduledMatch m : generator.generate()) {
            if (m.game() != currentGame) {
                if (currentGame != 0) {
                    System.out.println(line);
                    if (currentGame == ScheduleTemplate.BREAK_AFTER_GAME) {
                        System.out.println("--- przerwa techniczna ---");
                    }
                }
                currentGame = m.game();
                line = new StringBuilder("Gra " + currentGame + ":");
            }
            line.append("  [tory ").append(m.laneA()).append("-").append(m.laneB()).append("] ")
                    .append(k1.teamWithNumber(m.numberA()))
                    .append(" vs ")
                    .append(k1.teamWithNumber(m.numberB()));
        }
        System.out.println(line);
    }
}
