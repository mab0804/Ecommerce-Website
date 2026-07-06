import { formatMoney } from "../../utils/money";
import dayjs from "dayjs";
import { DeliveryOptions } from "./DeliveryOptions";
import api from "../../api/api";
export function OrderSummary({ cart, deliveryOption, getCartItems }) {


    return (
        <div className="order-summary">
            {deliveryOption.length > 0 && cart.map((cartItem) => {
                const selectedDeliveryOption = deliveryOption.find(
                    option => String(option.id) === String(cartItem.deliveryOptionId)
                )

                const deleteCartItem = async () => {
                    await api.delete(`/cart-items/${cartItem.productId}`);
                    await getCartItems();
                }

                const updateCartItem = async (newQuantity) => {
                    await api.put(`/cart-items/${cartItem.productId}`, {
                        quantity: newQuantity
                    });
                    await getCartItems();
                }
                return (
                    <div key={cartItem.productId} className="cart-item-container">
                        <div className="delivery-date">
                            {dayjs(selectedDeliveryOption.estimatedDeliveryTimeMs)
                                .format('dddd, MMMM D')}
                        </div>

                        <div className="cart-item-details-grid">
                            <img className="product-image"
                                src={cartItem.product.image} />

                            <div className="cart-item-details">
                                <div className="product-name">
                                    {cartItem.product.name}
                                </div>
                                <div className="product-price">
                                    {formatMoney(cartItem.product.priceCents)}
                                </div>
                                <div className="product-quantity">
                                    <span className="update-quantity-link link-primary"
                                        onClick={() => {
                                            updateCartItem(cartItem.quantity - 1)
                                        }}
                                    >
                                        -
                                    </span>
                                    <span>
                                        <span className="quantity-label"> Quantity: {cartItem.quantity}</span>
                                    </span>
                                    <span className="update-quantity-link link-primary"
                                        onClick={() => {
                                            updateCartItem(cartItem.quantity + 1)
                                        }}
                                    >
                                        +
                                    </span>
                                    <span className="delete-quantity-link link-primary"
                                        onClick={deleteCartItem}
                                    >
                                        Delete
                                    </span>
                                </div>
                            </div>
                            <div className="delivery-options">
                                <div className="delivery-options-title">
                                    Choose a delivery option:
                                </div>

                                {deliveryOption.map((option) => {
                                    let priceString = "FREE Shipping";

                                    if (option.priceCents > 0) {
                                        priceString = `${formatMoney(option.priceCents)} - Shipping`;
                                    }

                                    return (
                                        <DeliveryOptions
                                            key={option.id}
                                            priceString={priceString}
                                            cartItem={cartItem}
                                            option={option}
                                            getCartItems={getCartItems}
                                        />
                                    );
                                })}
                            </div>
                        </div>
                    </div>

                );
            })}

        </div>
    );
}