import { useEffect, useState } from "react";

import Navbar from "../components/Navbar";
import Hero from "../components/Hero";

import FlightSearch from "../components/FlightSearch";

import SeatSelectionModal from "../components/SeatSelectionModal";

import TicketCard from "../components/TicketCard";
import StatisticsPanel from "../components/StatisticsPanel";

import "../styles/EmployeeDashboard.css";
import { useTranslation } from "react-i18next";

import jsPDF from "jspdf";

function EmployeeDashboard() {

    const { t } = useTranslation();
    // =========================
    // STATES
    // =========================
    const [flights, setFlights] =
        useState([]);

    const [tickets, setTickets] =
        useState([]);

    const [selectedFlight, setSelectedFlight] =
        useState(null);

    const [showSeatModal, setShowSeatModal] =
        useState(false);

    const [soldSeats, setSoldSeats] =
        useState([]);

    const [editingTicket, setEditingTicket] =
        useState(null);

    const [selectedStatistic,
        setSelectedStatistic] =
        useState(null);
// =========================
// PDF TICKET EXPORT
// =========================
    const handleTicketPDF =
        (ticket) => {

            const doc =
                new jsPDF();

            // TITLE
            doc.setFontSize(24);

            doc.text(
                "BILET AVION",
                70,
                20
            );

            // PASSENGER
            doc.setFontSize(14);

            doc.text(
                `Pasager: ${ticket.numePasager}`,
                20,
                45
            );

            // FLIGHT NUMBER
            doc.text(
                `Numar zbor: ${ticket.flight?.numarZbor}`,
                20,
                60
            );

            // ROUTE
            doc.text(
                `Plecare: ${ticket.flight?.aeroportPlecare}`,
                20,
                75
            );

            doc.text(
                `Sosire: ${ticket.flight?.aeroportSosire}`,
                20,
                90
            );

            // TIMES
            doc.text(
                `Ora plecare: ${ticket.flight?.oraPlecare}`,
                20,
                105
            );

            doc.text(
                `Ora sosire: ${ticket.flight?.oraSosire}`,
                20,
                120
            );

            // DATE
            const dataCalatoriei =
                ticket.flight?.oraPlecare
                    ?.split("T")[0];

            doc.text(
                `Data calatoriei: ${dataCalatoriei}`,
                20,
                135
            );

            // SEAT
            doc.text(
                `Loc avion: ${ticket.loc.rand}${ticket.loc.litera}`,
                20,
                150
            );

            // PRICE
            doc.text(
                `Pret: ${ticket.flight?.pret} EUR`,
                20,
                165
            );

            // STATUS
            doc.text(
                `Status: ${ticket.status}`,
                20,
                180
            );

            // SAVE
            doc.save(
                `bilet-${ticket.id.id}.pdf`
            );
        };
    // =========================
    // FETCH FLIGHTS
    // =========================
    const fetchFlights = async () => {

        try {

            const response =
                await fetch(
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
                "Eroare flights:",
                error
            );
        }
    };

    // =========================
    // FETCH TICKETS
    // =========================
    const fetchTickets = async () => {

        try {

            // =========================
            // FETCH TICKETS
            // =========================
            const ticketsResponse =
                await fetch(
                    "http://localhost:8084/api/tickets"
                );

            if (!ticketsResponse.ok) {

                throw new Error(
                    "Fetch tickets failed"
                );
            }

            const ticketsData =
                await ticketsResponse.json();

            // =========================
            // FETCH FLIGHTS
            // =========================
            const flightsResponse =
                await fetch(
                    "http://localhost:8084/api/flights"
                );

            if (!flightsResponse.ok) {

                throw new Error(
                    "Fetch flights failed"
                );
            }

            const flightsData =
                await flightsResponse.json();

            // =========================
            // MERGE TICKET + FLIGHT
            // =========================
            const enrichedTickets =
                ticketsData.map(ticket => {

                    const flight =
                        flightsData.find(
                            f =>
                                f.id ===
                                ticket.flightId
                        );

                    return {

                        ...ticket,

                        flight: flight || null
                    };
                });

            setTickets(
                enrichedTickets
            );

        } catch (error) {

            console.error(
                "Eroare tickets:",
                error
            );
        }
    };
    // =========================
    // OPEN SEAT MODAL
    // =========================
    const handleOpenSeatModal =
        async (flight) => {

            setSelectedFlight(flight);

            try {

                const response =
                    await fetch(
                        `http://localhost:8084/api/tickets/flight/${flight.id}`
                    );

                if (response.ok) {

                    const data =
                        await response.json();

                    const occupiedSeats =
                        data
                            .filter(
                                ticket =>
                                    ticket.status === "VANDUT"
                            )
                            .map(
                                (ticket) =>
                                    `${ticket.loc.rand}${ticket.loc.litera}`
                            );

                    setSoldSeats(
                        occupiedSeats
                    );

                } else {

                    setSoldSeats([]);
                }

            } catch (error) {

                console.error(
                    "Eroare seats:",
                    error
                );

                setSoldSeats([]);
            }

            setShowSeatModal(true);
        };

    // =========================
// CREATE / EDIT TICKET
// =========================
    const handleSeatSelect =
        async (
            seatLabel,
            passengerName
        ) => {

            try {

                const rand =
                    parseInt(
                        seatLabel.slice(0, -1)
                    );

                const litera =
                    seatLabel.slice(-1);

                // =========================
                // MODE
                // =========================
                const isEditing =
                    editingTicket !== null;

                const url =
                    "http://localhost:8084/api/tickets";

                const method =
                    isEditing
                        ? "PUT"
                        : "POST";

                // =========================
                // REQUEST BODY
                // =========================
                const body = isEditing

                    ? {

                        id:
                        editingTicket.id,

                        numePasager:
                        passengerName,

                        status:
                            "VANDUT",

                        flightId:
                        selectedFlight.id,

                        loc: {
                            rand,
                            litera
                        }
                    }

                    : {

                        numePasager:
                        passengerName,

                        status:
                            "VANDUT",

                        flightId:
                        selectedFlight.id,

                        loc: {
                            rand,
                            litera
                        }
                    };

                // =========================
                // FETCH
                // =========================
                const response =
                    await fetch(
                        url,
                        {
                            method,

                            headers: {
                                "Content-Type":
                                    "application/json"
                            },

                            body: JSON.stringify(
                                body
                            )
                        }
                    );

                if (!response.ok) {

                    throw new Error(
                        "Ticket request failed"
                    );
                }

                // =========================
                // SUCCESS ALERT
                // =========================
                alert(

                    isEditing

                        ? "Bilet editat cu succes!"

                        : "Bilet creat cu succes!"
                );

                // =========================
                // REFRESH
                // =========================
                fetchTickets();

                // =========================
                // RESET EDIT MODE
                // =========================
                setEditingTicket(null);

                // =========================
                // CLOSE MODAL
                // =========================
                setShowSeatModal(false);

            } catch (error) {

                console.error(
                    "Ticket error:",
                    error
                );

                alert(

                    editingTicket

                        ? "Eroare editare bilet!"

                        : "Eroare creare bilet!"
                );
            }
        };
    // =========================
    // CANCEL TICKET
    // =========================
    const handleCancelTicket =
        async (ticket) => {

            try {

                const response =
                    await fetch(
                        `http://localhost:8084/api/tickets/${ticket.id.id}`,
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
                    "Bilet anulat!"
                );

                fetchTickets();

            } catch (error) {

                console.error(error);
            }
        };

    // =========================
// EXPORT CSV
// =========================
    const handleExportCSV =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/tickets/CSV"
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
                    "bilete.csv";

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
                        "http://localhost:8084/export/tickets/JSON"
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
                    "bilete.json";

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
                        "http://localhost:8084/export/tickets/XML"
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
                    "bilete.xml";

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
                        "http://localhost:8084/export/tickets/DOC"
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
                    "bilete.doc";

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

    const handleEditTicket =
        async (ticket) => {

            setEditingTicket(ticket);

            setSelectedFlight(
                ticket.flight
            );

            try {

                const response =
                    await fetch(
                        `http://localhost:8084/api/tickets/flight/${ticket.flight.id}`
                    );

                const data =
                    await response.json();

                const occupiedSeats =
                    data
                        .filter(
                            t =>

                                t.status === "VANDUT"

                                &&

                                t.id.id !== ticket.id.id
                        )
                        .map(
                            t =>
                                `${t.loc.rand}${t.loc.litera}`
                        );

                setSoldSeats(
                    occupiedSeats
                );

            } catch (error) {

                console.error(error);
            }

            setShowSeatModal(true);
        };
    // =========================
    // LOAD PAGE
    // =========================
    useEffect(() => {

        fetchFlights();

        fetchTickets();

    }, []);

    return (

        <div className="employee-page">

            {/* NAVBAR */}
            <Navbar/>

            {/* HERO */}
            <Hero/>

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

                <FlightSearch/>

            </section>

            {/* =========================
                FLIGHTS SECTION
            ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("ticket_reservation")}
                    </h1>

                    <p>
                        {t("select_flight_reserve")}
                    </p>

                </div>

                <div className="flight-cards">

                    {flights.length > 0 ? (

                        flights.map((flight) => (

                            <div
                                key={flight.id}
                                className="flight-card"
                            >

                                <h2>
                                    {flight.aeroportPlecare}
                                    {" → "}
                                    {flight.aeroportSosire}
                                </h2>

                                <p>
                                    ✈️ {flight.numarZbor}
                                </p>

                                <p>
                                    🕒 {flight.oraPlecare}
                                    {" - "}
                                    {flight.oraSosire}
                                </p>

                                <p>
                                    💶 {flight.pret} €
                                </p>

                                <p>
                                    💺 {t("available_seats")}:
                                    {" "}
                                    {flight.locuriDisponibile}
                                </p>

                                <button
                                    className="reserve-seat-btn"

                                    disabled={
                                        flight.locuriDisponibile <= 0
                                    }

                                    onClick={() =>
                                        handleOpenSeatModal(flight)
                                    }
                                >

                                    {
                                        flight.locuriDisponibile <= 0
                                            ? t("flight_full")
                                            : t("select_seat")
                                    }

                                </button>

                            </div>

                        ))

                    ) : (

                        <p>
                            {t("no_flights")}
                        </p>

                    )}

                </div>

            </section>

            {/* =========================
                TICKETS SECTION
            ========================= */}
            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("created_tickets")}
                    </h1>

                    <p>
                        {t("all_reserved_tickets")}
                    </p>

                </div>

                <div className="tickets-container">

                    {tickets.length > 0 ? (

                        tickets.map((ticket) => (


                            <TicketCard
                                key={ticket.id.id}

                                ticket={ticket}

                                onEdit={
                                    handleEditTicket
                                }

                                onCancel={
                                    handleCancelTicket
                                }

                                onPdf={
                                    handleTicketPDF
                                }
                            />

                        ))

                    ) : (

                        <p>
                            {t("no_tickets")}
                        </p>

                    )}

                </div>

            </section>

            <section className="dashboard-section">

                <div className="section-header">

                    <h1>
                        {t("export_tickets")}
                    </h1>

                    <p>
                        {t("export_tickets_formats")}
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
                        {t("view_flight_statistics")}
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
                SEAT MODAL
            ========================= */}
            <SeatSelectionModal
                showModal={showSeatModal}
                setShowModal={setShowSeatModal}
                flight={selectedFlight}
                soldSeats={soldSeats}
                onSeatSelect={handleSeatSelect}
            />

        </div>
    );
}

export default EmployeeDashboard;