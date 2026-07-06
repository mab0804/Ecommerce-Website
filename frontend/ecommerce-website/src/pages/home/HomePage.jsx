import { Header } from '../../components/Header';
import { useState, useEffect } from 'react';
import './HomePage.css';
import { formatMoney } from '../../utils/money';
import { ProductGrid } from './ProductGrid';
import api from "../../api/api";

export function HomePage({ cart, setCart, getCartItems, wishlist, getWishlist ,products, setProducts ,searchProducts}) {
  return (
    <>
      <title>Ecommerce Project</title>

      <Header cart={cart} setCart={setCart} searchProducts={searchProducts} />

      <div className="home-page">
        <ProductGrid products={products}
          getCartItems={getCartItems}
          wishlist={wishlist}
          getWishlist={getWishlist} />
      </div>
    </>
  );
}