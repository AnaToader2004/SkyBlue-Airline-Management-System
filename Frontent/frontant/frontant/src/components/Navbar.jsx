import { Link, useLocation, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";

import { useTranslation } from "react-i18next";

import "../styles/Navbar.css";

import LanguageSwitcher from "../components/LanguageSwitcher";

function Navbar() {

    const [loggedUser, setLoggedUser] = useState(null);

    const location = useLocation();

    const navigate = useNavigate();

    const { t } = useTranslation();

    useEffect(() => {

        const user =
            JSON.parse(
                localStorage.getItem("user")
            );

        setLoggedUser(user);

    }, [location]);

    const handleLogout = () => {

        // REMOVE USER
        localStorage.removeItem("user");

        setLoggedUser(null);

        // REDIRECT HOME
        navigate("/");
    };

    return (

        <nav className="navbar">

            {/* LOGO */}
            <h1
                className="logo"

                onClick={() => navigate("/")}

                style={{ cursor: "pointer" }}
            >
                SKYBLU
            </h1>

            {/* RIGHT SIDE */}
            <div className="navbar-right">

                {/* LANGUAGE SWITCHER */}
                <LanguageSwitcher />

                {/* LOGIN / LOGOUT */}
                {
                    loggedUser ? (

                        <button
                            className="login-btn"

                            onClick={handleLogout}
                        >
                            {t("logout")}
                        </button>

                    ) : (

                        <Link to="/login">

                            <button className="login-btn">

                                {t("login")}

                            </button>

                        </Link>
                    )
                }

            </div>

        </nav>
    );
}

export default Navbar;