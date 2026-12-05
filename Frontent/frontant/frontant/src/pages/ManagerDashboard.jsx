import { useEffect, useState } from "react";

import Navbar from "../components/Navbar";import Hero from "../components/Hero";

import FlightSearch from "../components/FlightSearch";
import FlightTable from "../components/FlightTable";
import FlightForm from "../components/FlightForm";
import StatisticsPanel from "../components/StatisticsPanel";
import "../styles/ManagerDashboard.css";
import { useTranslation } from "react-i18next";
function ManagerDashboard() {
    const { t } = useTranslation();
    const [flights, setFlights] =
        useState([]);

    const [selectedFlight, setSelectedFlight] =
        useState(null);

    const [showModal, setShowModal] =
        useState(false);

    const [selectedStatistic,
        setSelectedStatistic] =
        useState(null);

// =========================
// FETCH FLIGHTS
// =========================
    const fetchFlights = async () => {

        try {

            const response = await fetch(
                "http://localhost:8084/api/flights"
            );

            if (!response.ok) {

                throw new Error(
                    "Fetch flights failed"
                );
            }

            const data =
                await response.json();

            setFlights(data);

        } catch (error) {

            console.error(
                "Eroare fetch flights:",
                error
            );
        }
    };

// =========================
// DELETE FLIGHT
// =========================
    const handleDelete =
        async (id) => {

            const confirmDelete =
                window.confirm(
                    "Sigur dorești să ștergi zborul?"
                );

            if (!confirmDelete) {
                return;
            }

            try {

                const response =
                    await fetch(
                        `http://localhost:8084/api/flights/${id}`,
                        {
                            method: "DELETE"
                        }
                    );

                if (!response.ok) {

                    throw new Error(
                        "Delete failed"
                    );
                }

                alert(
                    "Zbor șters!"
                );

                fetchFlights();

            } catch (error) {

                console.error(
                    "Eroare delete:",
                    error
                );
            }
        };

// =========================
// EDIT
// =========================
    const handleEdit =
        (flight) => {

            setSelectedFlight(
                flight
            );

            setShowModal(true);
        };

// =========================
// OPEN ADD MODAL
// =========================
    const openCreateModal =
        () => {

            setSelectedFlight(null);

            setShowModal(true);
        };

    // =========================
// EXPORT CSV
// =========================
    const handleExportCSV =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/flights/CSV"
                    );

                if (!response.ok) {

                    throw new Error(
                        "Export failed"
                    );
                }

                const data =
                    await response.text();

                const blob =
                    new Blob(
                        [data],
                        {
                            type: "text/csv"
                        }
                    );

                const url =
                    window.URL.createObjectURL(blob);

                const link =
                    document.createElement("a");

                link.href = url;

                link.download =
                    "zboruri.csv";

                document.body.appendChild(
                    link
                );

                link.click();

                document.body.removeChild(
                    link
                );

                window.URL.revokeObjectURL(
                    url
                );

            } catch (error) {

                console.error(
                    "Export CSV failed:",
                    error
                );

                alert(
                    "Export CSV eșuat!"
                );
            }
        };


// =========================
// EXPORT JSON
// =========================
    const handleExportJSON =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/flights/JSON"
                    );

                if (!response.ok) {

                    throw new Error(
                        "Export failed"
                    );
                }

                const data =
                    await response.text();

                const blob =
                    new Blob(
                        [data],
                        {
                            type: "application/json"
                        }
                    );

                const url =
                    window.URL.createObjectURL(blob);

                const link =
                    document.createElement("a");

                link.href = url;

                link.download =
                    "zboruri.json";

                document.body.appendChild(
                    link
                );

                link.click();

                document.body.removeChild(
                    link
                );

                window.URL.revokeObjectURL(
                    url
                );

            } catch (error) {

                console.error(
                    "Export JSON failed:",
                    error
                );

                alert(
                    "Export JSON eșuat!"
                );
            }
        };


// =========================
// EXPORT XML
// =========================
    const handleExportXML =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/flights/XML"
                    );

                if (!response.ok) {

                    throw new Error(
                        "Export failed"
                    );
                }

                const data =
                    await response.text();

                const blob =
                    new Blob(
                        [data],
                        {
                            type: "application/xml"
                        }
                    );

                const url =
                    window.URL.createObjectURL(blob);

                const link =
                    document.createElement("a");

                link.href = url;

                link.download =
                    "zboruri.xml";

                document.body.appendChild(
                    link
                );

                link.click();

                document.body.removeChild(
                    link
                );

                window.URL.revokeObjectURL(
                    url
                );

            } catch (error) {

                console.error(
                    "Export XML failed:",
                    error
                );

                alert(
                    "Export XML eșuat!"
                );
            }
        };


// =========================
// EXPORT DOC
// =========================
    const handleExportDOC =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/flights/DOC"
                    );

                if (!response.ok) {

                    throw new Error(
                        "Export failed"
                    );
                }

                const data =
                    await response.text();

                const blob =
                    new Blob(
                        [data],
                        {
                            type: "application/msword"
                        }
                    );

                const url =
                    window.URL.createObjectURL(blob);

                const link =
                    document.createElement("a");

                link.href = url;

                link.download =
                    "zboruri.doc";

                document.body.appendChild(
                    link
                );

                link.click();

                document.body.removeChild(
                    link
                );

                window.URL.revokeObjectURL(
                    url
                );

            } catch (error) {

                console.error(
                    "Export DOC failed:",
                    error
                );

                alert(
                    "Export DOC eșuat!"
                );
            }
        };
// =========================
// LOAD PAGE
// =========================
    useEffect(() => {

        fetchFlights();

    }, []);

    return (

        <div className="manager-page">

            {/* NAVBAR */}
            <Navbar />

            {/* HERO */}
            <Hero />

            {/* =========================
            SEARCH SECTION
        ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("flight_overview")}
                    </h1>

                    <p>
                        {t("search_flights_airport_date")}
                    </p>

                </div>

                <FlightSearch />

            </section>

            {/* =========================
            MANAGEMENT SECTION
        ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("flight_management")}
                    </h1>

                    <p>
                        {t("full_flight_management")}
                    </p>

                </div>

                {/* TABLE */}
                <FlightTable
                    flights={flights}

                    onDelete={handleDelete}

                    onEdit={handleEdit}

                    onAdd={openCreateModal}
                />

            </section>

            {/* =========================
            EXPORT SECTION
        ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("export_flights")}
                    </h1>

                    <p>
                        {t("export_flights_formats")}
                    </p>

                </div>

                <div className="dashboard-buttons">

                    <button
                        onClick={handleExportCSV}
                    >
                        {t("export_csv")}
                    </button>

                    <button
                        onClick={handleExportJSON}
                    >
                        {t("export_json")}
                    </button>

                    <button
                        onClick={handleExportXML}
                    >
                        {t("export_xml")}
                    </button>

                    <button
                        onClick={handleExportDOC}
                    >
                        {t("export_doc")}
                    </button>

                </div>

            </section>

            {/* =========================
            STATISTICS SECTION
        ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("flight_statistics")}
                    </h1>

                    <p>
                        {t("view_flight_statistics_only")}
                    </p>

                </div>

                <div className="dashboard-buttons">

                    <button
                        onClick={() =>
                            setSelectedStatistic(
                                "TICKETS"
                            )
                        }
                    >
                        {t("tickets_sold")}
                    </button>

                    <button
                        onClick={() =>
                            setSelectedStatistic(
                                "OCCUPANCY"
                            )
                        }
                    >
                        {t("occupancy_rate")}
                    </button>

                    <button
                        onClick={() =>
                            setSelectedStatistic(
                                "DESTINATIONS"
                            )
                        }
                    >
                        {t("popular_destinations")}
                    </button>

                </div>

                {
                    selectedStatistic && (

                        <StatisticsPanel
                            selectedStatistic={
                                selectedStatistic
                            }
                        />

                    )
                }

            </section>

            {/* =========================
            MODAL
        ========================= */}
            <FlightForm
                showModal={showModal}

                setShowModal={setShowModal}

                selectedFlight={selectedFlight}

                onFlightAdded={fetchFlights}
            />

        </div>
    );

}

export default ManagerDashboard;