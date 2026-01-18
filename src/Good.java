import java.util.Objects;

public class Good {

    private final int id;
    private final String category;
    private final String title;
    private final String musician;
    private final String genre;
    private final String countryOfManufacture;
    private final double price;
    private final boolean availability;

    public Good(int id, String category, String title, String musician, String genre, double price, String countryOfManufacture, boolean availability) {
        this.id = id;
        this.category = category;
        this.title = title;
        this.musician = musician;
        this.genre = genre;
        this.countryOfManufacture = countryOfManufacture;
        this.price = price;
        this.availability = availability;
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getMusician() {
        return musician;
    }

    public String getGenre() {
        return genre;
    }

    public String getCountryOfManufacture() {
        return countryOfManufacture;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailability() {
        return availability;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return this.id + "," + this.title + "," + this.category + "," + this.musician + "," + this.genre + "," + this.price + "," + this.countryOfManufacture + "," + this.availability;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Good that = (Good) obj;
        return id == that.id;
    }


}



//public class Good {
//
//    private int id;
//    private String category;
//    private String title;
//    private String musician;
//    private String genre;
//    private String countryOfManufacture;
//    private double price;
//    private boolean availability;
//
//    public Good(int id, String category, String title, String musician, String genre, String countryOfManufacture, double price, boolean availability) {
//        this.id = id;
//        this.category = category;
//        this.title = title;
//        this.musician = musician;
//        this.genre = genre;
//        this.countryOfManufacture = countryOfManufacture;
//        this.price = price;
//        this.availability = availability;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getMusician() {
//        return musician;
//    }
//
//    public String getGenre() {
//        return genre;
//    }
//
//    public void setGenre(String genre) {
//        this.genre = genre;
//    }
//
//    public void setMusician(String musician) {
//        this.musician = musician;
//    }
//    public String getCountryOfManufacture() {
//        return countryOfManufacture;
//    }
//
//    public void setCountryOfManufacture(String countryOfManufacture) {
//        this.countryOfManufacture = countryOfManufacture;
//    }
//
//    public double getPrice() {
//        return price;
//    }
//
//    public void setPrice(double price) {
//        this.price = price;
//    }
//
//    public boolean isAvailability() {
//        return availability;
//    }
//
//    public void setAvailability(boolean availability) {
//        this.availability = availability;
//    }
//
//    @Override
//    public String toString() {
//        return this.id + " " + this.title + " " + this.category + " " + this.musician + " " + this.genre + " " + this.price + " " + this.countryOfManufacture + " " + this.availability;
//    }
//
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//        Good that = (Good) obj;
//        return id == that.id;
//    }
//
//}
