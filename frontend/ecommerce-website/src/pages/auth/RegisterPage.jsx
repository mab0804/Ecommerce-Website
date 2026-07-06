import { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";
import "./login-register.css";
import ReCAPTCHA from "react-google-recaptcha";
import "../../App.css"

export function RegisterPage() {

    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [otp, setOtp] = useState("");
    const [otpSent, setOtpSent] = useState(false);
    const [sendingOtp, setSendingOtp] = useState(false);
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");
    const [captchaToken, setCaptchaToken] = useState("");

    const navigate = useNavigate();

    const sendOtp = async () => {

        if (!captchaToken) {
            setError("Complete captcha first");
            return;
        }

        try {
            setSendingOtp(true);

            await axios.post(
                "http://localhost:3000/api/auth/send-otp",
                {
                    email,
                    captchaToken
                }
            );

            setError("");
            setMessage(
                "OTP sent successfully to your email."
            );

            setOtpSent(true);

        } catch (error) {

            setMessage("");
            setError("Failed to send OTP.");

        } finally {

            setSendingOtp(false);
        }
    };

    const register = async (e) => {

        e.preventDefault();

        try {

            const response = await axios.post(
                "http://localhost:3000/api/auth/register",
                {
                    username,
                    email,
                    password,
                    otp,
                    captchaToken
                }
            );

            setMessage("Registration successful! Redirecting to login...");

            setTimeout(() => {
                navigate("/login");
            }, 1500);

            navigate("/login");

        } catch (error) {

            setError(
                error.response?.data ||
                "Registration failed"
            );
        }
    };

    return (
        <div className="auth-container">

            <div className="auth-card">

                <img
                    src="/images/logo-green.png"
                    className="auth-logo"
                    alt="logo"
                />

                <h1 className="auth-title">
                    Create Account
                </h1>

                <p className="auth-subtitle">
                    Join us and start shopping
                </p>

                <form
                    className="auth-form"
                    onSubmit={register}
                >

                    <input
                        className="auth-input"
                        type="text"
                        placeholder="Username"
                        value={username}
                        onChange={(e) =>
                            setUsername(e.target.value)
                        }
                        required
                    />

                    <input
                        className="auth-input"
                        type="email"
                        placeholder="Email Address"
                        value={email}
                        onChange={(e) =>
                            setEmail(e.target.value)
                        }
                        required
                    />
                    <ReCAPTCHA
                        sitekey={import.meta.env.VITE_RECAPTCHA_SITE_KEY}
                        onChange={(token) => setCaptchaToken(token)}
                    />
                    <button
                        type="button"
                        disabled={sendingOtp}
                        onClick={sendOtp}
                        className="auth-button"
                    >
                        {
                            sendingOtp
                                ? <>
                                    <span className="spinner"></span>
                                    Sending Otp...
                                </>
                                : "Send OTP"
                        }
                    </button>

                    {
                        message && (
                            <div className="success-message">
                                {message}
                            </div>
                        )
                    }

                    {
                        error && (
                            <div className="error-message">
                                {error}
                            </div>
                        )
                    }

                    {
                        otpSent &&
                        <input
                            className="auth-input"
                            type="text"
                            placeholder="Enter OTP"
                            value={otp}
                            onChange={(e) =>
                                setOtp(e.target.value)
                            }
                            required
                        />
                    }

                    <input
                        className="auth-input"
                        type="password"
                        placeholder="Password"
                        value={password}
                        onChange={(e) =>
                            setPassword(e.target.value)
                        }
                        required
                    />

                    <button
                        type="submit"
                        className="auth-button"
                    >
                        Register
                    </button>

                </form>

                <div className="auth-footer">
                    Already have an account?{" "}
                    <Link
                        className="auth-link"
                        to="/login"
                    >
                        Login
                    </Link>
                </div>

            </div>

        </div>
    );
}