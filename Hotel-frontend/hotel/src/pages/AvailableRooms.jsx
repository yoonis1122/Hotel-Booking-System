// src/pages/AvailableRooms.jsx
import { useEffect, useState } from "react";
import { fetchAvailableRooms } from "../services/RoomService";

export default function AvailableRooms() {
  const [rooms, setRooms] = useState([]);

  useEffect(() => {
    const loadRooms = async () => {
      try {
        const data = await fetchAvailableRooms();
        setRooms(data);
      } catch (error) {
        console.error("Failed to fetch rooms:", error);
      }
    };

    loadRooms();
  }, []);

  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold mb-6 text-center">Available Rooms</h1>

      {rooms.length === 0 ? (
        <p className="text-center">No available rooms at the moment.</p>
      ) : (
        <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-6">
          {rooms.map((room) => (
            <div
              key={room.id}
              className="bg-white rounded-lg shadow-md overflow-hidden"
            >
              {/* Room Image */}
              <img
  src={`http://localhost:8080${room.photo}`}
  alt={room.roomType}
  className="w-full h-48 object-cover"
/>


              {/* Room Details */}
              <div className="p-4">
                <h2 className="text-xl font-bold">{room.roomType}</h2>
                <p className="text-gray-600 my-2">{room.description}</p>
                <p className="text-blue-600 font-semibold text-lg">
                  ${room.price}
                </p>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
