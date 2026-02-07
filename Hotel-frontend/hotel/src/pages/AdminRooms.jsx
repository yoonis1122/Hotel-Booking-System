// src/pages/AdminRooms.jsx
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { fetchAllRooms, deleteRoom } from "../services/RoomService";

export default function AdminRooms() {
  const [rooms, setRooms] = useState([]);
  const token = localStorage.getItem("token");
  const navigate = useNavigate();

  useEffect(() => {
    loadRooms();
  }, []);

  const loadRooms = async () => {
    try {
      const data = await fetchAllRooms();
      setRooms(data);
    } catch (err) {
      console.error("Failed to load rooms:", err);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Are you sure you want to delete this room?")) return;
    try {
      await deleteRoom(id, token);
      loadRooms();
    } catch (err) {
      console.error("Failed to delete room:", err);
    }
  };

  return (
    <div className="p-6">
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-2xl font-bold">All Rooms</h1>
        <button
          onClick={() => navigate("/admin/room/create")}
          className="bg-green-600 hover:bg-green-700 text-white px-4 py-2 rounded"
        >
          + Create Room
        </button>
      </div>

      {rooms.length === 0 ? (
        <p>No rooms found.</p>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
          {rooms.map((room) => (
            <div key={room.id} className="bg-white rounded shadow p-4">
              <img
                src={`http://localhost:8080${room.roomPhotoUrl}`}
                alt={room.roomType}
                className="w-full h-40 object-cover rounded mb-2"
              />
              <h2 className="text-lg font-semibold">{room.roomType}</h2>
              <p className="text-gray-600 text-sm">{room.roomDescription}</p>
              <p className="mt-2 text-blue-600 font-bold">${room.roomPrice}</p>

              <button
                onClick={() => handleDelete(room.id)}
                className="mt-2 text-red-500 hover:underline"
              >
                Delete
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
