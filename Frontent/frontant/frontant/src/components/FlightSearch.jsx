import { useEffect, useState } from "react";
import "../styles/FlightSearch.css";
import { useTranslation } from "react-i18next";

function FlightSearch() {

    const { t } = useTranslation();
    const [flights, setFlights] = useState([]);

    const [plecare, setPlecare] = useState("");
    const [sosire, setSosire] = useState("");
    const [date, setDate] = useState("");

    // =========================
    // FETCH ALL FLIGHTS
    // =========================
    const fetchFlights = async () => {

        try {

            const response = await fetch(
                "http://localhost:8084/api/flights"
            );

            if (!response.ok) {
                throw new Error("Fetch flights failed");
            }

            const data = await response.json();

            console.log("FLIGHTS:", data);

            setFlights(data);

        } catch (error) {

            console.error(
                "Eroare fetch flights:",
                error
            );
        }
    };

    // =========================
    // SEARCH FLIGHTS
    // =========================
    const searchFlights = async () => {

        try {

            const response = await fetch(
                `http://localhost:8084/api/flights/search?plecare=${plecare}&sosire=${sosire}`
            );

            if (!response.ok) {
                throw new Error("Search failed");
            }

            const data = await response.json();

            // =========================
            // FILTER BY DATE
            // =========================
            const filteredFlights = data.filter((flight) => {

                let flightDate = "";

                if (flight.oraPlecare.includes("T")) {

                    // 2026-05-20T08:30:00
                    flightDate =
                        flight.oraPlecare.substring(0, 10);

                } else {

                    // 13-05-2026 08:30
                    const parts =
                        flight.oraPlecare
                            .split(" ")[0]
                            .split("-");

                    flightDate =
                        `${parts[2]}-${parts[1]}-${parts[0]}`;
                }

                console.log("selectedDate =", date);
                console.log("flightDate =", flightDate);

                return flightDate === date;
            });

            setFlights(filteredFlights);

        } catch (error) {

            console.error(
                "Eroare search:",
                error
            );
        }
    };

    // =========================
    // LOAD ON PAGE START
    // =========================
    useEffect(() => {

        fetchFlights();

    }, []);

    return (

        <div className="search-container">

            <h2>
                {t("search_flight")}
            </h2>

            <div className="search-box">

                <input
                    type="text"

                    placeholder={t("departure_airport")}

                    value={plecare}

                    onChange={(e) =>
                        setPlecare(e.target.value)
                    }
                />

                <input
                    type="text"

                    placeholder={t("arrival_airport")}

                    value={sosire}

                    onChange={(e) =>
                        setSosire(e.target.value)
                    }
                />

                <input
                    type="date"

                    value={date}

                    onChange={(e) =>
                        setDate(e.target.value)
                    }
                />

                <button onClick={searchFlights}>
                    {t("search")}
                </button>

            </div>

            <div className="flights-list">

                {flights.map((flight) => (

                    <div
                        className="flight-card"
                        key={flight.id}
                    >

                        <h3>

                            {flight.aeroportPlecare}

                            {" → "}

                            {flight.aeroportSosire}

                        </h3>

                        <p>

                            <strong>
                                {t("flight")}:
                            </strong>

                            {" "}

                            {flight.numarZbor}

                        </p>

                        <p>

                            <strong>
                                {t("departure")}:
                            </strong>

                            {" "}

                            {flight.oraPlecare}

                        </p>

                        <p>

                            <strong>
                                {t("arrival")}:
                            </strong>

                            {" "}

                            {flight.oraSosire}

                        </p>

                        <p>

                            <strong>
                                {t("price")}:
                            </strong>

                            {" "}

                            {flight.pret} €

                        </p>

                        <p>

                            <strong>
                                {t("available_seats")}:
                            </strong>

                            {" "}

                            {flight.locuriDisponibile}

                        </p>

                        <p>

                            <strong>
                                {t("status")}:
                            </strong>

                            {" "}

                            {flight.status}

                        </p>

                    </div>

                ))}

            </div>

        </div>
    );
}

export default FlightSearch;