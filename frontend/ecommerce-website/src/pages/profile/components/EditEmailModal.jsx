import { useState } from "react";
import api from "../../../api/api";

export function EditEmailModal({
    profile,
    loadProfile,
    closeModal
}) {

    const [newEmail, setNewEmail] =
        useState("");

    const [oldOtp, setOldOtp] =
        useState("");

    const [newOtp, setNewOtp] =
        useState("");

    const [otpSent, setOtpSent] =
        useState(false);

    const [
        sendingEmailOtp,
        setSendingEmailOtp
    ] = useState(false);

    const [message, setMessage] =
        useState("");

    const [error, setError] =
        useState("");

    const sendOtp = async () => {

        try {

            setSendingEmailOtp(true);

            await api.post(
                "/profile/send-email-change-otp",
                {
                    newEmail
                }
            );

            setOtpSent(true);

            setMessage(
                "OTP sent successfully."
            );

            setError("");

        } catch {

            setError(
                "Unable to send OTP."
            );

        } finally {

            setSendingEmailOtp(false);

        }
    };

    const verifyOtp = async () => {

        try {

            await api.post(
                "/profile/verify-email-change",
                {
                    newEmail,
                    oldOtp,
                    newOtp
                }
            );

            await loadProfile();

            closeModal();

        } catch {

            setError(
                "Invalid OTP."
            );

        }
    };

    return (

        <div className="modal-overlay">

            <div className="modal">

                <h2>
                    Change Email
                </h2>

                <label>
                    Current Email
                </label>

                <input
                    value={profile.email}
                    disabled
                />

                <label>
                    New Email
                </label>

                <input
                    type="email"
                    value={newEmail}
                    onChange={(e) =>
                        setNewEmail(
                            e.target.value
                        )
                    }
                />

                {
                    !otpSent ? (

                        <div className="modal-buttons">

                            <button
                                className="profile-btn"
                                disabled={sendingEmailOtp}
                                onClick={sendOtp}
                            >
                                {
                                    sendingEmailOtp
                                        ? "Sending OTP..."
                                        : "Send OTP"
                                }
                            </button>

                            <button
                                className="profile-btn secondary"
                                onClick={closeModal}
                            >
                                Cancel
                            </button>

                        </div>

                    ) : (

                        <>
                            <input
                                placeholder="Old Email OTP"
                                value={oldOtp}
                                onChange={(e) =>
                                    setOldOtp(e.target.value)
                                }
                            />

                            <input
                                placeholder="New Email OTP"
                                value={newOtp}
                                onChange={(e) =>
                                    setNewOtp(e.target.value)
                                }
                            />

                            <div className="modal-buttons">

                                <button
                                    className="profile-btn"
                                    onClick={verifyOtp}
                                >
                                    Verify & Update
                                </button>

                                <button
                                    className="profile-btn secondary"
                                    onClick={closeModal}
                                >
                                    Cancel
                                </button>

                            </div>
                        </>
                    )
                }
            </div>

        </div>

    );
}