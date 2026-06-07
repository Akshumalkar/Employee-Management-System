import { useNavigate } from "react-router-dom";

function Navbar() {

  const navigate = useNavigate();

  const logout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <div
      style={{
        height: "60px",
        backgroundColor: "#f8fafc",
        display: "flex",
        justifyContent: "space-between",
        alignItems: "center",
        padding: "0 20px"
      }}
    >
      <h3>Employee Management System</h3>

      <button onClick={logout}>
        Logout
      </button>
    </div>
  );
}

export default Navbar;