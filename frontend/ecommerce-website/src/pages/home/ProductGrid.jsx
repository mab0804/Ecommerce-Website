import {formatMoney} from '../../utils/money';
import axios from 'axios';
import {useState} from 'react';
import {Product} from './Product';
export function ProductGrid({products , getCartItems ,wishlist , getWishlist})
{
    return(
       <div className = "products-grid" >
        {
            products.map((product) => {
                return (
                    <Product key={product.id} 
                    product={product} 
                    getCartItems={getCartItems}
                    wishlist={wishlist}
                    getWishlist={getWishlist}
                     />
                );
            })
        }
       </div>
    );
}