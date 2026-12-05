import Navbar from "../components/Navbar";
import Hero from "../components/Hero";
import FlightSearch from "../components/FlightSearch";
import UserManagement from "../components/UserManagement";

import { useTranslation } from "react-i18next";

import "../styles/ManagerDashboard.css";

function AdminDashboard() {

    const { t } = useTranslation();

    return (

        <div className="manager-page">

            {/* =========================
                NAVBAR
            ========================= */}
            <Navbar />

            {/* =========================
                HERO
            ========================= */}
            <Hero />

            {/* =========================
                SEARCH SECTION
            ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("system_view")}
                    </h1>

                    <p>
                        {t("search_flights_info")}
                    </p>

                </div>

                <FlightSearch />

            </section>

            {/* =========================
                USER MANAGEMENT SECTION
            ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("user_management")}
                    </h1>

                    <p>
                        {t("full_user_management")}
                    </p>

                </div>

                {/* USER TABLE */}
                <UserManagement />

            </section>

        </div>
    );
}

export default AdminDashboard;