import { useEffect, useState } from "react";

import "../styles/SeatSelectionModal.css";
import { useTranslation } from "react-i18next";

function SeatSelectionModal({

                                showModal,
                                setShowModal,
                                flight,
                                soldSeats = [],
                                onSeatSelect,
                                editingTicket

                            }) {

    const { t } = useTranslation();

    // =========================
    // STATES
    // =========================
    const [selectedSeat, setSelectedSeat] =
        useState(null);

    const [passengerName, setPassengerName] =
        useState("");

    // =========================
    // RESET MODAL
    // =========================
    useEffect(() => {

        if (!showModal) {

            setSelectedSeat(null);

            setPassengerName("");
        }

    }, [showModal]);

    useEffect(() => {

        if (editingTicket) {

            setPassengerName(
                editingTicket.numePasager
            );

            setSelectedSeat(
                `${editingTicket.loc.rand}${editingTicket.loc.litera}`
            );
        }

    }, [editingTicket]);

    // =========================
    // AIRPLANE CONFIG
    // =========================
    const rows = 10;

    const letters = [
        "A",
        "B",
        "C",
        "D"
    ];

    // =========================
    // CHECK OCCUPIED
    // =========================
    const isOccupied = (seatLabel) => {

        return Array.isArray(soldSeats)
            ? soldSeats.includes(seatLabel)
            : false;
    };

    // =========================
    // SELECT SEAT
    // =========================
    const handleSeatClick = (seatLabel) => {

        if (isOccupied(seatLabel)) {
            return;
        }

        setSelectedSeat(seatLabel);
    };

    // =========================
    // CONFIRM TICKET
    // =========================
    const handleConfirm = () => {

        if (!selectedSeat) {

            alert(
                "Selectează un loc!"
            );

            return;
        }

        if (!passengerName) {

            alert(
                "Introdu numele pasagerului!"
            );

            return;
        }

        if (onSeatSelect) {

            onSeatSelect(
                selectedSeat,
                passengerName
            );
        }

        // RESET
        setSelectedSeat(null);

        setPassengerName("");

        setShowModal(false);
    };

    // =========================
    // CLOSE MODAL
    // =========================
    if (!showModal) {

        return null;
    }

    return (

        <div className="seat-modal-overlay">

            <div className="seat-modal">

                {/* =========================
                HEADER
            ========================= */}
                <div className="seat-modal-header">

                    <div>

                        <h2>

                            {
                                editingTicket

                                    ? t("edit_ticket")

                                    : t("select_seat")
                            }

                        </h2>

                        <p>

                            {flight?.numarZbor || t("flight")}

                            {" • "}

                            {
                                flight?.aeroportPlecare
                                || t("departure")
                            }

                            {" → "}

                            {
                                flight?.aeroportSosire
                                || t("arrival")
                            }

                        </p>

                    </div>

                    <button
                        className="close-seat-modal"

                        onClick={() =>
                            setShowModal(false)
                        }
                    >

                        ✕

                    </button>

                </div>

                {/* =========================
                LEGEND
            ========================= */}
                <div className="seat-legend">

                    <div>

                        <span className="seat-box available-seat"></span>

                        {t("available")}

                    </div>

                    <div>

                        <span className="seat-box occupied-seat"></span>

                        {t("occupied")}

                    </div>

                    <div>

                        <span className="seat-box selected-seat"></span>

                        {t("selected")}

                    </div>

                </div>

                {/* =========================
                CONTENT
            ========================= */}
                <div className="seat-content">

                    {/* =========================
                    AIRPLANE
                ========================= */}
                    <div className="airplane-container">

                        {Array.from({
                            length: rows
                        }).map((_, rowIndex) => {

                            const row =
                                rowIndex + 1;

                            return (

                                <div
                                    key={row}

                                    className="seat-row"
                                >

                                    {/* ROW NUMBER */}
                                    <div className="row-number">

                                        {row}

                                    </div>

                                    {/* SEATS */}
                                    <div className="seat-group">

                                        {letters.map((letter, index) => {

                                            const seatLabel =
                                                `${row}${letter}`;

                                            const occupied =
                                                isOccupied(
                                                    seatLabel
                                                );

                                            const selected =
                                                selectedSeat ===
                                                seatLabel;

                                            return (

                                                <div
                                                    key={seatLabel}

                                                    className="seat-wrapper"
                                                >

                                                    <button
                                                        className={`seat ${
                                                            occupied
                                                                ? "occupied"
                                                                : ""
                                                        } ${
                                                            selected
                                                                ? "selected"
                                                                : ""
                                                        }`}

                                                        onClick={() =>
                                                            handleSeatClick(
                                                                seatLabel
                                                            )
                                                        }
                                                    >

                                                        {seatLabel}

                                                    </button>

                                                    {/* AISLE */}
                                                    {index === 1 && (

                                                        <div className="aisle"></div>

                                                    )}

                                                </div>
                                            );
                                        })}

                                    </div>

                                </div>
                            );
                        })}

                    </div>

                    {/* =========================
                    PASSENGER PANEL
                ========================= */}
                    <div className="passenger-panel">

                        <h3>

                            {t("ticket_details")}

                        </h3>

                        <p>

                            {t("selected_seat")}:
                            {" "}

                            <strong>

                                {selectedSeat || "-"}

                            </strong>

                        </p>

                        <input
                            type="text"

                            placeholder={t("passenger_name")}

                            value={passengerName}

                            onChange={(e) =>
                                setPassengerName(
                                    e.target.value
                                )
                            }
                        />

                    </div>

                </div>

                {/* =========================
                FOOTER
            ========================= */}
                <div className="seat-modal-footer">

                    <div className="selected-seat-text">

                        {
                            selectedSeat

                                ? `${t("selected_seat")}: ${selectedSeat}`

                                : t("select_a_seat")
                        }

                    </div>

                    <button
                        className="confirm-seat-btn"

                        disabled={!selectedSeat}

                        onClick={handleConfirm}
                    >

                        {
                            editingTicket

                                ? t("save_changes")

                                : t("confirm_ticket")
                        }

                    </button>

                </div>

            </div>

        </div>
    );
}

export default SeatSelectionModal;