// components/UserForm.jsx

import "../styles/UserForm.css";
import { useTranslation } from "react-i18next";

function UserForm({
                      showModal,
                      setShowModal,
                      formData,
                      handleChange,
                      handleSave,
                      selectedUser
                  }) {
    const { t } = useTranslation();

    if (!showModal) {
        return null;
    }

    return (

        <div className="modal-overlay">

            <div className="modal">

                <h2>

                    {
                        selectedUser

                            ? t("edit_user")

                            : t("create_user")
                    }

                </h2>

                <form className="modal-form">

                    <input
                        type="text"

                        name="username"

                        placeholder={t("username")}

                        value={formData.username}

                        onChange={handleChange}
                    />

                    <input
                        type="email"

                        name="email"

                        placeholder={t("email")}

                        value={formData.email}

                        onChange={handleChange}
                    />

                    <input
                        type="text"

                        name="phoneNumber"

                        placeholder={t("phone_placeholder")}

                        value={formData.phoneNumber}

                        onChange={handleChange}
                    />

                    <input
                        type="password"

                        name="parola"

                        placeholder={t("password")}

                        value={formData.parola}

                        onChange={handleChange}
                    />

                    <select
                        name="tipUtilizator"

                        value={formData.tipUtilizator}

                        onChange={handleChange}
                    >

                        <option value="ADMINISTRATOR">
                            {t("administrator")}
                        </option>

                        <option value="MANAGER">
                            {t("manager")}
                        </option>

                        <option value="ANGAJAT">
                            {t("employee")}
                        </option>

                    </select>

                    <div className="modal-buttons">

                        <button
                            type="button"

                            className="save-btn"

                            onClick={handleSave}
                        >

                            {t("save")}

                        </button>

                        <button
                            type="button"

                            className="cancel-btn"

                            onClick={() =>
                                setShowModal(false)
                            }
                        >

                            {t("cancel")}

                        </button>

                    </div>

                </form>

            </div>

        </div>
    );
}

export default UserForm;