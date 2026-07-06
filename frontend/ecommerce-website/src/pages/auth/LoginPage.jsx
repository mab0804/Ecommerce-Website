import { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";
import "./login-register.css";
import ReCAPTCHA from "react-google-recaptcha";

export function LoginPage({ getCartItems, getWishlist }) {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [captchaToken, setCaptchaToken] = useState("");
    const [error, setError] = useState("");
    const [message, setMessage] = useState("");

    const navigate = useNavigate();



    const login = async (e) => {
        e.preventDefault();

        if (!captchaToken) {
            setError("Please complete captcha verification");
            return;
        }

        try {
            const response = await axios.post(
                "http://localhost:3000/api/auth/login",
                {
                    username,
                    password,
                    captchaToken
                }
            );

            localStorage.setItem(
                "token",
                response.data.token
            );
            await getCartItems();
            await getWishlist();
            navigate("/");
        }
        catch (error) {
            alert("Invalid username or password");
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
                    Welcome Back
                </h1>

                <p className="auth-subtitle">
                    Login to continue shopping
                </p>

                <form
                    className="auth-form"
                    onSubmit={login}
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
                        type="password"
                        placeholder="Password"
                        value={password}
                        onChange={(e) =>
                            setPassword(e.target.value)
                        }
                        required
                    />
                    <ReCAPTCHA
                        sitekey={import.meta.env.VITE_RECAPTCHA_SITE_KEY}
                        onChange={(token) => setCaptchaToken(token)}
                    />
                    {
                        error && (
                            <div className="error-message">
                                {error}
                            </div>
                        )
                    }
                    <button
                        type="submit"
                        className="auth-button"
                    >
                        Login
                    </button>

                </form>

                <div className="auth-footer">
                    Don't have an account?{" "}
                    <Link
                        className="auth-link"
                        to="/register"
                    >
                        Register
                    </Link>
                </div>

            </div>
        </div>
    );
}