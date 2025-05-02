package cs.shoots.library.models.orders;

import cs.shoots.library.AppContext;
import cs.shoots.library.enums.CartItemType;
import cs.shoots.library.models.cart.CartItem;
import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.models.users.User;
import cs.shoots.library.utils.interfaces.AppFrame;
import cs.shoots.library.utils.interfaces.IOperations;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class Order implements IOperations {

    private final List<RentedBook> books = new ArrayList<>();
    private final List<PurchasedBook> purchasedBooks = new ArrayList<>();
    private final Date createdAt;
    private int id;
    private double total;

    public Order() {
        this.createdAt = new Date();
    }

    public static Order fromCheckout(List<CartItem> items) {
        Order order = new Order();
        double total = 0;
        for (CartItem item : items) {
            if (item.type() == CartItemType.RENT) {
                order.books.add(new RentedBook(order, item.book(), new Date(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(7))));
            } else if (item.type() == CartItemType.BUY) {
                double price = item.book().getPrice();
                total += price;
                order.purchasedBooks.add(new PurchasedBook(order, item.book(), price));
            }
        }
        order.total = total;
        return order;
    }

    public int getId() {
        return id;
    }

    @Override
    public void create(Connection connection) {
        final AppContext appContext = AppContext.getContext();

        final User user = appContext.getUser();
        try (PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO `orders` (`total`, `user_id`) VALUES (?, ?);", Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, String.valueOf(total));
            preparedStatement.setString(2, String.valueOf(user.getId()));
            preparedStatement.execute();
            final ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                id = resultSet.getInt(1);
            } else {
                throw new RuntimeException("Failed to create order");
            }

            System.out.println("Order created with ID: " + id);

            List<PurchasedBook> unhandledBooks = new ArrayList<>();

            for (PurchasedBook book : purchasedBooks) {
                try {
                    book.create(connection);
                } catch (SQLException exception) {
                    unhandledBooks.add(book);
                }
            }

            for (RentedBook book : books) {
                try {
                    book.create(connection);
                } catch (SQLException exception) {
                    unhandledBooks.add(book);
                }
            }

            if (!unhandledBooks.isEmpty()) {
                if (unhandledBooks.size() == books.size() + purchasedBooks.size()) {
                    delete(connection);
                }
                System.out.println("Failed to create the following books:");
                AppFrame.showWarning("Failed to buy or rent these books: " + unhandledBooks.stream().map(PurchasedBook::getBook).map(IBook::getTitle).collect(Collectors.joining(",\n")));
            } else {
                System.out.println("All books created successfully.");
            }

        } catch (SQLException exception) {
            throw new RuntimeException("Failed to create order", exception);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Connection connection) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM `orders` WHERE `id` = ?; ")) {
            preparedStatement.setInt(1, id);
            preparedStatement.execute();
        }
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
