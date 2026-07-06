import { useEffect, useState } from "react";
import api from "../../api/api";
import { Header } from "../../components/Header";

import { ProfileCard }
from "./components/ProfileCard";

import { ProfileStats }
from "./components/ProfileStats";

import { EditEmailModal }
from "./components/EditEmailModal";

import { ChangePasswordModal }
from "./components/ChangePasswordModal";

import "./ProfilePage.css";

export function ProfilePage({
    cart,
    setCart,
    searchProducts
}) {

    const [profile,
        setProfile] =
        useState(null);

    const [
        showEditModal,
        setShowEditModal
    ] = useState(false);

    const [
        showPasswordModal,
        setShowPasswordModal
    ] = useState(false);

    const loadProfile =
        async () => {

        const response =
            await api.get(
                "/profile"
            );

        setProfile(
            response.data
        );
    };

    useEffect(() => {
        loadProfile();
    }, []);

    if (!profile) {
        return <h2>Loading...</h2>;
    }

    return (
        <>
            <Header
                cart={cart}
                setCart={setCart}
                searchProducts={
                    searchProducts
                }
            />

            <div className="profile-page">

                <ProfileCard
                    profile={profile}
                />

                <ProfileStats
                    profile={profile}
                />

                <div
                    className=
                    "profile-actions"
                >

                    <button
                        className=
                        "profile-btn"
                        onClick={() =>
                            setShowEditModal(
                                true
                            )
                        }
                    >
                        Edit Email
                    </button>

                    <button
                        className=
                        "profile-btn secondary"
                        onClick={() =>
                            setShowPasswordModal(
                                true
                            )
                        }
                    >
                        Change Password
                    </button>

                </div>

            </div>

            {
                showEditModal &&
                <EditEmailModal
                    profile={profile}
                    loadProfile={
                        loadProfile
                    }
                    closeModal={() =>
                        setShowEditModal(
                            false
                        )
                    }
                />
            }

            {
                showPasswordModal &&
                <ChangePasswordModal
                    closeModal={() =>
                        setShowPasswordModal(
                            false
                        )
                    }
                />
            }

        </>
    );
}