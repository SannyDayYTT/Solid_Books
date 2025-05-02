package cs.shoots.library.models.interfaces;

import cs.shoots.library.enums.MetadataType;
import cs.shoots.library.models.books.Metadata;
import cs.shoots.library.utils.interfaces.IOperations;

import java.util.List;

public interface IBook extends IOperations {

    int getId();

    String getTitle();

    void setTitle(String title);

    double getPrice();

    void setPrice(double price);

    List<Metadata> getMetadataList(MetadataType type);

    void addMetadata(Metadata metadata);

    void removeMetadata(Metadata metadata);

    boolean hasMetadata(Metadata metadata);

    Metadata getSection();

    void setSection(Metadata section);

    String getEdition();
}
