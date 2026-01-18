import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Database {

    private final Set<Good> goodsSet;  // Используем HashSet для хранения товаров
    private final Map<String, Set<Good>> searchMap;  // Для быстрого поиска товаров по любым полям
    private final String dbFilePath;

    public Database(String dbFilePath) {
        this.dbFilePath = dbFilePath;
        this.goodsSet = new HashSet<>();
        this.searchMap = new HashMap<>();
        loadDatabase();
    }

    private void loadDatabase() {
        try {
            File file = new File(dbFilePath);
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");
                    int id = Integer.parseInt(data[0]);
                    String category = data[1];
                    String title = data[2];
                    String musician = data[3];
                    String genre = data[4];
                    double price = Double.parseDouble(data[5]);
                    String countryOfManufacture = data[6];
                    boolean availability = Boolean.parseBoolean(data[7]);
                    Good good = new Good(id, category, title, musician, genre, price, countryOfManufacture, availability);
                    goodsSet.add(good);
                    addToSearchMap(good);
                }
                reader.close();
            }
        } catch (IOException e) {
            System.out.println("IO-error");
        }
    }

    private void addToSearchMap(Good good) {
        // Добавляем товар в поисковую карту по всем полям
        addToFieldMap("id", String.valueOf(good.getId()), good);
        addToFieldMap("category", good.getCategory(), good);
        addToFieldMap("title", good.getTitle(), good);
        addToFieldMap("musician", good.getMusician(), good);
        addToFieldMap("genre", good.getGenre(), good);
        addToFieldMap("countryOfManufacture", good.getCountryOfManufacture(), good);
        addToFieldMap("price", String.valueOf(good.getPrice()), good);
        addToFieldMap("availability", String.valueOf(good.isAvailability()), good);
    }

    private void addToFieldMap(String field, String value, Good good) {
        searchMap.putIfAbsent(field + ":" + value, new HashSet<>());
        searchMap.get(field + ":" + value).add(good);
    }

    public boolean addGood(Good newGood) {
        if (goodsSet.add(newGood)) {
            addToSearchMap(newGood);  // Обновляем поисковую карту
            saveDatabase();
            return true;
        }
        return false;
    }

    public void saveDatabase() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dbFilePath))) {
            for (Good good : goodsSet) {
                writer.write(good.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("IO-error");;
        }
    }

    public boolean deleteGoodByOneField(String field, String value) {
        Iterator<Good> iterator = goodsSet.iterator();
        while (iterator.hasNext()) {
            Good good = iterator.next();
            if (matchField(field, good, value)) {
                iterator.remove();
                removeFromSearchMap(good);
            }
        }
        saveDatabase();
        return true;
    }

    private boolean matchField(String field, Good good, String value) {
        return switch (field.toLowerCase()) {
            case "id" -> String.valueOf(good.getId()).equals(value);
            case "title" -> good.getTitle().equals(value);
            case "category" -> good.getCategory().equals(value);
            case "musician" -> good.getMusician().equals(value);
            case "genre" -> good.getGenre().equals(value);
            case "countryOfManufacture" -> good.getCountryOfManufacture().equals(value);
            case "price" -> String.valueOf(good.getPrice()).equals(value);
            case "availability" -> String.valueOf(good.isAvailability()).equals(value);
            default -> false;
        };
    }

    private void removeFromSearchMap(Good good) {
        // Удаляем товар из поисковой карты по всем полям
        removeFromFieldMap("id", String.valueOf(good.getId()), good);
        removeFromFieldMap("category", good.getCategory(), good);
        removeFromFieldMap("title", good.getTitle(), good);
        removeFromFieldMap("musician", good.getMusician(), good);
        removeFromFieldMap("genre", good.getGenre(), good);
        removeFromFieldMap("countryOfManufacture", good.getCountryOfManufacture(), good);
        removeFromFieldMap("price", String.valueOf(good.getPrice()), good);
        removeFromFieldMap("availability", String.valueOf(good.isAvailability()), good);
    }

    private void removeFromFieldMap(String field, String value, Good good) {
        Set<Good> goods = searchMap.get(field + ":" + value);
        if (goods != null) {
            goods.remove(good);
            if (goods.isEmpty()) {
                searchMap.remove(field + ":" + value);
            }
        }
    }

    public List<Good> searchGoodByOneField(String field, String value) {
        Set<Good> resultSet = searchMap.get(field + ":" + value);
        return resultSet == null ? new ArrayList<>() : new ArrayList<>(resultSet);
    }
    public boolean editGoodInfo(int id, String category, String title, String musician, String genre, String country, double price, boolean availability) {
        for (Good good : goodsSet) {
            if (good.getId() == id) {
                goodsSet.remove(good);
                removeFromSearchMap(good);

                good = new Good(id, category, title, musician, genre, price, country, availability);
                goodsSet.add(good);
                addToSearchMap(good);
                saveDatabase();
                return true;
            }
        }
        return false;
    }

    public void printAllGoods() {
        for (Good good : goodsSet) {
            System.out.println(good);
        }
    }
}




//import java.io.*;
//import java.util.*;
//import java.nio.file.*;
//
//public class Database {
//    private final List<Good> albums; // Список работников
//    private final String dbFilePath; // Путь к файлу базы данных
//
//    public Database(String dbFilePath) {
//        this.dbFilePath = dbFilePath;
//        this.albums = new ArrayList<>();
//        loadDatabase();
//    }
//
//    private void loadDatabase() {
//        try {
//            File file = new File(dbFilePath);
//            if (file.exists()) {
//                BufferedReader reader = new BufferedReader(new FileReader(file));
//                String line;
//                while ((line = reader.readLine()) != null) {
//                    String[] data = line.split(",");
//                    int id = Integer.parseInt(data[0]);
//                    String category = data[1];
//                    String title = data[2];
//                    String musician = data[3];
//                    String genre = data[4];
//                    String countryOfManufacture = data[5];
//                    double price = Double.parseDouble(data[6]);
//                    boolean position = Boolean.parseBoolean(data[7]);
//                    albums.add(new Good(id, category, title, musician, genre, countryOfManufacture, price, position));
//                }
//                reader.close();
//            }
//        } catch (FileNotFoundException e){
//            System.out.println("Файл не найден");
//        } catch(IOException e) {
//            System.out.println("Ошибка ввода-вывода");
//        }
//    }
//
//    // Сохранение базы данных в файл
//    public void saveDatabase() {
//        try {
//            BufferedWriter writer = new BufferedWriter(new FileWriter(dbFilePath));
//            for (Good w : albums) {
//                writer.write(w.toString());
//                writer.newLine();
//            }
//            writer.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // Создание резервной копии базы данных
//    public void createBackup(String backupFilePath) {
//        try {
//            Files.copy(Paths.get(dbFilePath), Paths.get(backupFilePath), StandardCopyOption.REPLACE_EXISTING);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void restoreFromBackup(String backupFilePath) {
//        try {
//            Files.copy(Paths.get(backupFilePath), Paths.get(dbFilePath), StandardCopyOption.REPLACE_EXISTING);
//            loadDatabase();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public boolean addGood(Good newWorker) {
//        if (!albums.contains(newWorker)) {
//            albums.add(newWorker);
//            saveDatabase();
//            return true;
//        }
//        return false;
//    }
//
//    public void deleteGoodByOneField(String field, String value) {
//        Iterator<Good> iterator = albums.iterator();
//        while (iterator.hasNext()) {
//            Good w = iterator.next();
//            if (field.equalsIgnoreCase("id") && String.valueOf(w.getId()).equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("title") && w.getTitle().equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("category") && w.getCategory().equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("musician") && w.getMusician().equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("genre") && w.getGenre().equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("countryOfManufacture") && w.getCountryOfManufacture().equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("price") && String.valueOf(w.getPrice()).equals(value)) {
//                iterator.remove();
//            } else if (field.equalsIgnoreCase("availability") && w.isAvailability()) {
//                iterator.remove();
//            }
//        }
//        saveDatabase();
//    }
//    public List<Good> searchGoodByOneField(String field, String value) {
//        List<Good> result = new ArrayList<>();
//        for (Good w : albums) {
//            if (field.equalsIgnoreCase("id") && String.valueOf(w.getId()).equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("title") && w.getTitle().equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("category") && w.getCategory().equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("musician") && w.getMusician().equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("genre") && w.getGenre().equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("countryOfManufacture") && w.getCountryOfManufacture().equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("price") && String.valueOf(w.getPrice()).equals(value)) {
//                result.add(w);
//            } else if (field.equalsIgnoreCase("availability") && w.isAvailability()) {
//                result.add(w);
//            }
//        }
//        return result;
//    }
//
//    public boolean editGoodInfo(int id, String category, String title, String musician, String genre, String country, double price, boolean availability) {
//        for (Good w : albums) {
//            if (w.getId() == id) {
//                w.setCategory(category);
//                w.setTitle(title);
//                w.setMusician(musician);
//                w.setGenre(genre);
//                w.setCountryOfManufacture(country);
//                w.setPrice(price);
//                w.setAvailability(availability);
//                saveDatabase();
//                return true;
//            }
//        }
//        return false;
//    }
//    public void printAllGoods() {
//        for (Good w : albums) {
//            System.out.println(w);
//        }
//    }
//}


