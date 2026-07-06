import dayjs from "dayjs";
import api from "../../api/api";
export function DeliveryOptions({priceString,cartItem, option, getCartItems}) {
    return (
        <div key={option.id} className="delivery-options">
            <div className="delivery-option"
                 onClick={
                async () => {
                    await api.put(`/cart-items/${cartItem.productId}`, {
                        deliveryOptionId: option.id
                    });
                    await getCartItems();
                }
            }
            >
                <input type="radio"
                    checked={String(cartItem.deliveryOptionId) === String(option.id)}
                    onChange={() => { }}
                    className="delivery-option-input"
                    name={`delivery-option-${cartItem.productId}`} />
                <div>
                    <div className="delivery-option-date">
                        {dayjs(option.estimatedDeliveryTimeMs)
                            .format('dddd, MMMM D')}
                    </div>
                    <div className="delivery-option-price">
                        {priceString}
                    </div>
                </div>
            </div>
        </div>
    );
}