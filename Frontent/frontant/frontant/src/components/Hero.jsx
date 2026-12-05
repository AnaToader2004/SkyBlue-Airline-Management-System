import { useTranslation } from "react-i18next";

import "../styles/Hero.css";

function Hero() {

    const { t } = useTranslation();

    return (

        <section className="hero">

            <div className="hero-overlay">

                <h1>
                    {t("hero_title")}
                </h1>

                <p>
                    {t("hero_description")}
                </p>

            </div>

        </section>
    );
}

export default Hero;