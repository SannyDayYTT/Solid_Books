package cs.shoots.library.controllers;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.models.cart.CartItem;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.models.orders.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CartController extends AppController {

    private final List<CartItem> itemList = new ArrayList<>();
    private final List<Runnable> onUpdateCallbacks = new ArrayList<>();

    public CartController(AppContext context) {
        super(context);
    }

    public void addUpdateCallback(Runnable callback) {
        onUpdateCallbacks.add(callback);
    }

    public void update() {
        for (Runnable callback : onUpdateCallbacks) {
            callback.run();
        }
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(itemList);
    }

    public void addItem(IBook book, CartItemType type) throws IllegalArgumentException {
        if (hasItem(book)) {
            throw new IllegalArgumentException("Item already exists in the cart");
        }
        itemList.add(new CartItem(book, type));
    }

    public void removeItem(CartItem item) {
        itemList.remove(item);
    }

    public boolean hasItem(IBook book) {
        return itemList.stream().anyMatch(cartItem -> cartItem.book() == book);
    }

    public void clearCart() {
        itemList.clear();
    }

    public void clearUpdateCallbacks() {
        onUpdateCallbacks.clear();
    }

    public void processPayment() {
        final Order order = Order.fromCheckout(itemList);
        itemList.clear();
        order.create(getConnection());
    }
}
