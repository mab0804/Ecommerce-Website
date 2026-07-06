import { useEffect, useState } from "react";
import api from "../../api/api";
import { Header } from "../../components/Header";
import { formatMoney } from "../../utils/money";
import "./WishlistPage.css";

export function WishlistPage({
    cart,
    setCart,
    getCartItems,
    wishlist,
    getWishlist
}) {


    const [addedToCart, setAddedToCart] = useState(null);

    return (
        <>
            <Header
                cart={cart}
                setCart={setCart}
            />

            <div className="wishlist-page">

                <h1 className="wishlist-title">
                    ❤️ My Wishlist
                </h1>

                {
                    wishlist.length === 0 && (
                        <div className="empty-wishlist">
                            <h2>
                                Your wishlist is empty
                            </h2>

                            <p>
                                Save your favorite products here and shop later.
                            </p>
                        </div>
                    )
                }

                <div className="wishlist-grid">

                    {
                        wishlist.map((item) => (

                            <div
                                className="wishlist-card"
                                key={item.id}
                            >

                                <div className="wishlist-image-container">
                                    <img
                                        className="wishlist-image"
                                        src={item.product.image}
                                        alt={item.product.name}
                                    />
                                </div>

                                <div className="wishlist-name">
                                    {item.product.name}
                                </div>

                                <div className="wishlist-price">
                                    {formatMoney(
                                        item.product.priceCents
                                    )}
                                </div>

                                <div className="wishlist-buttons">

                                    <button
                                        className="move-cart-btn"
                                        onClick={async () => {

                                            await api.post(
                                                "/cart-items",
                                                {
                                                    productId:
                                                        item.product.id,
                                                    quantity: 1,
                                                    deliveryOptionId: 1
                                                }
                                            );

                                            await getCartItems();
                                            setAddedToCart(item.product.id);

                                            setTimeout(() => {
                                                setAddedToCart(null);
                                            }, 2000);

                                        }}
                                    >
                                        {
                                            addedToCart === item.product.id
                                                ? "✓ Added to Cart"
                                                : "🛒 Add To Cart"
                                        }
                                    </button>

                                    <button
                                        className="remove-btn"
                                        onClick={async () => {

                                            await api.delete(
                                                `/wishlist/${item.product.id}`
                                            );

                                            await getWishlist();

                                        }}
                                    >
                                        ❌ Remove
                                    </button>

                                </div>

                            </div>
                        ))
                    }

                </div>
            </div>
        </>
    );
}