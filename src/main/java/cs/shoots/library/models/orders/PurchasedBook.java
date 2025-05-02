package cs.shoots.library.models.orders;

import cs.shoots.library.models.interfaces.IBook;
import cs.shoots.library.utils.interfaces.IOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PurchasedBook implements IOperations {

    private final IBook book;
    private final double price;
    private final Order order;
    private int id;

    public PurchasedBook(Order order, IBook book, double price) {
        this.order = order;
        this.book = book;
        this.price = price;
    }

    public Order getOrder() {
        return order;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public IBook getBook() {
        return book;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void create(Connection connection) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO `purchases` (`order_id`, `price`, `book_id`) VALUES (?, ?, ?);")) {
            preparedStatement.setInt(1, getOrder().getId());
            preparedStatement.setDouble(2, getPrice());
            preparedStatement.setInt(3, getBook().getId());
            preparedStatement.execute();
        }
    }
}
