package cs.shoots.library.models.orders;

import cs.shoots.library.models.interfaces.IBook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;

public class RentedBook extends PurchasedBook {

    private final Date dueDate;

    public RentedBook(Order order, IBook book, Date dueDate) {
        super(order, book, -1);
        this.dueDate = dueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    @Override
    public void create(Connection connection) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO `rents` (`order_id`, `book_id`, `due_date`) VALUES (?, ?, ?);")) {
            preparedStatement.setInt(1, getOrder().getId());
            preparedStatement.setInt(2, getBook().getId());
            preparedStatement.setDate(3, new java.sql.Date(dueDate.getTime()));
            preparedStatement.execute();
        }
    }
}
