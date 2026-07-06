import { formatMoney }
from "../../../utils/money";

export function ProfileStats({
    profile
}) {

    return (
        <div className="profile-stats">

            <div className="stat-card">
                <h3>📦</h3>
                <h2>
                    {profile.totalOrders}
                </h2>
                <p>Total Orders</p>
            </div>

            <div className="stat-card">
                <h3>❤️</h3>
                <h2>
                    {profile.wishlistItems}
                </h2>
                <p>Wishlist Items</p>
            </div>

            <div className="stat-card">
                <h3>⭐</h3>
                <h2>
                    {profile.reviews}
                </h2>
                <p>Reviews</p>
            </div>

            <div className="stat-card">
                <h3>💰</h3>
                <h2>
                    {
                        formatMoney(
                            profile.totalSpent
                        )
                    }
                </h2>
                <p>Total Spent</p>
            </div>

        </div>
    );
}