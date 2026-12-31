package agh.po.dmp.schedule;

/**
 * Jeden mecz z terminarza: w której grze, które numery drużyn i na których torach.
 * Drużyna A gra na torze nieparzystym, drużyna B na parzystym.
 */
public record ScheduledMatch(int game, int numberA, int numberB, int laneA, int laneB) {

    /** Czy drużyna o tym numerze gra w tym meczu. */
    public boolean involves(int number) {
        return numberA == number || numberB == number;
    }
}
