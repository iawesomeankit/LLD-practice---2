const express = require('express');
const User = require('../models/userModel');
const router = express.Router();
const bcrypt = require('bcryptjs');
const jsonwebtoken = require('jsonwebtoken');

router.post('/register', async (req, res) => {
	try {
		const { username, email, password, role } = req.body;
		const hashedPassword = await bcrypt.hashSync(password, 10);

		const newUser = new User({
			username,
			email,
			password: hashedPassword,
			role,
		});

		await newUser.save();
		res.status(201).json({ message: `${username} user created.` });
	} catch (error) {
		res.status(500).json({ message: error.message });
	}
});

router.post('/login', async (req, res) => {
	const { username, password } = req.body;
	const user = await User.findOne({ username });
	if (!user) {
		return res.status(400).json({ message: 'User not found.' });
	}

	const isMatch = await bcrypt.compare(password, user.password);
	if (!isMatch) {
		return res.status(400).json({ message: 'Invalid credentials.' });
	}

	const token = jsonwebtoken.sign({ id: user._id, role: user.role }, process.env.JWT_SECRET, { expiresIn: '1h' });
	res.status(200).json({ token });
});

module.exports = router;