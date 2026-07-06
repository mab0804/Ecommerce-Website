import { Routes, Route } from 'react-router-dom';
import { HomePage } from './pages/home/HomePage';
import { CheckoutPage } from './pages/checkout/CheckoutPage';
import { OrdersPage } from './pages/orders/OrdersPage';
import { useState, useEffect } from 'react';
import { LoginPage } from './pages/auth/LoginPage';
import { RegisterPage } from './pages/auth/RegisterPage';
import { ProtectedRoute } from './components/ProtectedRoute';
import api from "./api/api";
import { WishlistPage } from './pages/wishlist/WishlistPage';
import { ProductDetailsPage } from "./pages/product/ProductDetailsPage";
import { DashboardPage } from "./pages/dashboard/DashboardPage";
import { ProfilePage } from "./pages/profile/ProfilePage";
import './App.css'

function App() {
  const [cart, setCart] = useState([]);
  const [wishlist, setWishlist] = useState([]);
  const [products, setProducts] = useState([]);

  const getCartItems = async () => {

    const token = localStorage.getItem("token");

    if (!token) {
      setCart([]);
      return;
    }

    try {
      const response =
        await api.get(
          "/cart-items?expand=product"
        );

      setCart(response.data);
    }
    catch (error) {
      if (error.response?.status === 403) {
        setCart([]);
      }
    }
  };

  const searchProducts = async (keyword) => {

    if (keyword.trim() === "") {
      getProducts();
      return;
    }

    const response = await api.get(
      `/products/search?keyword=${keyword}`
    );

    setProducts(response.data);
  };

  const getProducts = async () => {
    const response = await api.get('/products');
    setProducts(response.data);
  }


  const getWishlist = async () => {

    const token = localStorage.getItem("token");

    if (!token) {
      setWishlist([]);
      return;
    }

    const response = await api.get(
      "/wishlist?expand=product"
    );

    setWishlist(response.data);
  };

  const token = localStorage.getItem("token");

  useEffect(() => {
    getProducts();
  }, []);

  useEffect(() => {

    if (token) {
      getCartItems();
      getWishlist();
    } else {
      setCart([]);
      setWishlist([]);
    }

  }, [token]);

  return (
    <Routes>
      <Route index
        element={
          <HomePage
            cart={cart}
            setCart={setCart}
            getCartItems={getCartItems}
            wishlist={wishlist}
            getWishlist={getWishlist}
            products={products}
            setProducts={setProducts}
            searchProducts={searchProducts}
          />} />
      <Route
        path="checkout"
        element={
          <ProtectedRoute>
            <CheckoutPage
              cart={cart}
              getCartItems={getCartItems}
            />
          </ProtectedRoute>
        }
      />
      <Route
        path="orders"
        element={
          <ProtectedRoute>
            <OrdersPage cart={cart} setCart={setCart} getCartItems={getCartItems} />
          </ProtectedRoute>
        } />

      <Route
        path="wishlist"
        element={
          <ProtectedRoute>
            <WishlistPage
              cart={cart}
              setCart={setCart}
              getCartItems={getCartItems}
              wishlist={wishlist}
              getWishlist={getWishlist}
            />
          </ProtectedRoute>
        }
      />
      <Route
        path="/product/:id"
        element={
          <ProductDetailsPage
            cart={cart}
            setCart={setCart}
            getCartItems={getCartItems}
            wishlist={wishlist}
            getWishlist={getWishlist}
          />
        }
      />
      <Route
        path="/dashboard"
        element={
          <ProtectedRoute>
            <DashboardPage
              cart={cart}
              setCart={setCart}
              searchProducts={searchProducts}
            />
          </ProtectedRoute>
        }
      />
      <Route
        path="/profile"
        element={
          <ProtectedRoute>
            <ProfilePage
              cart={cart}
              setCart={setCart}
              searchProducts={searchProducts}
            />
          </ProtectedRoute>
        }
      />
      <Route
        path="login"
        element={
          <LoginPage
            getCartItems={getCartItems}
            getWishlist={getWishlist}
          />
        }
      />
      <Route path="register" element={<RegisterPage />} />
    </Routes>
  )
}

export default App