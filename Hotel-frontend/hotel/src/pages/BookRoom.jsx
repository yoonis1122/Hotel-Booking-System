import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import axios from "axios";

const BookRoom = () => {
  const { id } = useParams();
  const navigate = useNavigate();

  const [room, setRoom] = useState(null);
  const [checkIn, setCheckIn] = useState("");
  const [checkOut, setCheckOut] = useState("");
  const [numGuests, setNumGuests] = useState(1);
  const [error, setError] = useState("");

  const token = localStorage.getItem("token");

  useEffect(() => {
    axios
      .get(`http://localhost:8080/api/rooms/${id}`)
      .then((res) => setRoom(res.data))
      .catch((err) => {
        console.error("Failed to fetch room", err);
        setError("Failed to load room information.");
      });
  }, [id]);

  const handleBooking = (e) => {
    e.preventDefault();

    if (!token) {
      alert("You must be logged in to book.");
      navigate("/login");
      return;
    }

    axios
      .post(
        "http://localhost:8080/api/bookings/book",
        {
          roomId: room.id,
          checkIn,
          checkOut,
          numGuests,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      )
      .then(() => {
        alert("Room booked successfully!");
        navigate("/user/dashboard");
      })
      .catch((err) => {
        console.error("Booking failed:", err);
        alert("Failed to book room.");
      });
  };

  if (error) {
    return <div className="text-red-600 text-center p-10">{error}</div>;
  }

  if (!room) {
    return <div className="text-center py-10 text-gray-500">Loading room...</div>;
  }

  return (
    <div className="min-h-screen bg-blue-50 p-4">
      <div className="max-w-4xl mx-auto bg-white rounded-xl shadow-md p-6 mt-6">
        <h2 className="text-2xl font-bold mb-4 text-blue-700">Booking for: {room.roomType}</h2>

        <img
          src={room.roomPhotoUrl}
          alt={room.roomType}
          className="w-full h-64 object-cover rounded-md mb-6"
        />

        <form onSubmit={handleBooking} className="space-y-4">
          <div>
            <label className="block mb-1 font-medium">Check-in Date</label>
            <input
              type="date"
              className="w-full border border-gray-300 px-4 py-2 rounded-lg"
              value={checkIn}
              onChange={(e) => setCheckIn(e.target.value)}
              required
            />
          </div>

          <div>
            <label className="block mb-1 font-medium">Check-out Date</label>
            <input
              type="date"
              className="w-full border border-gray-300 px-4 py-2 rounded-lg"
              value={checkOut}
              onChange={(e) => setCheckOut(e.target.value)}
              required
            />
          </div>

          <div>
            <label className="block mb-1 font-medium">Number of Guests</label>
            <input
              type="number"
              min="1"
              className="w-full border border-gray-300 px-4 py-2 rounded-lg"
              value={numGuests}
              onChange={(e) => setNumGuests(e.target.value)}
              required
            />
          </div>

          <button
            type="submit"
            className="bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition"
          >
            Confirm Booking
          </button>
        </form>
      </div>
    </div>
  );
};

export default BookRoom;
