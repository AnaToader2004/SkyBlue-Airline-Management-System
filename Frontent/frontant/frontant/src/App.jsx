import { Routes, Route } from "react-router-dom";

import Home from "./pages/Home";
import Login from "./pages/Login";

import AdminDashboard from "./pages/AdminDashboard";
import ManagerDashboard from "./pages/ManagerDashboard";
import EmployeeDashboard from "./pages/EmployeeDashboard";

import "./styles/App.css";

function App() {

    return (

        <Routes>

            {/* PUBLIC */}
            <Route
                path="/"
                element={<Home />}
            />

            {/* LOGIN */}
            <Route
                path="/login"
                element={<Login />}
            />

            {/* ADMIN */}
            <Route
                path="/admin"
                element={<AdminDashboard />}
            />

            {/* MANAGER */}
            <Route
                path="/manager"
                element={<ManagerDashboard />}
            />

            {/* EMPLOYEE */}
            <Route
                path="/employee"
                element={<EmployeeDashboard />}
            />

        </Routes>
    );
}

export default App;