const express = require('express');
const mongoose = require('mongoose');
const dotenv = require('dotenv').config();
const app = express();
const authRoutes = require('./routes/authRoutes');
//middlewares
app.use(express.json());

const dbConect = async () => {
	const conn = await mongoose.connect(process.env.MONGODB_URI);
	console.log('MongoDB connected');
};

dbConect();
//routes

app.use('/api/auth', authRoutes);
//server
const PORT = process.env.PORT || 5000;

app.listen(PORT, () => {
	console.log(`Server is running on port ${PORT}`);
});