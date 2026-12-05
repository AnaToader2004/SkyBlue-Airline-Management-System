// components/UserManagement.jsx

import { useEffect, useState } from "react";

import UserForm from "./UserForm";

import "../styles/UserManagement.css";
import { useTranslation } from "react-i18next";

function UserManagement() {

    const { t } = useTranslation();
    const [users, setUsers] = useState([]);

    const [filter, setFilter] = useState("All");

    const [showModal, setShowModal] = useState(false);

    const [selectedUser, setSelectedUser] = useState(null);

    const [formData, setFormData] = useState({
        username: "",
        email: "",
        parola: "",
        phoneNumber: "",
        tipUtilizator: "ANGAJAT"
    });

    // =============================
    // FETCH USERS
    // =============================
    const fetchUsers = async () => {

        try {

            const response =
                await fetch(
                    "http://localhost:8084/api/users"
                );

            if (!response.ok) {

                throw new Error(
                    "Fetch users failed"
                );
            }

            const data =
                await response.json();

            setUsers(data);

        } catch (error) {

            console.error(
                "Eroare fetch users:",
                error
            );
        }
    };

    // =============================
    // LOAD USERS
    // =============================
    useEffect(() => {

        fetchUsers();

    }, []);

    // =============================
    // FILTER USERS
    // =============================
    const filteredUsers =
        filter === "All"
            ? users
            : users.filter(
                (u) =>
                    u.tipUtilizator === filter
            );

    // =============================
    // HANDLE CHANGE
    // =============================
    const handleChange = (e) => {

        const { name, value } = e.target;

        setFormData({
            ...formData,
            [name]: value
        });
    };

    // =============================
    // OPEN CREATE MODAL
    // =============================
    const openCreateModal = () => {

        setSelectedUser(null);

        setFormData({
            username: "",
            email: "",
            parola: "",
            phoneNumber: "",
            tipUtilizator: "ANGAJAT"
        });

        setShowModal(true);
    };

    // =============================
    // OPEN EDIT MODAL
    // =============================
    const openEditModal = (user) => {

        setSelectedUser(user);

        setFormData({
            username: user.username,
            email: user.email,
            parola: "",
            phoneNumber: user.phoneNumber || "",
            tipUtilizator: user.tipUtilizator
        });

        setShowModal(true);
    };

    // =============================
    // SAVE USER
    // =============================
    const handleSave = async () => {

        try {

            const method =
                selectedUser
                    ? "PUT"
                    : "POST";

            const bodyData =
                selectedUser
                    ? {
                        ...formData,
                        id: selectedUser.id
                    }
                    : formData;

            console.log(
                JSON.stringify(bodyData, null, 2)
            );

            const response =
                await fetch(
                    "http://localhost:8084/api/users",
                    {
                        method: method,
                        headers: {
                            "Content-Type":
                                "application/json"
                        },
                        body: JSON.stringify(bodyData)
                    }
                );

            if (!response.ok) {

                throw new Error(
                    "Save failed"
                );
            }

            alert(
                selectedUser
                    ? "User actualizat!"
                    : "User creat!"
            );

            setShowModal(false);

            setSelectedUser(null);

            fetchUsers();

        } catch (error) {

            console.error(error);

            alert("Eroare server!");
        }
    };

    // =============================
    // DELETE USER
    // =============================
    const handleDelete = async (id) => {

        const confirmDelete =
            window.confirm(
                "Sigur dorești să ștergi utilizatorul?"
            );

        if (!confirmDelete) {
            return;
        }

        try {

            const response =
                await fetch(
                    `http://localhost:8084/api/users/${id}`,
                    {
                        method: "DELETE"
                    }
                );

            if (!response.ok) {

                throw new Error(
                    "Delete failed"
                );
            }

            alert("User șters!");

            fetchUsers();

        } catch (error) {

            console.error(
                "Delete error:",
                error
            );

            alert("Eroare ștergere!");
        }
    };

    // =============================
    // EXPORT CSV
    // =============================
    const handleExportUsersCSV =
        async () => {

            try {

                const response =
                    await fetch(
                        "http://localhost:8084/export/users/CSV"
                    );

                if (!response.ok) {

                    throw new Error(
                        "Export failed"
                    );
                }

                const data =
                    await response.text();

                const blob =
                    new Blob(
                        [data],
                        {
                            type: "text/csv"
                        }
                    );

                const url =
                    window.URL.createObjectURL(blob);

                const link =
                    document.createElement("a");

                link.href = url;

                link.download =
                    "utilizatori.csv";

                document.body.appendChild(link);

                link.click();

                document.body.removeChild(link);

                window.URL.revokeObjectURL(url);

            } catch (error) {

                console.error(error);

                alert(
                    "Export utilizatori eșuat!"
                );
            }
        };

    return (

        <>

            {/* =========================
            USERS ACTIONS
        ========================= */}
            <div className="users-actions">

                <select
                    onChange={(e) =>
                        setFilter(e.target.value)
                    }

                    className="filter-select"
                >

                    <option value="All">
                        {t("all_users")}
                    </option>

                    <option value="ADMINISTRATOR">
                        {t("administrators")}
                    </option>

                    <option value="MANAGER">
                        {t("managers")}
                    </option>

                    <option value="ANGAJAT">
                        {t("employees")}
                    </option>

                </select>

                <button
                    className="add-user-btn"

                    onClick={openCreateModal}
                >

                    + {t("add_user")}

                </button>

            </div>

            {/* =========================
            TABLE
        ========================= */}
            <div className="table-container">

                <table className="flight-table">

                    <thead>

                    <tr>

                        <th>
                            {t("username")}
                        </th>

                        <th>
                            {t("email")}
                        </th>

                        <th>
                            {t("phone")}
                        </th>

                        <th>
                            {t("role")}
                        </th>

                        <th
                            style={{
                                textAlign: "center"
                            }}
                        >
                            {t("actions")}
                        </th>

                    </tr>

                    </thead>

                    <tbody>

                    {filteredUsers.map((user) => (

                        <tr key={user.id}>

                            <td>

                                <strong>
                                    {user.username}
                                </strong>

                            </td>

                            <td>
                                {user.email}
                            </td>

                            <td>
                                {user.phoneNumber}
                            </td>

                            <td>

                            <span
                                className={`role-badge ${user.tipUtilizator}`}
                            >

                                {user.tipUtilizator}

                            </span>

                            </td>

                            <td
                                style={{
                                    textAlign: "center"
                                }}
                            >

                                <button
                                    className="edit-btn"

                                    onClick={() =>
                                        openEditModal(user)
                                    }
                                >

                                    {t("edit")}

                                </button>

                                <button
                                    className="delete-btn"

                                    onClick={() =>
                                        handleDelete(user.id)
                                    }
                                >

                                    {t("delete")}

                                </button>

                            </td>

                        </tr>

                    ))}

                    </tbody>

                </table>

            </div>

            {/* =========================
            EXPORT BUTTON
        ========================= */}
            <div className="dashboard-buttons">

                <button
                    onClick={
                        handleExportUsersCSV
                    }
                >

                    {t("export_users_csv")}

                </button>

            </div>

            {/* =========================
            MODAL
        ========================= */}
            <UserForm
                showModal={showModal}

                setShowModal={setShowModal}

                formData={formData}

                handleChange={handleChange}

                handleSave={handleSave}

                selectedUser={selectedUser}
            />

        </>
    );
}

export default UserManagement;