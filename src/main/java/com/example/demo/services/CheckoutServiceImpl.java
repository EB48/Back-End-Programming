package com.example.demo.services;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.entities.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{
    private CartItemRepository cartItemRepository;
    private CartRepository cartRepository;

    public CheckoutServiceImpl(CartItemRepository cartItemRepository, CartRepository cartRepository) {
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = new Cart();
        cart.setOrderTrackingNumber(generateOrderTrackingNumber());
        cart.setStatus(StatusType.ordered);
        cart.setParty_size(purchase.getCart().getParty_size());
        cart.setPackage_price(purchase.getCart().getPackage_price());
        cart.setCustomer(purchase.getCustomer());

        Set<CartItem> cartItems = purchase.getCartItems();
        for (CartItem item : cartItems) {
            cart.add(item);
            item.setCart(cart);
        }

        cartRepository.save(cart);

        return new PurchaseResponse(cart.getOrderTrackingNumber());
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
