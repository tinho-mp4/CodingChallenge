
const socket = new WebSocket("ws://localhost:8080");

const stateCells = {
    "Machine A": document.getElementById("machine-a-state"),
    "Machine B": document.getElementById("machine-b-state"),
    "Machine C": document.getElementById("machine-c-state"),
};

socket.onopen = () => {
    console.log("WebSocket Open");
};

socket.onmessage = (e) => {
    try {
        const data = JSON.parse(e.data);
        const machineName = data.machineName;
        const state = data.state;

        const cell = stateCells[machineName];
        if(!cell) {
            console.warn("Could not connect to ", machineName);
            return;
        }
        cell.textContent = state;

        switch(state) {
            case "PRODUCING":
                cell.style.color = "#249500";
                break;
            case "IDLE":
                cell.style.color = "#CCCC00";
                break;
            case "STARVED":
                cell.style.color = "#fc0000";
                break;
            default:
                cell.style.color = "black";
        }
    } catch (e) {
        console.error(e);
    }
};
socket.onclose = () => {
    console.log("WebSocket Close");
};

