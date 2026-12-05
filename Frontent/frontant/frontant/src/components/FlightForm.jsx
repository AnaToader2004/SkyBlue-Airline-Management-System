import { useState, useEffect } from "react";

import "../styles/FlightForm.css";

function FlightForm({

                        showModal,
                        setShowModal,
                        onFlightAdded,
                        selectedFlight

                    }) {

    const [airports, setAirports] =
        useState([]);

    const [airplanes, setAirplanes] =
        useState([]);

    const [formData, setFormData] =
        useState({

            numarZbor: "",

            aeroportPlecareId: "",

            aeroportSosireId: "",

            avionId: "",

            oraPlecare: "",

            oraSosire: "",

            pret: "",

            status: "PROGRAMAT"
        });

    // =========================
    // FETCH AIRPORTS
    // =========================
    const fetchAirports = async () => {

        try {

            const response = await fetch(
                "http://localhost:8084/api/airports"
            );

            const data =
                await response.json();

            setAirports(data);

        } catch (error) {

            console.error(
                "Eroare fetch airports:",
                error
            );
        }
    };

    // =========================
    // FETCH AIRPLANES
    // =========================
    const fetchAirplanes = async () => {

        try {

            const response = await fetch(
                "http://localhost:8084/api/airplanes"
            );

            const data =
                await response.json();

            setAirplanes(data);

        } catch (error) {

            console.error(
                "Eroare fetch airplanes:",
                error
            );
        }
    };

    // =========================
    // LOAD DATA
    // =========================
    useEffect(() => {

        fetchAirports();
        fetchAirplanes();

    }, []);

    // =========================
    // LOAD EDIT DATA
    // =========================
    useEffect(() => {

        if (selectedFlight) {

            setFormData({

                numarZbor:
                selectedFlight.numarZbor,

                aeroportPlecareId:
                    selectedFlight.aeroportPlecare?.id || "",

                aeroportSosireId:
                    selectedFlight.aeroportSosire?.id || "",

                avionId:
                    selectedFlight.avion?.id || "",

                oraPlecare:
                selectedFlight.oraPlecare,

                oraSosire:
                selectedFlight.oraSosire,

                pret:
                selectedFlight.pret,

                status:
                selectedFlight.status
            });

        } else {

            setFormData({

                numarZbor: "",

                aeroportPlecareId: "",

                aeroportSosireId: "",

                avionId: "",

                oraPlecare: "",

                oraSosire: "",

                pret: "",

                status: "PROGRAMAT"
            });
        }

    }, [selectedFlight]);

    // =========================
    // INPUT CHANGE
    // =========================
    const handleChange = (e) => {

        const { name, value } = e.target;

        setFormData({

            ...formData,

            [name]: value
        });
    };

    // =========================
    // SAVE
    // =========================
    const handleSave = async () => {

        try {

            const method =
                selectedFlight
                    ? "PUT"
                    : "POST";

            const bodyData = {

                ...formData,

                avion: {
                    id: formData.avionId
                },

                aeroportPlecare: {
                    id: formData.aeroportPlecareId
                },

                aeroportSosire: {
                    id: formData.aeroportSosireId
                }
            };

            if (selectedFlight) {

                bodyData.id =
                    selectedFlight.id;
            }

            const response =
                await fetch(
                    "http://localhost:8084/api/flights",
                    {
                        method,

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body:
                            JSON.stringify(bodyData)
                    }
                );

            if (!response.ok) {

                throw new Error(
                    "Save failed"
                );
            }

            alert(
                selectedFlight
                    ? "Zbor actualizat!"
                    : "Zbor adăugat!"
            );

            setShowModal(false);

            onFlightAdded();

        } catch (error) {

            console.error(
                "Eroare save:",
                error
            );
        }
    };

    if (!showModal) {
        return null;
    }

    return (

        <div className="modal-overlay">

            <div className="modal">

                <h2>

                    {selectedFlight
                        ? "Editare Zbor"
                        : "Adaugă Zbor"}

                </h2>

                <form className="modal-form">

                    <input
                        type="text"
                        name="numarZbor"
                        placeholder="Număr zbor"
                        value={formData.numarZbor}
                        onChange={handleChange}
                    />

                    {/* AEROPORT PLECARE */}
                    <select
                        name="aeroportPlecareId"
                        value={formData.aeroportPlecareId}
                        onChange={handleChange}
                    >

                        <option value="">
                            Selectează aeroport plecare
                        </option>

                        {airports.map((airport) => (

                            <option
                                key={airport.id}
                                value={airport.id}
                            >
                                {airport.nume}
                                {" - "}
                                {airport.oras}
                            </option>
                        ))}

                    </select>

                    {/* AEROPORT SOSIRE */}
                    <select
                        name="aeroportSosireId"
                        value={formData.aeroportSosireId}
                        onChange={handleChange}
                    >

                        <option value="">
                            Selectează aeroport sosire
                        </option>

                        {airports.map((airport) => (

                            <option
                                key={airport.id}
                                value={airport.id}
                            >
                                {airport.nume}
                                {" - "}
                                {airport.oras}
                            </option>
                        ))}

                    </select>

                    {/* AVION */}
                    <select
                        name="avionId"
                        value={formData.avionId}
                        onChange={handleChange}
                    >

                        <option value="">
                            Selectează avion
                        </option>

                        {airplanes.map((airplane) => (

                            <option
                                key={airplane.id}
                                value={airplane.id}
                            >
                                {airplane.model}
                                {" - "}
                                {airplane.numarTotalLocuri}
                                {" locuri"}
                            </option>
                        ))}

                    </select>

                    <input
                        type="text"
                        name="oraPlecare"
                        placeholder="Ora plecare"
                        value={formData.oraPlecare}
                        onChange={handleChange}
                    />

                    <input
                        type="text"
                        name="oraSosire"
                        placeholder="Ora sosire"
                        value={formData.oraSosire}
                        onChange={handleChange}
                    />

                    <input
                        type="number"
                        name="pret"
                        placeholder="Preț"
                        value={formData.pret}
                        onChange={handleChange}
                    />

                    <select
                        name="status"
                        value={formData.status}
                        onChange={handleChange}
                    >

                        <option value="PROGRAMAT">
                            PROGRAMAT
                        </option>

                        <option value="INTARZIAT">
                            ÎNTÂRZIAT
                        </option>

                        <option value="FINALIZAT">
                            FINALIZAT
                        </option>

                        <option value="ANULAT">
                            ANULAT
                        </option>

                    </select>

                    <div className="modal-buttons">

                        <button
                            type="button"
                            className="save-btn"
                            onClick={handleSave}
                        >
                            Salvează
                        </button>

                        <button
                            type="button"
                            className="cancel-btn"
                            onClick={() =>
                                setShowModal(false)
                            }
                        >
                            Anulează
                        </button>

                    </div>

                </form>

            </div>

        </div>
    );
}

export default FlightForm;