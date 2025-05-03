package cs.shoots.library.models.interfaces;

import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.utils.interfaces.IOperations;
import org.jetbrains.annotations.NotNull;

import java.util.Date;
import java.util.List;

public interface IBook extends IOperations, Cloneable {

    int getId();

    String getTitle();

    void setTitle(String title);

    double getPrice();

    void setPrice(double price);

    int getQuantity();

    void setQuantity(int quantity);

    int getPages();

    void setPages(int pages);

    Metadata getPublisher();

    void setPublisher(Metadata publisher);

    List<Metadata> getMetadataList(MetadataType type);

    void addMetadata(Metadata metadata);

    void removeMetadata(Metadata metadata);

    boolean hasMetadata(Metadata metadata);

    Metadata getSection();

    void setSection(Metadata section);

    String getEdition();

    void setEdition(String edition);

    Date getPublishedAt();

    @NotNull IBook newClone() throws CloneNotSupportedException;
}
