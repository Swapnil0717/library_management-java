package Models;

public class Books {
    private int id;
    private String name;
    private String author;
    private String pub_co;
    private int price;

    // Constructor
    public Books(int id, String name, String author, String pub_co, int price) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.pub_co = pub_co;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getPub_co() {
        return pub_co;
    }

    public int getPrice() {
        return price;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPub_co(String pub_co) {
        this.pub_co = pub_co;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Books { " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", pub_co='" + pub_co + '\'' +
                ", price=" + price +
                " }";
    }
}
