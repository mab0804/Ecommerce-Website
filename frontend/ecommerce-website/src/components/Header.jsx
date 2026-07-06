import { Link } from 'react-router-dom';
import './header.css';
import { totalQuantity } from '../utils/totalQuantity';
import { useNavigate } from 'react-router-dom';
export function Header({ cart, setCart, searchProducts }) {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  return (
    <div className="header">
      <div className="left-section">
        <Link to="/" className="header-link">
          <img className="logo"
            src="/images/logo.png" />
          <img className="mobile-logo"
            src="images/mobile-logo-white.png" />
        </Link>
      </div>

      <div className="middle-section">
        <input
          className="search-bar"
          type="text"
          placeholder="Search"
          onChange={(e) =>
            searchProducts(e.target.value)
          }
        />

        <button className="search-button">
          <img className="search-icon" src="/images/icons/search-icon.png" />
        </button>
      </div>

      <div className="right-section">

        {
          token ? (
            <>
              <Link
                className="orders-link header-link"
                to="/dashboard"
              >
                <span className="orders-text">
                  Dashboard
                </span>
              </Link>

              <Link
                className="orders-link header-link"
                to="/orders"
              >
                <span className="orders-text">
                  Orders
                </span>
              </Link>

              <Link
                className="wishlist-link header-link"
                to="/wishlist"
              >
                <img
                  className="profile-icon"
                  src="/images/favorite.png"
                  alt="Wishlist"
                />
              </Link>

              <button
                className="logout-button"
                onClick={() => {
                  localStorage.removeItem("token");
                  setCart([]);
                  navigate("/login");
                }}
              >
                <img
                  src="/images/logout.png"
                  className="logout-icon"
                  alt="Logout"
                />
              </button>

              <Link
                className="header-link profile-link"
                to="/profile"
              >
                <img
                  className="profile-icon"
                  src="/images/account.png"
                  alt="Profile"
                />
              </Link>
            </>
          ) : (
            <>
              <Link
                className="login-link header-link"
                to="/login"
              >
                Login
              </Link>

              <Link
                className="register-link header-link"
                to="/register"
              >
                Register
              </Link>
            </>
          )
        }

        <Link
          className="cart-link header-link"
          to="/checkout"
        >
          <img
            className="cart-icon"
            src="/images/icons/cart-icon.png"
          />

          <div className="cart-quantity">
            {totalQuantity(cart)}
          </div>

          <div className="cart-text">
            Cart
          </div>
        </Link>

      </div>
    </div>
  );
}