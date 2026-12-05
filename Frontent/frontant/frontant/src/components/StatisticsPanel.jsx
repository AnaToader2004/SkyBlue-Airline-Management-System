import React, {
    useEffect,
    useState
} from "react";

import {

    BarChart,
    Bar,

    XAxis,
    YAxis,

    Tooltip,
    CartesianGrid,

    ResponsiveContainer,

    PieChart,
    Pie,
    Cell,

    Legend

} from "recharts";

import "../styles/StatisticsPanel.css";

const COLORS = [

    "#6C63FF",
    "#FF6584",
    "#36D399",
    "#60A5FA",
    "#FBBF24",
    "#A78BFA",
    "#F472B6"

];

function StatisticsPanel({

                             selectedStatistic

                         }) {

    const [statistics, setStatistics] =
        useState([]);

    const [loading, setLoading] =
        useState(false);

    // =========================
    // FETCH STATISTICS
    // =========================
    useEffect(() => {

        if (!selectedStatistic) {
            return;
        }

        setLoading(true);

        fetch(

            `http://localhost:8084/api/statistics/${selectedStatistic}`

        )

            .then(response => response.json())

            .then(data => {

                setStatistics(data);

                setLoading(false);
            })

            .catch(error => {

                console.error(
                    "Statistics error:",
                    error
                );

                setLoading(false);
            });

    }, [selectedStatistic]);

    // =========================
    // TITLU DINAMIC
    // =========================
    const getTitle = () => {

        switch (selectedStatistic) {

            case "TICKETS":
                return "🎫 Tickets Sold";

            case "OCCUPANCY":
                return "💺 Occupancy Rate";

            case "DESTINATIONS":
                return "🌍 Popular Destinations";

            default:
                return "📊 Statistics";
        }
    };

    // =========================
    // CHART RENDER
    // =========================
    const renderChart = () => {

        // =========================
        // TICKETS SOLD
        // =========================
        if (
            selectedStatistic ===
            "TICKETS"
        ) {

            return (

                <ResponsiveContainer
                    width="100%"
                    height={420}
                >

                    <BarChart data={statistics}>

                        <CartesianGrid
                            strokeDasharray="3 3"
                        />

                        <XAxis
                            dataKey="flightNumber"
                        />

                        <YAxis />

                        <Tooltip />

                        <Bar
                            dataKey="ticketsSold"
                            fill="#6C63FF"
                            radius={[10, 10, 0, 0]}
                        />

                    </BarChart>

                </ResponsiveContainer>
            );
        }

        // =========================
        // OCCUPANCY
        // =========================
        if (
            selectedStatistic ===
            "OCCUPANCY"
        ) {

            return (

                <ResponsiveContainer
                    width="100%"
                    height={420}
                >

                    <PieChart>

                        <Pie
                            data={statistics}

                            dataKey="occupancyRate"

                            nameKey="flightNumber"

                            cx="50%"
                            cy="50%"

                            outerRadius={140}

                            label={({

                                        name,
                                        value

                                    }) =>

                                `${name}: ${value.toFixed(2)}%`
                            }
                        >

                            {
                                statistics.map(
                                    (
                                        entry,
                                        index
                                    ) => (

                                        <Cell
                                            key={index}
                                            fill={
                                                COLORS[
                                                index %
                                                COLORS.length
                                                    ]
                                            }
                                        />
                                    )
                                )
                            }

                        </Pie>

                        <Tooltip />

                        <Legend />

                    </PieChart>

                </ResponsiveContainer>
            );
        }

        // =========================
        // DESTINATIONS
        // =========================
        if (
            selectedStatistic ===
            "DESTINATIONS"
        ) {

            return (

                <ResponsiveContainer
                    width="100%"
                    height={420}
                >

                    <BarChart
                        data={statistics}
                        layout="vertical"
                    >

                        <CartesianGrid
                            strokeDasharray="3 3"
                        />

                        <XAxis
                            type="number"
                        />

                        <YAxis
                            dataKey="destination"
                            type="category"
                            width={150}
                        />

                        <Tooltip />

                        <Bar
                            dataKey="ticketsSold"
                            fill="#FF6584"
                            radius={[0, 10, 10, 0]}
                        />

                    </BarChart>

                </ResponsiveContainer>
            );
        }

        return null;
    };

    // =========================
    // RENDER
    // =========================
    return (

        <div className="statistics-panel">

            <h2>

                {
                    getTitle()
                }

            </h2>

            {

                loading ? (

                    <div className="statistics-loading">

                        Loading statistics...

                    </div>

                ) : statistics.length === 0 ? (

                    <div className="statistics-empty">

                        Nu există date.

                    </div>

                ) : (

                    <div className="statistics-chart">

                        {
                            renderChart()
                        }

                    </div>
                )
            }

        </div>
    );
}

export default StatisticsPanel;