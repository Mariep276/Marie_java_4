"use strict";

// Grand Derby Racing Equipment

class RacingEquipment {

    constructor(name, speedBonus, staminaBonus, accelerationBonus) {
        this.name = name;
        this.speedBonus = speedBonus;
        this.staminaBonus = staminaBonus;
        this.accelerationBonus = accelerationBonus;
    }
}

// Light Equipment

class LightEquipment extends RacingEquipment {

    constructor() {
        super("Light Equipment", 10, -5, 10);
    }
}

// Standard Equipment

class StandardEquipment extends RacingEquipment {

    constructor() {
        super("Standard Equipment", 5, 5, 5);
    }
}

// Premium Equipment

class PremiumEquipment extends RacingEquipment {

    constructor() {
        super("Premium Equipment", 5, 15, 0);
    }
}