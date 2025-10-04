package lotr;

import lotr.kicks.KickStrategy;

public abstract class Character {
    private int hp;
    private int power;
    private KickStrategy kickStrategy;

    public Character(int hp, int power, KickStrategy kickStrategy) {
        this.hp = hp;
        this.power = power;
        this.kickStrategy = kickStrategy;
    }

    public void kick(Character opponent) {
        System.out.println(this.getClass().getSimpleName() + " (HP: " + this.hp + ") kicks "
                + opponent.getClass().getSimpleName() + " (HP: " + opponent.hp + ")");
        kickStrategy.kick(this, opponent);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // Getters
    public int getHp() {
        return hp;
    }

    public int getPower() {
        return power;
    }

    public KickStrategy getKickStrategy() {
        return kickStrategy;
    }

    // Setters
    public void setPower(int power) {
        this.power = Math.max(0, power); // Ensure power is not negative
    }

    /**
     * How setHp should behave, when hp < 0?
     * The hp is set to 0, as a character cannot have negative health.
     */
    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    // Testing and console output
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{hp=" + hp + ", power=" + power + "}";
    }
}