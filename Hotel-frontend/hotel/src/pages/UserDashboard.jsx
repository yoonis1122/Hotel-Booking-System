import { Outlet, useNavigate, Link } from "react-router-dom";
import { motion } from "framer-motion";

export default function UserDashboard() {
  const navigate = useNavigate();

  return (
    <div className="min-h-screen flex">
      {/* Sidebar */}
      <aside className="w-64 bg-blue-700 text-white p-6 space-y-6">
        <h2 className="text-2xl font-bold">Dashboard</h2>

        <button
          onClick={() => navigate("/user/dashboard/profile")}
          className="bg-white text-blue-700 w-full px-4 py-2 rounded"
        >
          👤 User Profile
        </button>

        <Link
          to="/user/dashboard/bookings"
          className="text-white block py-2 px-4 hover:bg-blue-800 rounded"
        >
          📖 Booking
        </Link>

        <button
          onClick={() => {
            localStorage.clear();
            navigate("/");
          }}
          className="bg-red-500 text-white w-full px-4 py-2 rounded"
        >
          🔓 Logout
        </button>
      </aside>

      {/* Main Content */}
      <main className="flex-1 bg-gray-100 p-6">
        <motion.h1
          className="text-3xl font-bold text-gray-800 mb-6 text-center"
          initial={{ opacity: 0, y: -30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.6, ease: "easeOut" }}
        >
          👋 Welcome to User Dashboard
        </motion.h1>

        {/* This renders /profile or /bookings when route matches */}
        <Outlet />
      </main>
    </div>
  );
}
