// src/services/RoomService.js
import axios from "axios";

const BASE_URL = "http://localhost:8080/api/rooms";

export const fetchAvailableRooms = async() => {
    const response = await axios.get(`${BASE_URL}/available`);
    return response.data;
};

export const fetchAllRooms = async() => {
    const response = await axios.get(BASE_URL);
    return response.data;
};

export const createRoom = async(roomData, token) => {
    const response = await axios.post(BASE_URL, roomData, {
        headers: { Authorization: `Bearer ${token}` },
    });
    return response.data;
};

export const deleteRoom = async(id, token) => {
    const response = await axios.delete(`${BASE_URL}/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
    });
    return response.data;
};