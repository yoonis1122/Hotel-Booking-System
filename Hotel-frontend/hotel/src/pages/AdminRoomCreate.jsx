// src/pages/AdminRoomCreate.jsx
import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function AdminRoomCreate() {
  const [roomType, setRoomType] = useState("");
  const [description, setDescription] = useState("");
  const [roomPrice, setRoomPrice] = useState("");
  const [photo, setPhoto] = useState(null);
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    const token = localStorage.getItem("token");

    const formData = new FormData();
    formData.append("roomType", roomType);
    formData.append("description", description);
    formData.append("roomPrice", roomPrice);
    formData.append("available", true);
    formData.append("photo", photo);

    try {
      const response = await fetch("http://localhost:8080/api/rooms", {
        method: "POST",
        headers: {
          Authorization: `Bearer ${token}`, // If you are using JWT
        },
        body: formData,
      });

      if (!response.ok) throw new Error("Failed to create room");
      alert("Room created successfully!");
      navigate("/admin/rooms");
    } catch (err) {
      console.error(err);
      alert("Failed to create room.");
    }
  };

  return (
    <div className="max-w-md mx-auto mt-10 bg-white p-6 rounded shadow">
      <h2 className="text-xl font-bold mb-4">Add Room</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Room Type"
          value={roomType}
          onChange={(e) => setRoomType(e.target.value)}
          className="border w-full mb-4 p-2"
          required
        />
        <textarea
          placeholder="Description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          className="border w-full mb-4 p-2"
          required
        />
        <input
          type="number"
          placeholder="Price"
          value={roomPrice}
          onChange={(e) => setRoomPrice(e.target.value)}
          className="border w-full mb-4 p-2"
          required
        />
        <input
          type="file"
          onChange={(e) => setPhoto(e.target.files[0])}
          accept="image/*"
          className="mb-4"
          required
        />
        <button
          type="submit"
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          Add Room
        </button>
      </form>
    </div>
  );
}
