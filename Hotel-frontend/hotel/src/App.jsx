import { Routes, Route, Navigate } from "react-router-dom";
import Home from "./pages/Home";
import Login from "./pages/Login";
import AdminDashboard from "./pages/AdminDashboard";
import UserDashboard from "./pages/UserDashboard";
import AdminUsers from "./pages/AdminUsers";
import Register from "./pages/Register";
import AvailableRooms from "./pages/AvailableRooms";
import AdminRooms from "./pages/AdminRooms";
import RoomsList from "./pages/RoomsList";
import AdminRoomCreate from "./pages/AdminRoomCreate";
import BookRoom from "./pages/BookRoom";
import UserProfile from "./pages/UserProfile";

function App() {
  const token = localStorage.getItem("token");
  const role = localStorage.getItem("role");

  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="/rooms" element={<AvailableRooms />} />
      <Route path="/all-rooms" element={<RoomsList />} />

      {/* Allow public to open BookRoom page (check token inside component) */}
      <Route path="/book/:id" element={<BookRoom />} />

      {/* Admin Routes */}
      <Route
        path="/admin/dashboard"
        element={token && role === "ADMIN" ? <AdminDashboard /> : <Navigate to="/login" />}
      />
      <Route
        path="/admin/users"
        element={token && role === "ADMIN" ? <AdminUsers /> : <Navigate to="/login" />}
      />
      <Route
        path="/admin/rooms"
        element={token && role === "ADMIN" ? <AdminRooms /> : <Navigate to="/login" />}
      />
      <Route
        path="/admin/room/create"
        element={token && role === "ADMIN" ? <AdminRoomCreate /> : <Navigate to="/login" />}
      />

      {/* User Routes with nested routes */}
      <Route
        path="/user/dashboard"
        element={token && role === "USER" ? <UserDashboard /> : <Navigate to="/login" />}
      >
        <Route path="profile" element={<UserProfile />} />
        <Route path="bookings" element={<BookRoom />} />
      </Route>
    </Routes>
  );
}

export default App;
