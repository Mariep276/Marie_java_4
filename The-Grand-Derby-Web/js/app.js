"use strict";

// The Grand Derby
// Race for the Golden Cup

const startButton = document.getElementById("start-button");
const welcomeScreen = document.getElementById("welcome-screen");
const preparationScreen = document.getElementById("preparation-screen");

const raceButton = document.getElementById("race-button");
const raceScreen = document.getElementById("race-screen");
const startRaceButton = document.getElementById("start-race-button");

const player = document.getElementById("player-horse");
const opponent = document.getElementById("opponent-horse");
const commentary = document.getElementById("race-commentary");
const gallopingSound = new Audio("audio/horse-galloping.mp3");
gallopingSound.loop = true;
gallopingSound.volume = 0.7;
// Open preparation screen

startButton.addEventListener("click", function () {
    welcomeScreen.hidden = true;
    preparationScreen.hidden = false;
    window.scrollTo(0, 0);
});

// Position horses on the track

function positionHorse(horse, progress, startX, finishX) {
    const distance = Math.min(progress / 100, 1);

    horse.style.left =
        (startX + (finishX - startX) * distance) + "%";

    horse.style.bottom =
        (-5 + distance * 62) + "%";

    horse.style.width =
        (18 - distance * 15) + "%";
}

// Open racing arena

raceButton.addEventListener("click", function () {
    preparationScreen.hidden = true;
    raceScreen.hidden = false;

    positionHorse(player, 0, 40, 59);
    positionHorse(opponent, 0, 65, 67);

    window.scrollTo(0, 0);
});

// Grand Derby Race Animation

startRaceButton.addEventListener("click", function () {
    let playerProgress = 0;
    let opponentProgress = 0;

    const playerCompetitor = createCompetitor(
        document.getElementById("horse-breed").value,
        document.getElementById("racing-strategy").value,
        document.getElementById("racing-equipment").value
    );

    const opponentCompetitor = createCompetitor(
        randomChoice(["thoroughbred", "arabian", "quarterhorse"]),
        randomChoice(["balanced", "speed", "power"]),
        randomChoice(["light", "standard", "premium"])
    );

    function randomChoice(options) {
        return options[Math.floor(Math.random() * options.length)];
    }
    startRaceButton.disabled = true;

    gallopingSound.currentTime = 0;
    gallopingSound.play().catch(console.error);

    commentary.textContent =
        "And they're off! MP: " +
        playerCompetitor.horse.name + " | " +
        playerCompetitor.strategy.name + " | " +
        playerCompetitor.equipment.name +
        " — Alex: " +
        opponentCompetitor.horse.name + " | " +
        opponentCompetitor.strategy.name + " | " +
        opponentCompetitor.equipment.name;

    const race = setInterval(function () {

        playerProgress += calculatePerformance(
            playerCompetitor, playerProgress
        );

        opponentProgress += calculatePerformance(
            opponentCompetitor, opponentProgress
        );
        positionHorse(player, playerProgress, 40, 59);
        positionHorse(opponent, opponentProgress, 65, 67);

        if (playerProgress >= 100 ||
            opponentProgress >= 100) {

            clearInterval(race);

            gallopingSound.pause();
            gallopingSound.currentTime = 0;

            celebrateVictory();
            launchFireworks();
            playCrowdCheering();
            let winner;

            if (playerProgress === opponentProgress) {
                winner = Math.random() < 0.5 ? "MP" : "Alex";
            } else {
                winner = playerProgress > opponentProgress ? "MP" : "Alex";
            }

            commentary.textContent =
                `Congratulations! ${winner} wins the Golden Cup!`;

            setTimeout(function () {
                showChampion(winner);
            }, 6500);
        }

    }, 100);
});
// Grand Derby Victory Confetti

function celebrateVictory() {
    const racetrack = document.querySelector(".racetrack");

    const colors = [
        "#D4AF70",
        "#FFD700",
        "#FFF9EF",
        "#064E3B",
        "#FFFFFF"
    ];

    for (let i = 0; i < 150; i++) {
        const confetti = document.createElement("span");

        confetti.classList.add("confetti");

        confetti.style.left = Math.random() * 100 + "%";

        confetti.style.backgroundColor =
            colors[Math.floor(Math.random() * colors.length)];

        confetti.style.animationDelay =
            Math.random() * 2 + "s";

        racetrack.appendChild(confetti);

        setTimeout(function () {
            confetti.remove();
        }, 6500);
    }
}
// Grand Derby Background Music

const backgroundMusic = new Audio("audio/derby-background.wav");

backgroundMusic.loop = true;
backgroundMusic.volume = 0.3;

const musicToggle = document.getElementById("music-toggle");

musicToggle.addEventListener("click", async function () {
    if (backgroundMusic.paused) {
        try {
            await backgroundMusic.play();
            musicToggle.textContent = "Music: On";
        } catch (error) {
            console.error(error);
        }
    } else {
        backgroundMusic.pause();
        musicToggle.textContent = "Music: Off";
    }
});
// Grand Derby Crowd Celebration

const crowdCheering = new Audio("audio/crowd-cheering.wav");

crowdCheering.volume = 0.8;
crowdCheering.loop = false;

function playCrowdCheering() {
    crowdCheering.currentTime = 0;
    crowdCheering.play().catch(console.error);
}
// Grand Derby Championship Ceremony

const championshipScreen =
    document.getElementById("championship-screen");

const championTitle =
    document.getElementById("champion-title");

const championPortrait =
    document.getElementById("champion-portrait");

const championMessage =
    document.getElementById("champion-message");

function showChampion(winner) {

    raceScreen.hidden = true;
    championshipScreen.hidden = false;

    if (winner === "MP") {

        championTitle.textContent =
            "MP — Golden Cup Champion";

        championPortrait.src =
            "images/mp-champion.png";

        championPortrait.alt =
            "MP holding the Golden Cup";

        championMessage.textContent =
            "Congratulations, MP! A magnificent victory!";

    } else {

        championTitle.textContent =
            "Alex — Golden Cup Champion";

        championPortrait.src =
            "images/alex-champion.png";

        championPortrait.alt =
            "Alex holding the Golden Cup";

        championMessage.textContent =
            "Congratulations, Alex! A magnificent victory!";
    }

    window.scrollTo(0, 0);
}
// Grand Derby Race Again

const raceAgainButton =
    document.getElementById("race-again-button");

raceAgainButton.addEventListener("click", function () {

    championshipScreen.hidden = true;
    preparationScreen.hidden = false;

    startRaceButton.disabled = false;

    crowdCheering.pause();
    crowdCheering.currentTime = 0;

    positionHorse(player, 0, 40, 59);
    positionHorse(opponent, 0, 65, 67);

    commentary.textContent =
        "The horses are ready at the starting line.";

    window.scrollTo(0, 0);
});
// Grand Derby Victory Fireworks

function launchFireworks() {

    const racetrack = document.querySelector(".racetrack");

    const colors = [
        "#FFD700",
        "#FFFFFF",
        "#50C878",
        "#FF5577",
        "#D4AF70"
    ];

    for (let burst = 0; burst < 8; burst++) {

        setTimeout(function () {

            const centerX = 35 + Math.random() * 45;
            const centerY = 12 + Math.random() * 12;

            const color =
                colors[Math.floor(Math.random() * colors.length)];

            for (let i = 0; i < 40; i++) {

                const spark = document.createElement("span");

                spark.classList.add("firework-spark");

                const angle = (Math.PI * 2 * i) / 40;
                const distance = 35 + Math.random() * 45;

                spark.style.left = centerX + "%";
                spark.style.top = centerY + "%";
                spark.style.backgroundColor = color;
                spark.style.color = color;

                spark.style.setProperty(
                    "--x", Math.cos(angle) * distance + "px"
                );

                spark.style.setProperty(
                    "--y", Math.sin(angle) * distance + "px"
                );

                racetrack.appendChild(spark);

                setTimeout(function () {
                    spark.remove();
                }, 2000);
            }

        }, burst * 550);
    }
}
// Grand Derby Competitor Configuration

function createCompetitor(breed, strategy, equipment) {

    const breeds = {
        thoroughbred: Thoroughbred,
        arabian: Arabian,
        quarterhorse: QuarterHorse
    };

    const strategies = {
        balanced: BalancedStrategy,
        speed: SpeedStrategy,
        power: PowerStrategy
    };

    const equipmentTypes = {
        light: LightEquipment,
        standard: StandardEquipment,
        premium: PremiumEquipment
    };

    return {
        horse: new breeds[breed](),
        strategy: new strategies[strategy](),
        equipment: new equipmentTypes[equipment]()
    };
}
// Grand Derby Racing Performance

function calculatePerformance(competitor, progress) {

    const speed =
        competitor.horse.speed +
        competitor.strategy.speedBonus +
        competitor.equipment.speedBonus;

    const stamina =
        competitor.horse.stamina +
        competitor.strategy.staminaBonus +
        competitor.equipment.staminaBonus;

    const acceleration =
        competitor.horse.acceleration +
        competitor.strategy.accelerationBonus +
        competitor.equipment.accelerationBonus;

    let performance;

    if (progress < 25) {
        performance = acceleration;
    } else if (progress < 75) {
        performance = speed;
    } else {
        performance = stamina;
    }

    return (performance / 100) *
        (0.4 + Math.random() * 1.2);
}
