const mongoose = require("mongoose");

const bookingSchema = new mongoose.Schema({
	userId: String,
	showId: String,
	seatIds: [String],
});

module.exports = mongoose.model("Booking", bookingSchema);
