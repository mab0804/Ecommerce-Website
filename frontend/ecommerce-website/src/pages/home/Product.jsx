import { useState } from "react";
import { formatMoney } from "../../utils/money";
import api from "../../api/api";
import { useNavigate } from "react-router-dom";
import { Link } from "react-router-dom";

export function Product({ product, getCartItems, wishlist, getWishlist }) {

    const [quantity, setQuantity] = useState(1);
    const isWishlisted = wishlist?.some(
        item => item.productId === product.id
    );
    const navigate = useNavigate();
    
    return (
        <div className="product-container">
            
            <Link
                to={`/product/${product.id}`}
                className="product-image-container"
            >
                <img className="product-image"
                    src={product.image} />
            </Link>

            <Link
                to={`/product/${product.id}`}
                 className="product-link"
            >
                <div className="product-name limit-text-to-2-lines">
                    {product.name}
                </div>
            </Link>

            <div className="product-rating-container">
                <img className="product-rating-stars"
                    src={`images/ratings/rating-${product.rating.stars * 10}.png`} />
                <div className="product-rating-count link-primary">
                    {product.rating.count}
                </div>
            </div>

            <div className="product-price">
                {formatMoney(product.priceCents)}
            </div>

            <div className="product-quantity-container">
                <select
                    value={quantity}
                    onChange={(e) => {
                        setQuantity(Number(e.target.value));
                    }}
                >
                    <option value="1">1</option>
                    <option value="2">2</option>
                    <option value="3">3</option>
                    <option value="4">4</option>
                    <option value="5">5</option>
                    <option value="6">6</option>
                    <option value="7">7</option>
                    <option value="8">8</option>
                    <option value="9">9</option>
                    <option value="10">10</option>
                </select>
            </div>

            <div className="product-spacer"></div>

            <div className="added-to-cart">
                <img src="images/icons/checkmark.png" />
                Added
            </div>

            <button
                className="wishlist-button"
                onClick={async () => {

                    const token = localStorage.getItem("token");

                    if (!token) {
                        navigate("/login");
                        return;
                    }

                    if (isWishlisted) {

                        await api.delete(
                            `/wishlist/${product.id}`
                        );

                    } else {

                        await api.post(
                            `/wishlist/${product.id}`
                        );
                    }

                    await getWishlist();
                }}
            >
                {isWishlisted ? "❤️ Remove Wishlist" : "🤍 Add Wishlist"}
            </button>

            <button className="add-to-cart-button button-primary"
                onClick={async () => {

                    const token = localStorage.getItem("token");

                    if (!token) {
                        navigate("/login");
                        return;
                    }

                    await api.post("/cart-items", {
                        productId: product.id,
                        quantity: quantity,
                        deliveryOptionId: 1
                    });

                    await getCartItems();
                }}
            >
                Add to Cart
            </button>
        </div>
    );

}