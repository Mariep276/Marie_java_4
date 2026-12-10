"use strict";

// Grand Derby Racehorse Class

class Racehorse {

    constructor(name, speed, stamina, acceleration) {
        this.name = name;
        this.speed = speed;
        this.stamina = stamina;
        this.acceleration = acceleration;
    }
}
// Thoroughbred Racehorse

class Thoroughbred extends Racehorse {

    constructor() {
        super("Thoroughbred", 95, 80, 90);
    }
}

// Arabian Racehorse

class Arabian extends Racehorse {

    constructor() {
        super("Arabian", 85, 100, 80);
    }
}

// Quarter Horse

class QuarterHorse extends Racehorse {

    constructor() {
        super("Quarter Horse", 90, 75, 100);
    }
}
