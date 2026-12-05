import "../styles/FlightTable.css";
import { useTranslation } from "react-i18next";
function FlightTable({

                         flights,
                         onEdit,
                         onDelete,
                         onAdd

                     }) {

    const { t } = useTranslation();

    return (

        <div className="flight-table-container">

            {/* HEADER */}
            <div className="table-header">

                <h2 className="table-title">

                    {t("flight_management")}

                </h2>

                <button
                    className="add-flight-btn"

                    onClick={onAdd}
                >

                    + {t("add_flight")}

                </button>

            </div>

            {/* TABLE */}
            <table className="flight-table">

                <thead>

                <tr>

                    <th>
                        {t("flight_number_short")}
                    </th>

                    <th>
                        {t("departure_airport")}
                    </th>

                    <th>
                        {t("arrival_airport")}
                    </th>

                    <th>
                        {t("departure_time")}
                    </th>

                    <th>
                        {t("arrival_time")}
                    </th>

                    <th>
                        {t("price")}
                    </th>

                    <th>
                        {t("seats")}
                    </th>

                    <th>
                        {t("status")}
                    </th>

                    <th>
                        {t("actions")}
                    </th>

                </tr>

                </thead>

                <tbody>

                {flights.length > 0 ? (

                    flights.map((flight) => (

                        <tr key={flight.id}>

                            <td>
                                {flight.numarZbor}
                            </td>

                            <td>
                                {flight.aeroportPlecare}
                            </td>

                            <td>
                                {flight.aeroportSosire}
                            </td>

                            <td>
                                {flight.oraPlecare}
                            </td>

                            <td>
                                {flight.oraSosire}
                            </td>

                            <td>
                                {flight.pret} €
                            </td>

                            <td>
                                {flight.locuriDisponibile}
                            </td>

                            <td>
                                {flight.status}
                            </td>

                            <td className="actions">

                                <button
                                    className="edit-btn"

                                    onClick={() =>
                                        onEdit(flight)
                                    }
                                >

                                    {t("edit")}

                                </button>

                                <button
                                    className="delete-btn"

                                    onClick={() =>
                                        onDelete(flight.id)
                                    }
                                >

                                    {t("delete")}

                                </button>

                            </td>

                        </tr>

                    ))

                ) : (

                    <tr>

                        <td
                            colSpan="9"

                            className="no-flights"
                        >

                            {t("no_flights")}

                        </td>

                    </tr>

                )}

                </tbody>

            </table>

        </div>
    );
}

export default FlightTable;