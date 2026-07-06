import { useEffect, useState } from "react";
import api from "../../api/api";
import { Header } from "../../components/Header";
import { formatMoney } from "../../utils/money";
import "./DashboardPage.css";

export function DashboardPage({
    cart,
    setCart,
    searchProducts
}) {

    const [dashboard, setDashboard] = useState(null);

    useEffect(() => {

        const getDashboard = async () => {

            const response =
                await api.get("/dashboard");

            setDashboard(response.data);
        };

        getDashboard();

    }, []);

    if (!dashboard) {
        return <h2>Loading...</h2>;
    }

    return (

        <>
            <Header
                cart={cart}
                setCart={setCart}
                searchProducts={searchProducts}
            />

            <div className="dashboard-page">

                <h1>
                    Welcome Back 👋
                </h1>

                <div className="dashboard-grid">

                    <div className="dashboard-card">

                        <h2>📦</h2>

                        <h3>
                            {dashboard.totalOrders}
                        </h3>

                        <p>Total Orders</p>

                    </div>

                    <div className="dashboard-card">

                        <h2>❤️</h2>

                        <h3>
                            {dashboard.wishlistItems}
                        </h3>

                        <p>Wishlist Items</p>

                    </div>

                    <div className="dashboard-card">

                        <h2>⭐</h2>

                        <h3>
                            {dashboard.reviews}
                        </h3>

                        <p>Reviews</p>

                    </div>

                    <div className="dashboard-card">

                        <h2>💰</h2>

                        <h3>
                            {formatMoney(
                                dashboard.totalSpent
                            )}
                        </h3>

                        <p>Total Spent</p>

                    </div>

                </div>

            </div>

        </>

    );

}