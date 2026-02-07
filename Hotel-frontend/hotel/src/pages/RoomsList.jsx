import React from "react";
import { useNavigate } from "react-router-dom";
import { motion } from "framer-motion";

import room1 from "../assets/room1.jpg";
import room2 from "../assets/room2.jpg";
import room3 from "../assets/room3.jpg";
import room4 from "../assets/room4.jpg";
import room5 from "../assets/room5.jpg";
import room6 from "../assets/room6.jpg";
import room7 from "../assets/room7.jpg";
import room8 from "../assets/room8.jpg";
import room9 from "../assets/room9.jpg";

const mockRooms = [
  {
    id: 1,
    roomType: "Deluxe Room",
    roomPrice: 120,
    roomDescription: "Spacious room with sea view",
    roomPhotoUrl: room1,
  },
  {
    id: 2,
    roomType: "Standard Room",
    roomPrice: 80,
    roomDescription: "Comfortable and affordable",
    roomPhotoUrl: room2,
  },
  {
    id: 3,
    roomType: "Family Suite",
    roomPrice: 150,
    roomDescription: "Perfect for families, with two double beds",
    roomPhotoUrl: room3,
  },
  {
    id: 4,
    roomType: "Executive Suite",
    roomPrice: 250,
    roomDescription: "Luxury room with premium features",
    roomPhotoUrl: room4,
  },
  {
    id: 5,
    roomType: "Presidential Suite",
    roomPrice: 500,
    roomDescription: "Top-tier suite with all amenities",
    roomPhotoUrl: room5,
  },
  {
    id: 6,
    roomType: "Economy Room",
    roomPrice: 60,
    roomDescription: "Affordable and comfortable stay",
    roomPhotoUrl: room6,
  },
  {
    id: 7,
    roomType: "Couple Suite",
    roomPrice: 180,
    roomDescription: "Romantic getaway room",
    roomPhotoUrl: room7,
  },
  {
    id: 8,
    roomType: "Luxury Family Room",
    roomPrice: 220,
    roomDescription: "Spacious suite for family comfort",
    roomPhotoUrl: room8,
  },
  {
    id: 9,
    roomType: "Sea View Suite",
    roomPrice: 155.6,
    roomDescription: "Panoramic sea view room",
    roomPhotoUrl: room9,
  },
];

const cardVariants = {
  hidden: (i) => ({
    opacity: 0,
    x: i % 2 === 0 ? -100 : 100,
  }),
  visible: (i) => ({
    opacity: 1,
    x: 0,
    transition: {
      delay: i * 0.2,
      duration: 0.6,
      type: "spring",
      stiffness: 100,
    },
  }),
};

const RoomsList = () => {
  const navigate = useNavigate();

  const handleBook = (roomId) => {
    const token = localStorage.getItem("token");
    if (!token) {
      navigate("/login");
    } else {
      navigate(`/user/dashboard/booking?roomId=${roomId}`);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-white">
      {/* Navbar */}
      <nav className="bg-blue-600 text-white px-6 py-4 shadow-lg">
        <div className="max-w-7xl mx-auto flex flex-col sm:flex-row justify-between items-center gap-3">
          <h1 className="text-2xl font-bold">🏨 Welcome - Our Rooms</h1>
          <a
            href="/"
            className="bg-white text-blue-600 px-4 py-2 rounded-xl font-semibold hover:bg-gray-100 transition"
          >
            Back to Home
          </a>
        </div>
      </nav>

      {/* Room Grid */}
      <div className="px-4 py-8">
        <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-3 max-w-7xl mx-auto">
          {mockRooms.map((room, i) => (
            <motion.div
              key={room.id}
              className="bg-white rounded-2xl shadow-md overflow-hidden hover:shadow-xl transition duration-300"
              custom={i}
              variants={cardVariants}
              initial="hidden"
              whileInView="visible"
              viewport={{ once: true }}
            >
              <img
                src={room.roomPhotoUrl}
                alt={room.roomType}
                className="w-full h-48 object-cover"
              />
              <div className="p-4">
                <h3 className="text-xl font-semibold text-gray-800">
                  {room.roomType}
                </h3>
                <p className="text-gray-600 text-sm">{room.roomDescription}</p>
                <p className="mt-2 text-blue-500 font-bold">
                  ${room.roomPrice} / night
                </p>

                <div className="mt-4 flex flex-col sm:flex-row gap-2">
                  <button className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition">
                    View Details
                  </button>
                  <button
                    className="bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700 transition"
                    onClick={() => handleBook(room.id)}
                  >
                    Book Now
                  </button>
                </div>
              </div>
            </motion.div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default RoomsList;
