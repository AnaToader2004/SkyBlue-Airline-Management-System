import "../styles/TicketCard.css";
import { useTranslation } from "react-i18next";
function TicketCard({

                        ticket,
                        onEdit,
                        onCancel,
                        onPdf

                    }) {
    const { t } = useTranslation();

    return (

        <div className="ticket-card">

            {/* LEFT */}
            <div className="ticket-left">

                <div className="ticket-flight-number">

                    ✈️ {

                    ticket.flight?.numarZbor

                    || t("flight")

                }

                </div>

                <h2 className="ticket-route">

                    {

                        ticket.flight?.aeroportPlecare

                        || t("departure")

                    }

                    {" → "}

                    {

                        ticket.flight?.aeroportSosire

                        || t("arrival")

                    }

                </h2>

                <div className="ticket-times">

                    🕒

                    {" "}

                    {

                        ticket.flight?.oraPlecare

                        || "-"

                    }

                    {" - "}

                    {

                        ticket.flight?.oraSosire

                        || "-"

                    }

                </div>

                <div className="ticket-price">

                    💶 {ticket.flight?.pret} €

                </div>

            </div>

            {/* CENTER */}
            <div className="ticket-center">

                {/* PASSENGER */}
                <div className="ticket-info">

                <span>

                    👤 {t("passenger")}

                </span>

                    <p>

                        {ticket.numePasager}

                    </p>

                </div>

                {/* SEAT */}
                <div className="ticket-info">

                <span>

                    💺 {t("seat")}

                </span>

                    <p>

                        {ticket.loc.rand}
                        {ticket.loc.litera}

                    </p>

                </div>

                {/* STATUS */}
                <div className="ticket-info">

                <span>

                    🎟️ {t("status")}

                </span>

                    <p
                        className={
                            ticket.status ===
                            "VANDUT"

                                ? "status-sold"

                                : "status-cancelled"
                        }
                    >

                        {
                            ticket.status === "VANDUT"

                                ? t("sold")

                                : t("cancelled")
                        }

                    </p>

                </div>

            </div>

            {/* RIGHT */}
            <div className="ticket-right">

                <button
                    className="ticket-btn edit-ticket-btn"

                    onClick={() =>
                        onEdit &&
                        onEdit(ticket)
                    }
                >

                    {t("edit")}

                </button>

                <button
                    className="ticket-btn cancel-ticket-btn"

                    onClick={() =>
                        onCancel &&
                        onCancel(ticket)
                    }
                >

                    {t("cancel")}

                </button>

                <button
                    className="ticket-btn pdf-ticket-btn"

                    onClick={() =>
                        onPdf &&
                        onPdf(ticket)
                    }
                >

                    PDF

                </button>

            </div>

        </div>
    );
}

export default TicketCard;