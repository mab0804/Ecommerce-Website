import { useState } from "react";
import api from "../../../api/api";

export function ChangePasswordModal({
    closeModal
}) {

    const [oldPassword,
        setOldPassword] =
        useState("");

    const [newPassword,
        setNewPassword] =
        useState("");

    const [confirmPassword,
        setConfirmPassword] =
        useState("");

    const [message,
        setMessage] =
        useState("");

    const [error,
        setError] =
        useState("");

    const changePassword =
        async () => {

            if (
                newPassword !==
                confirmPassword
            ) {

                setError(
                    "Passwords do not match"
                );

                return;
            }

            try {

                await api.put(
                    "/profile/change-password",
                    {
                        oldPassword,
                        newPassword
                    }
                );

                setMessage(
                    "Password updated successfully"
                );

                setError("");

                setTimeout(
                    closeModal,
                    1500
                );

            } catch {

                setError(
                    "Current password is incorrect"
                );

            }
        };

    return (

        <div className="modal-overlay">

            <div className="modal">

                <h2>
                    Change Password
                </h2>

                <input
                    type="password"
                    placeholder=
                    "Current Password"
                    value={
                        oldPassword
                    }
                    onChange={(e) =>
                        setOldPassword(
                            e.target.value
                        )
                    }
                />

                <input
                    type="password"
                    placeholder=
                    "New Password"
                    value={
                        newPassword
                    }
                    onChange={(e) =>
                        setNewPassword(
                            e.target.value
                        )
                    }
                />

                <input
                    type="password"
                    placeholder=
                    "Confirm Password"
                    value={
                        confirmPassword
                    }
                    onChange={(e) =>
                        setConfirmPassword(
                            e.target.value
                        )
                    }
                />

                {
                    message &&
                    <div
                        className=
                        "success-message"
                    >
                        {message}
                    </div>
                }

                {
                    error &&
                    <div
                        className=
                        "error-message"
                    >
                        {error}
                    </div>
                }

                <div className="modal-buttons">

                    <button
                        className="profile-btn"
                        onClick={changePassword}
                    >
                        Change Password
                    </button>

                    <button
                        className="profile-btn secondary"
                        onClick={closeModal}
                    >
                        Cancel
                    </button>

                </div>

            </div>

        </div>

    );
}