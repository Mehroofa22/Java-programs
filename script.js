// Sudoku Puzzle
let puzzle = [
    [5,3,"","","7","","","",""],
    [6,"","",1,9,5,"","",""],
    ["",9,8,"","","","",6,""],
    [8,"","","",6,"","","",3],
    [4,"","",8,"",3,"","",1],
    [7,"","","",2,"","","",6],
    ["",6,"","","","",2,8,""],
    ["","","",4,1,9,"","",5],
    ["","","","",8,"","",7,9]
];

let seconds = 0;
let timerInterval;

// Create Board
function createBoard() {
    const board = document.getElementById("sudoku-board");
    board.innerHTML = "";

    for (let row = 0; row < 9; row++) {
        for (let col = 0; col < 9; col++) {
            let cell = document.createElement("input");
            cell.maxLength = 1;

            cell.dataset.row = row;
            cell.dataset.col = col;

            if (puzzle[row][col] !== "") {
                cell.value = puzzle[row][col];
                cell.disabled = true;
                cell.classList.add("prefilled");
            } else {
                cell.addEventListener("input", handleInput);
            }

            board.appendChild(cell);
        }
    }
}

// Prevent Wrong Input
function handleInput(e) {
    let value = e.target.value;

    if (!/^[1-9]$/.test(value)) {
        e.target.value = "";
        return;
    }

    let row = parseInt(e.target.dataset.row);
    let col = parseInt(e.target.dataset.col);

    if (!isSafe(row, col, value)) {
        e.target.classList.add("error");
        setTimeout(() => {
            e.target.value = "";
            e.target.classList.remove("error");
        }, 500);
    }
}

// Check if number is valid
function isSafe(row, col, value) {

    let inputs = document.querySelectorAll("#sudoku-board input");

    for (let i = 0; i < 9; i++) {
        let rowVal = inputs[row*9 + i].value;
        let colVal = inputs[i*9 + col].value;

        if (rowVal == value && i !== col) return false;
        if (colVal == value && i !== row) return false;
    }

    let boxRow = Math.floor(row/3) * 3;
    let boxCol = Math.floor(col/3) * 3;

    for (let r = 0; r < 3; r++) {
        for (let c = 0; c < 3; c++) {
            let index = (boxRow+r)*9 + (boxCol+c);
            if (inputs[index].value == value && (boxRow+r !== row || boxCol+c !== col)) {
                return false;
            }
        }
    }

    return true;
}

// Check Full Solution
function checkSolution() {
    let inputs = document.querySelectorAll("#sudoku-board input");

    for (let input of inputs) {
        if (input.value === "") {
            alert("Complete the board first!");
            return;
        }
    }

    alert("🎉 Congratulations! You solved it in " + seconds + " seconds!");
    clearInterval(timerInterval);
}

// Reset Board
function resetBoard() {
    let inputs = document.querySelectorAll("#sudoku-board input");

    inputs.forEach(input => {
        if (!input.disabled) {
            input.value = "";
        }
    });

    clearInterval(timerInterval);
    startTimer();
}

// New Game
function startNewGame() {
    clearInterval(timerInterval);
    createBoard();
    startTimer();
}

// Timer
function startTimer() {
    seconds = 0;
    document.getElementById("timer").innerText = "Time: 0s";

    timerInterval = setInterval(() => {
        seconds++;
        document.getElementById("timer").innerText = "Time: " + seconds + "s";
    }, 1000);
}

// Start
createBoard();
startTimer();