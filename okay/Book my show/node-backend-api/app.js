const express = require("express");
const mongoose = require("mongoose");
const cors = require("cors");
const bookingRoutes = require("./routes/bookingRoutes");

const app = express();
app.use(cors());
app.use(express.json());

mongoose.connect("mongodb://localhost:27017/bms", {
	useNewUrlParser: true,
	useUnifiedTopology: true,
}).then(() => console.log("MongoDB connected"));

app.use("/api", bookingRoutes);

app.listen(3000, () => console.log("Server running on port 3000"));
