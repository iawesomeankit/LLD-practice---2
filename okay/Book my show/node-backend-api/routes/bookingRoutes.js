const express = require("express");
const router = express.Router();
const Booking = require("../models/Booking");

router.post("/bookings", async (req, res) => {
	const { userId, showId, seatIds } = req.body;
	const booking = await Booking.create({ userId, showId, seatIds });
	res.json({ message: "Booking created", booking });
});

module.exports = router;
