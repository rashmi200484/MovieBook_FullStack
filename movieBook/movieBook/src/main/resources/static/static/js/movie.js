let movieData = [];
let seatPrice = 250;  // Amount per seat
let seatCount = 0;
let seatCountInput = document.getElementById("seatCount");
let totalAmountText = document.getElementById("totalAmount");

document.addEventListener("DOMContentLoaded", function () {

    fetch('/movieList')
            .then(response => response.json())
            .then(movies => {

                movieData = movies;  // store globally

                let container = document.getElementById("movieContainer");

                movies.forEach((movie, index) => {
                    container.innerHTML += `
                        <div class="card" onclick="showDetails(${index})">
                            <img src="static/images/${movie.moviename}.jpg" />
                            <p>${movie.moviename}</p>
                        </div>
                    `;
                });
            });

});

function showDetails(index){
    let movie = movieData[index];

    document.getElementById("movieName").innerText = movie.moviename;
    document.getElementById("screenName").innerText = movie.screenname;
    let showTime = movie.availabletime
     let timeDiv = document.getElementById("timeDiv");
     // Very Imp to clear prev timing get added in next click
      timeDiv.innerHTML = "<p><strong>Show Timings:</strong></p>";
    showTime.forEach(ts => {
        let formatted = formatTimestamp(ts);
        timeDiv.innerHTML += `<div>${formatted}</div>`;
    });
   // document.getElementById("showTime").innerText = movie.availabletime;
    document.getElementById("detailsBox").style.display = "block";
}
function formatTimestamp(ts) {
    let d = new Date(ts);

    return d.toLocaleString("en-IN", {
        day: "2-digit",
        month: "short",
        year: "numeric",
        hour: "2-digit",
        minute: "2-digit",
        hour12: true
    });
}

function decreaseSeat(){
    seatCount--;
    updateUI();
}
function increaseSeat(){
        seatCount++;
        updateUI();
}
function updateUI() {
    seatCountInput.value = seatCount;
    totalAmountText.innerText = seatCount * seatPrice;
}
function bookNow() {
    if (seatCount === 0) {
        alert("Please select at least 1 seat.");
        return;
    }
    let bookingDetails = {
            seats: seatCount,
            amount: seatCount * seatPrice,
            pricePerSeat: seatPrice
    };
    console.log("Booking Data Sent to Backend:", bookingDetails);
    alert(`You booked ${seatCount} seat(s) for ₹${seatCount * seatPrice}`);
}