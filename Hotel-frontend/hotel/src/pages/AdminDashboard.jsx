// src/pages/AdminDashboard.jsx
import { Link, useNavigate } from "react-router-dom";

export default function AdminDashboard() {
  const navigate = useNavigate();

  const handleLogout = () => {
    if (window.confirm("Are you sure you want to logout?")) {
      localStorage.clear();
      navigate("/");
    }
  };

  return (
    <div className="flex min-h-screen">
     
      <aside className="w-64 bg-blue-900 text-white p-4">
        <h2 className="text-2xl font-bold mb-6">Admin Dashboard</h2>
        <nav className="flex flex-col space-y-4">
          <Link
            to="/admin/users"
            className=" bg-amber-500 hover:bg-black-300 p-2 rounded transition text-black text-center"
          >
            Manage Users
          </Link>
          <Link
 to="/admin/room/create"
  className="mt-4 bg-amber-500 hover:bg-black-300 p-2 rounded transition text-black text-center"
>
  Add Room
</Link>

          <button
            onClick={handleLogout}
            className="mt-4 bg-red-500 hover:bg-red-600 p-2 rounded transition"
          >
            Logout
          </button>
        </nav>
      </aside>

      {/* Main content */}
      <main className="flex-1 p-6 bg-blend-exclusion">
        <h1 className="text-3xl font-bold mb-4">Welcome Admin</h1>
       
      </main>
    </div>
  );
}
