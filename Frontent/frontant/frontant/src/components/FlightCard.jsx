import "../styles/FlightCard.css";
import { useTranslation } from "react-i18next";

function FlightCard({ flight }) {

    const { t } = useTranslation();
    return (

        <div className="flight-card">

            <div className="flight-card-header">

                <h2>

                    {flight.aeroportPlecare}

                    {" → "}

                    {flight.aeroportSosire}

                </h2>

                <span className="flight-status">

                {flight.status}

            </span>

            </div>

            <div className="flight-card-body">

                <p>

                    <strong>
                        {t("flight_number")}:
                    </strong>

                    {" "}

                    {flight.numarZbor}

                </p>

                <p>

                    <strong>
                        {t("departure_time")}:
                    </strong>

                    {" "}

                    {flight.oraPlecare}

                </p>

                <p>

                    <strong>
                        {t("arrival_time")}:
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

            </div>

        </div>
    );
}

export default FlightCard;