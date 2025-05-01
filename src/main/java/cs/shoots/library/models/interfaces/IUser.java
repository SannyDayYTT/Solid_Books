package cs.shoots.library.models.interfaces;

import cs.shoots.library.enums.UserType;
import cs.shoots.library.utils.interfaces.IOperations;

import java.util.Date;

public interface IUser extends IOperations {

    int getId();

    String getName();

    void setName(String name);

    String getEmail();

    Date getCreatedAt();

    String setPassword(String password);

    boolean comparePassword(String password);

    UserType getType();
}
