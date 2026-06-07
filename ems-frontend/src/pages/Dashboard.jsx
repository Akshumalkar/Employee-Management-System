import { useEffect, useState } from "react";
import Layout from "../components/Layout";
import { getEmployees } from "../services/employeeService";

function Dashboard() {

    const [employeeCount, setEmployeeCount] = useState(0);

    useEffect(() => {

        loadEmployees();

    }, []);

    const loadEmployees = async () => {

        try {

            const data = await getEmployees();

            setEmployeeCount(
                data.content?.length || 0
            );

        } catch (error) {

            console.error(error);
        }
    };

    return (

        <Layout>

            <h1>Dashboard</h1>

            <div
                style={{
                    display: "grid",
                    gridTemplateColumns: "repeat(4,1fr)",
                    gap: "20px",
                    marginTop: "20px"
                }}
            >

                <div className="card">
                    <h3>Total Employees</h3>
                    <h1>{employeeCount}</h1>
                </div>

                <div className="card">
                    <h3>Departments</h3>
                    <h1>0</h1>
                </div>

                <div className="card">
                    <h3>Attendance</h3>
                    <h1>0</h1>
                </div>

                <div className="card">
                    <h3>Leaves</h3>
                    <h1>0</h1>
                </div>

            </div>

        </Layout>
    );
}

export default Dashboard;