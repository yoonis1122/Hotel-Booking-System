import { useNavigate, Link } from "react-router-dom";
import { FaSignInAlt } from "react-icons/fa";
import bgImage from "../assets/background.jpg";



export default function Home() {
  const navigate = useNavigate();

  const handleGoToLogin = () => {
    navigate("/login");
  };

  return (
    <div
      className="min-h-screen bg-cover bg-center relative hover-shadow-effect"
      style={{
        backgroundImage: `url(${bgImage})`,
      }}
    >
      {/* Navbar */}
      <nav className="relative z-10 bg-black/60 text-white flex items-center justify-between px-6 py-4">
        <h1 className="text-2xl font-bold">🏨 Booking Hotel System</h1>

        <div className="flex items-center gap-6">
          <Link to="/rooms" className="bg-white text-black px-4 py-2 rounded hover:bg-yellow-300 font-bold text-lg">
            Available Rooms
          </Link>
          <Link to="/all-rooms" className="bg-white text-black px-4 py-2 rounded hover:bg-yellow-300 font-bold text-lg">
            Rooms
          </Link>
          <button
            onClick={handleGoToLogin}
            className="flex items-center gap-2 bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded"
          >
            <FaSignInAlt /> Login
          </button>
        </div>
      </nav>

      {/* Welcome Center Text */}
      <div className="relative z-10 flex justify-center items-center h-[calc(100vh-0px)] text-white text-center px-4">
     
      </div>
    </div>
  );
}
