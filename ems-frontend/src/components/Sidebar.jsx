import { Link } from "react-router-dom";
import {
  FaHome,
  FaUsers,
  FaBuilding,
  FaCalendarCheck,
  FaMoneyCheckAlt
} from "react-icons/fa";

function Sidebar() {
  return (
    <div
      style={{
        width: "250px",
        height: "100vh",
        backgroundColor: "#1e293b",
        color: "white",
        padding: "20px"
      }}
    >
      <h2>EMS</h2>

      <ul style={{ listStyle: "none", padding: 0 }}>
        <li>
          <Link to="/dashboard">🏠 Dashboard</Link>
        </li>

        <li>
          <Link to="/employees">👥 Employees</Link>
        </li>

        <li>
          <Link to="/departments">🏢 Departments</Link>
        </li>

        <li>
          <Link to="/attendance">📅 Attendance</Link>
        </li>

        <li>
          <Link to="/leaves">📝 Leaves</Link>
        </li>

        <li>
          <Link to="/payroll">💰 Payroll</Link>
        </li>
      </ul>
    </div>
  );
}

export default Sidebar;