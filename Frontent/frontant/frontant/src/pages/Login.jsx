import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";

import "../styles/Login.css";
import { useTranslation } from "react-i18next";

function Login() {

    const { t } = useTranslation();
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");

    const navigate = useNavigate();

    const handleLogin = async (e) => {

        e.preventDefault();

        try {

            const response = await fetch(
                "http://localhost:8084/api/users/login",
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json",
                    },

                    body: JSON.stringify({
                        email: email,
                        password: password,
                    }),
                }
            );

            if (!response.ok) {

                const text =
                    await response.text();

                console.error(
                    "SERVER ERROR:",
                    text
                );

                throw new Error(text);
            }

            const data =
                await response.json();

            console.log("USER:", data);

            alert(
                "Autentificare reușită!"
            );

            localStorage.setItem(
                "user",
                JSON.stringify(data)
            );

            // =========================
            // REDIRECT BY ROLE
            // =========================

            window.location.href = data.tipUtilizator === "ADMINISTRATOR" ? "/admin" :
                data.tipUtilizator === "MANAGER" ? "/manager" : "/employee";

        } catch (error) {

            console.error(
                "EROARE LOGIN:",
                error
            );

            alert(
                error.message ||
                "Email sau parolă greșită!"
            );
        }
    };

    return (

        <div className="login-page">

            <div className="login-card">

                <div className="login-left">

                    <h1 className="skyblu-logo">
                        SKYBlu
                    </h1>

                    <p>
                        {t("login_hero_text")}
                    </p>

                </div>

                <div className="login-right">

                    <h2>
                        {t("login")}
                    </h2>

                    <p className="login-subtitle">

                        {t("login_subtitle")}

                    </p>

                    <form
                        className="login-form"
                        onSubmit={handleLogin}
                    >

                        <input
                            type="email"

                            placeholder={t("email")}

                            value={email}

                            onChange={(e) =>
                                setEmail(e.target.value)
                            }

                            required
                        />

                        <input
                            type="password"

                            placeholder={t("password")}

                            value={password}

                            onChange={(e) =>
                                setPassword(e.target.value)
                            }

                            required
                        />

                        <button type="submit">

                            {t("login")}

                        </button>

                    </form>

                    <Link
                        to="/"
                        className="back-home"
                    >

                        {t("back_home")}

                    </Link>

                </div>

            </div>

        </div>
    );
}

export default Login;