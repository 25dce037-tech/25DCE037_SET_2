package kitchen.model;

public class ItemUnavailableException extends Exception {
    private static final long serialVersionUID = 1L;

    public ItemUnavailableException(String item) {
        super(item + " is not on the menu");
    }
}
