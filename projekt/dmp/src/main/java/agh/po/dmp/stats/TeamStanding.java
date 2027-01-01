package agh.po.dmp.stats;

/**
 * Jeden wiersz tabeli ligowej: drużyna, jej punkty i suma pinów z handicapem.
 */
public record TeamStanding(String team, int points, int pinsWithHandicap) {
}
