"use strict";

// Grand Derby Racing Strategy

class RacingStrategy {

    constructor(name, speedBonus, staminaBonus, accelerationBonus) {
        this.name = name;
        this.speedBonus = speedBonus;
        this.staminaBonus = staminaBonus;
        this.accelerationBonus = accelerationBonus;
    }
}

// Balanced Strategy

class BalancedStrategy extends RacingStrategy {

    constructor() {
        super("Balanced Strategy", 5, 5, 5);
    }
}

// Speed Strategy

class SpeedStrategy extends RacingStrategy {

    constructor() {
        super("Speed Strategy", 15, -5, 5);
    }
}

// Power Strategy

class PowerStrategy extends RacingStrategy {

    constructor() {
        super("Power Strategy", 5, -5, 15);
    }
}