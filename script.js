
function bookRoom() {

    var name = document.getElementById("name").value;
    var email = document.getElementById("email").value;
    var room = document.getElementById("room").value;
    var checkin = document.getElementById("checkin").value;
    var checkout = document.getElementById("checkout").value;
    var terms = document.getElementById("terms").checked;

    if (name == "" || email == "" || room == "" ||
        checkin == "" || checkout == "") {

        alert("Please fill all the details");
    }

    else if (!terms) {
        alert("Please accept the terms and conditions");
    }

    else if (checkout <= checkin) {
        alert("Check-out date must be after check-in date");
    }

    else {
        document.getElementById("message").innerHTML =
            "Room booked successfully! Welcome " + name;
    }
}

function clearForm() {

    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("room").value = "";
    document.getElementById("checkin").value = "";
    document.getElementById("checkout").value = "";
    document.getElementById("terms").checked = false;

    document.getElementById("message").innerHTML = "";
}
