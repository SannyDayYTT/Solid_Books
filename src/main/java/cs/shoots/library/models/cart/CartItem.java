package cs.shoots.library.models.cart;

import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.models.interfaces.IBook;

public record CartItem(IBook book, CartItemType type) {
}
