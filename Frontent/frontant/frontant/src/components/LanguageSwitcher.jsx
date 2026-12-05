import { useTranslation } from "react-i18next";

function LanguageSwitcher() {

    const { i18n } = useTranslation();

    const changeLanguage = (lng) => {
        i18n.changeLanguage(lng);
    };

    return (
        <div style={{ display: "flex", gap: "10px" }}>

            <button onClick={() => changeLanguage("ro")}>
                RO
            </button>

            <button onClick={() => changeLanguage("en")}>
                EN
            </button>

            <button onClick={() => changeLanguage("fr")}>
                FR
            </button>

        </div>
    );
}

export default LanguageSwitcher;