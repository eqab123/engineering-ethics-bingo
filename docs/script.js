
const grid = 5;
const center = "center";

const board = document.getElementById("bingo-board");
const newCardButton = document.getElementById("new-card");

async function createCard() {
    const response = await fetch("SEEBingo.txt");
    const text = await response.text();

    const bingoPrompts = text
        .split(/\r?\n/)
        .map(line => line.trim())
        .filter(line => line !== "");

    if (bingoPrompts.length < 24) {
        alert("Looks like there's missing prompts... Eva must be messing with soemthing...");
        return;
    }

    for (let i = bingoPrompts.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [bingoPrompts[i], bingoPrompts[j]] =
            [bingoPrompts[j], bingoPrompts[i]];
    }

    const card = [];
    let promptIndex = 0;

    for (let i = 0; i < grid; i++) {
        card[i] = [];

        for (let j = 0; j < grid; j++) {
            if (i === 2 && j === 2) {
                card[i][j] = center;
            } else {
                card[i][j] = bingoPrompts[promptIndex];
                promptIndex++;
            }
        }
    }

    board.innerHTML = "";

    for (let i = 0; i < grid; i++) {
        for (let j = 0; j < grid; j++) {
            const square = document.createElement("button");
            square.classList.add("square");

            if (card[i][j] === center) {
                const image = document.createElement("img");
                image.src = "FreeSpace.png";
                image.classList.add("free-space");

                square.appendChild(image);

            } else {
                square.textContent = card[i][j];

                let stamped = true;

                square.addEventListener("click", () => {
                    stamped = !stamped;

                    if (stamped) {
                        const stamp = document.createElement("img");
                        stamp.src = "seeLogo.png";
                        stamp.classList.add("stamp");

                        const rotation =
                            -15 + Math.random() * 30;

                        stamp.style.transform =
                            `rotate(${rotation}deg)`;

                        square.appendChild(stamp);
                    } else {
                        const stamp = square.querySelector(".stamp");

                        if (stamp) {
                            stamp.remove();
                        }
                    }
                });
            }

            board.appendChild(square);
        }
    }
}

createCard();

newCardButton.addEventListener("click", createCard);
