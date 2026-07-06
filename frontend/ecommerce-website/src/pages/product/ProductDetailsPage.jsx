import { useParams } from "react-router-dom";
import { useEffect, useState } from "react";
import api from "../../api/api";
import { Header } from "../../components/Header";
import { formatMoney } from "../../utils/money";
import { ReviewSection } from "../../components/ReviewSection";
import "./ProductDetailsPage.css";

export function ProductDetailsPage({
    cart,
    setCart,
    getCartItems,
    wishlist,
    getWishlist
}) {

    const { id } = useParams();

    const [product, setProduct] = useState(null);

    const [quantity, setQuantity] = useState(1);

    useEffect(() => {

        const getProduct = async () => {

            const response = await api.get(
                `/products/${id}`
            );

            setProduct(response.data);
        };

        getProduct();

    }, [id]);

    if (!product) {

        return <h2>Loading...</h2>;

    }

    const isWishlisted =
        wishlist?.some(
            item => item.productId === product.id
        );

    return (

        <>
            <Header
                cart={cart}
                setCart={setCart}
            />

            <div className="product-details-page">

                <div className="product-details-card">

                    <div className="details-image">

                        <img
                            src={`/${product.image}`}
                            alt={product.name}
                        />

                    </div>

                    <div className="details-info">

                        <h1>

                            {product.name}

                        </h1>

                        <h2>

                            {formatMoney(
                                product.priceCents
                            )}

                        </h2>

                        <div className="rating">

                            ⭐ {product.rating.stars}

                            ({product.rating.count} Reviews)

                        </div>

                        <div className="quantity-box">

                            <label>

                                Quantity

                            </label>

                            <select

                                value={quantity}

                                onChange={(e) =>
                                    setQuantity(
                                        Number(e.target.value)
                                    )
                                }

                            >

                                {[1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
                                    .map(num => (

                                        <option
                                            key={num}
                                            value={num}
                                        >
                                            {num}
                                        </option>

                                    ))}

                            </select>

                        </div>

                        <button

                            className="details-cart-btn"

                            onClick={async () => {

                                await api.post(
                                    "/cart-items",
                                    {
                                        productId:
                                            product.id,
                                        quantity,
                                        deliveryOptionId: 1
                                    }
                                );

                                getCartItems();

                                alert(
                                    "Added to Cart"
                                );

                            }}

                        >

                            🛒 Add To Cart

                        </button>

                        <button

                            className="details-wishlist-btn"

                            onClick={async () => {

                                if (isWishlisted) {

                                    await api.delete(
                                        `/wishlist/${product.id}`
                                    );

                                } else {

                                    await api.post(
                                        `/wishlist/${product.id}`
                                    );

                                }

                                getWishlist();

                            }}

                        >

                            {

                                isWishlisted ?

                                    "❤️ Remove Wishlist"

                                    :

                                    "🤍 Add Wishlist"

                            }

                        </button>

                    </div>

                </div>

                <ReviewSection
                    productId={product.id}
                />

            </div>

        </>

    );

}