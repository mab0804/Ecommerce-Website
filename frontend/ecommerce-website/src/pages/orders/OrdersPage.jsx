import { Header } from '../../components/Header';
import './OrdersPage.css';
import { useState, useEffect, Fragment } from 'react';
import dayjs from 'dayjs';
import { formatMoney } from '../../utils/money';
import api from "../../api/api";
export function OrdersPage({ cart, setCart, getCartItems }) {

    const [orders, setOrders] = useState([]);
    useEffect(() => {
        const getOrders = async () => {
            const response = await api
                .get('/orders?expand=product');
            setOrders(response.data);
        }
        getOrders();
    }, [])
    return (
        <>
            <title>Orders</title>

            <Header cart={cart} setCart={setCart} />

            <div className="orders-page">
                <div className="page-title">Your Orders</div>

                <div className="orders-grid">
                    {orders.map((order) => {
                        return (
                            <div key={order.id} className="order-container">

                                <div className="order-header">
                                    <div className="order-header-left-section">
                                        <div className="order-date">
                                            <div className="order-header-label">Order Placed:</div>
                                            <div>
                                                {dayjs(order.orderTimeMs).format('MMMM D')}
                                            </div>
                                        </div>
                                        <div className="order-total">
                                            <div className="order-header-label">Total:</div>
                                            <div>
                                                {formatMoney(order.totalCostCents)}
                                            </div>
                                        </div>
                                    </div>

                                    <div className="order-header-right-section">
                                        <div className="order-header-label">Order ID:</div>
                                        <div>{order.id}</div>
                                    </div>
                                </div>

                                <div className="order-details-grid">
                                    {order.products.map((orderProduct) => {
                                        return (
                                            <Fragment key={`${order.id}-${orderProduct.product.id}-${orderProduct.quantity}`}>
                                                <div className="product-image-container">
                                                    <img src={orderProduct.product.image} />
                                                </div>

                                                <div className="product-details">
                                                    <div className="product-name">
                                                        {orderProduct.product.name}
                                                    </div>
                                                    <div className="product-delivery-date">
                                                        {dayjs(orderProduct.estimatedDeliveryTimeMs).format('MMMM D')}
                                                    </div>
                                                    <div className="product-quantity">
                                                        Quantity: {orderProduct.quantity}
                                                    </div>
                                                    <button className="buy-again-button button-primary"

                                                        onClick={async () => {
                                                            console.log({
                                                                productId: orderProduct.product.id,
                                                                quantity: orderProduct.quantity,
                                                                deliveryOptionId: "1"
                                                            });
                                                            await api.post("/cart-items", {
                                                                productId: orderProduct.product.id,
                                                                quantity: orderProduct.quantity,
                                                                deliveryOptionId: 1
                                                            });

                                                            await getCartItems();
                                                        }}

                                                    >
                                                        <img className="buy-again-icon" src="images/icons/buy-again.png" />
                                                        <span className="buy-again-message">Add to Cart</span>
                                                    </button>
                                                </div>

                                                <div className="product-actions">
                                                    <a href="/tracking">
                                                        <button className="track-package-button button-secondary">
                                                            Track package
                                                        </button>
                                                    </a>
                                                </div>
                                            </Fragment>
                                        );
                                    })}
                                </div>
                            </div>
                        );
                    })}


                </div>
            </div>
        </>
    );
}