import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class DatabaseGUI {
    private JFrame frame;
    private JTextArea textArea;
    private Database database;

    public DatabaseGUI(String dbFilePath) {
        database = new Database(dbFilePath);
        frame = new JFrame("Database Of 'Musicworld' Shop Goods");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Добавление кнопок для операций
        JButton addButton = new JButton("Add Good");
        JButton deleteButton = new JButton("Delete Good");
        JButton editButton = new JButton("Edit Good Info");
        JButton searchButton = new JButton("Search Good");
        JButton viewButton = new JButton("View All Goods");

        panel.add(addButton);
        panel.add(deleteButton);
        panel.add(editButton);
        panel.add(searchButton);
        panel.add(viewButton);

        frame.add(panel, BorderLayout.SOUTH);

        // Слушатели событий для кнопок
        addButton.addActionListener(e -> showAddGoodDialog());
        deleteButton.addActionListener(e -> showDeleteGoodDialog());
        editButton.addActionListener(e -> showEditGoodDialog());
        searchButton.addActionListener(e -> showSearchGoodDialog());
        viewButton.addActionListener(e -> showAllGoods());

        frame.setVisible(true);
    }

    // Метод для отображения всех товаров
    private void showAllGoods() {
        List<Good> goods = database.searchGoodByOneField("id", "");  // Пустое значение для отображения всех
        textArea.setText("");
        for (Good w : goods) {
            textArea.append(w.toString() + "\n");
        }
    }

    // Диалог для добавления нового товара
    private void showAddGoodDialog() {
        JTextField idF = new JTextField(8);
        JTextField categoryF = new JTextField(8);
        JTextField titleF = new JTextField(8);
        JTextField musicianF = new JTextField(8);
        JTextField genreF = new JTextField(8);
        JTextField countryOfManufactureF = new JTextField(8);
        JTextField priceF = new JTextField(8);
        JTextField availabilityF = new JTextField();

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID:"));
        panel.add(idF);
        panel.add(new JLabel("Category:"));
        panel.add(categoryF);
        panel.add(new JLabel("Title:"));
        panel.add(titleF);
        panel.add(new JLabel("Musician:"));
        panel.add(musicianF);
        panel.add(new JLabel("Genre:"));
        panel.add(genreF);
        panel.add(new JLabel("Country Of Manufacture:"));
        panel.add(countryOfManufactureF);
        panel.add(new JLabel("Price:"));
        panel.add(priceF);
        panel.add(new JLabel("Availability:"));
        panel.add(availabilityF);

        int option = JOptionPane.showConfirmDialog(frame, panel, "Add New Good", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idF.getText());
                String category = categoryF.getText();
                String title = titleF.getText();
                String musician = musicianF.getText();
                String genre = genreF.getText();
                String countryOfManufacture = countryOfManufactureF.getText();
                double price = Double.parseDouble(priceF.getText());
                boolean availability = Boolean.parseBoolean(availabilityF.getText());

                Good newGood = new Good(id, category, title, musician, genre, price, countryOfManufacture, availability);
                if (database.addGood(newGood)) {
                    JOptionPane.showMessageDialog(frame, "Good added!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Good with ID " + id + " already exists.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Invalid input! Please enter valid data.");
            }
        }
    }

    // Диалог для удаления товара
    private void showDeleteGoodDialog() {
        String[] options = {"ID", "Category", "Title", "Musician", "Genre", "Country of manufacture", "Price", "Availability"};
        String field = (String) JOptionPane.showInputDialog(frame, "Select field to delete by:", "Delete Good",
                JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (field != null) {
            String value = JOptionPane.showInputDialog("Enter value to delete:");
            if (value != null) {
                boolean success = database.deleteGoodByOneField(field, value);
                if (success) {
                    JOptionPane.showMessageDialog(frame, "Good deleted!");
                } else {
                    JOptionPane.showMessageDialog(frame, "No goods found to delete with the specified value.");
                }
                showAllGoods();
            }
        }
    }

    // Диалог для редактирования товара
    private void showEditGoodDialog() {
        JTextField idF = new JTextField(8);
        JTextField categoryF = new JTextField(8);
        JTextField titleF = new JTextField(8);
        JTextField musicianF = new JTextField(8);
        JTextField genreF = new JTextField(8);
        JTextField countryOfManufactureF = new JTextField(8);
        JTextField priceF = new JTextField(8);
        JTextField availabilityF = new JTextField(8);

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID:"));
        panel.add(idF);
        panel.add(new JLabel("Category:"));
        panel.add(categoryF);
        panel.add(new JLabel("Title:"));
        panel.add(titleF);
        panel.add(new JLabel("Musician:"));
        panel.add(musicianF);
        panel.add(new JLabel("Genre:"));
        panel.add(genreF);
        panel.add(new JLabel("Country Of Manufacture:"));
        panel.add(countryOfManufactureF);
        panel.add(new JLabel("Price:"));
        panel.add(priceF);
        panel.add(new JLabel("Availability:"));
        panel.add(availabilityF);

        int option = JOptionPane.showConfirmDialog(frame, panel, "Edit Good", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idF.getText());
                String category = categoryF.getText();
                String title = titleF.getText();
                String musician = musicianF.getText();
                String genre = genreF.getText();
                String countryOfManufacture = countryOfManufactureF.getText();
                double price = Double.parseDouble(priceF.getText());
                boolean availability = Boolean.parseBoolean(availabilityF.getText());

                if (database.editGoodInfo(id, category, title, musician, genre, countryOfManufacture, price, availability)) {
                    JOptionPane.showMessageDialog(frame, "Good updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Good not found.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Invalid input! Please enter valid data.");
            }
        }
    }

    // Диалог для поиска товара
    private void showSearchGoodDialog() {
        String[] options = {"ID", "Category", "Title", "Musician", "Genre", "Country of manufacture", "Price", "Availability"};
        String field = (String) JOptionPane.showInputDialog(frame, "Select field to search by:", "Search Good", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (field != null) {
            String value = JOptionPane.showInputDialog("Enter value to search:");
            if (value != null) {
                List<Good>

                        result = database.searchGoodByOneField(field, value);
                textArea.setText("");
                for (Good w : result) {
                    textArea.append(w.toString() + "\n");
                }
            }
        }
    }
}



//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.util.List;
//
//public class DatabaseGUI {
//    private JFrame frame;
//    private JTextArea textArea;
//    private Database database;
//
//    public DatabaseGUI(String dbFilePath) {
//        database = new Database(dbFilePath);
//        frame = new JFrame("Database Of 'Musicworld' Shop Goods");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(600, 600);
//        frame.setLayout(new BorderLayout());
//
//        textArea = new JTextArea();
//        textArea.setEditable(false);
//        JScrollPane scrollPane = new JScrollPane(textArea);
//        frame.add(scrollPane, BorderLayout.CENTER);
//
//        JPanel panel = new JPanel();
//        panel.setLayout(new FlowLayout());
//
//        // Добавление кнопок для операций
//        JButton addButton = new JButton("Add Good");
//        JButton deleteButton = new JButton("Delete Good");
//        JButton editButton = new JButton("Edit Good Info");
//        JButton searchButton = new JButton("Search Good");
//        JButton viewButton = new JButton("View All Goods");
//
//        panel.add(addButton);
//        panel.add(deleteButton);
//        panel.add(editButton);
//        panel.add(searchButton);
//        panel.add(viewButton);
//
//        frame.add(panel, BorderLayout.SOUTH);
//
//        // Слушатели событий для кнопок
//        addButton.addActionListener(e -> showAddGoodDialog());
//        deleteButton.addActionListener(e -> showDeleteGoodDialog());
//        editButton.addActionListener(e -> showEditWorkerDialog());
//        searchButton.addActionListener(e -> showSearchGoodDialog());
//        viewButton.addActionListener(e -> showAllGoods());
//
//        frame.setVisible(true);
//    }
//
//    // Метод для отображения всех работников
//    private void showAllGoods() {
//        List<Good> goods = database.searchGoodByOneField("id", "");  // Пустое значение для отображения всех
//        textArea.setText("");
//        for (Good w : goods) {
//            textArea.append(w.toString() + "\n");
//        }
//    }
//
//    // Диалог для добавления нового работника
//    private void showAddGoodDialog() {
//        JTextField idF = new JTextField(8);
//        JTextField categoryF = new JTextField(8);
//        JTextField titleF = new JTextField(8);
//        JTextField musicianF = new JTextField(8);
//        JTextField genreF = new JTextField(8);
//        JTextField countryOfManufactureF = new JTextField(8);
//        JTextField priceF = new JTextField(8);
//        JTextField availabilityF = new JTextField();
//
//        JPanel panel = new JPanel();
//        panel.add(new JLabel("ID:"));
//        panel.add(idF);
//        panel.add(new JLabel("Category:"));
//        panel.add(categoryF);
//        panel.add(new JLabel("Title:"));
//        panel.add(titleF);
//        panel.add(new JLabel("Musician:"));
//        panel.add(musicianF);
//        panel.add(new JLabel("Genre:"));
//        panel.add(genreF);
//        panel.add(new JLabel("Country Of Manufacture:"));
//        panel.add(countryOfManufactureF);
//        panel.add(new JLabel("Price:"));
//        panel.add(priceF);
//        panel.add(new JLabel("Availability:"));
//        panel.add(availabilityF);
//
//        int option = JOptionPane.showConfirmDialog(frame, panel, "Add New Good", JOptionPane.OK_CANCEL_OPTION);
//        if (option == JOptionPane.OK_OPTION) {
//            try {
//                int id = Integer.parseInt(idF.getText());
//                String category = categoryF.getText();
//                String title = titleF.getText();
//                String musician = musicianF.getText();
//                String genre = genreF.getText();
//                String countryOfManufacture = countryOfManufactureF.getText();
//                double price = Double.parseDouble(priceF.getText());
//                boolean availability = Boolean.parseBoolean(availabilityF.getText());
//
//                Good newWorker = new Good(id,category, title, musician, genre, price, countryOfManufacture, availability);
//                if (database.addGood(newWorker)) {
//                    JOptionPane.showMessageDialog(frame, "Good added!");
//                } else {
//                    JOptionPane.showMessageDialog(frame, "Good with " + id + " ID already exists.");
//                }
//            } catch (NumberFormatException e) {
//                JOptionPane.showMessageDialog(frame, "Invalid input!");
//            }
//        }
//    }
//
//    // Диалог для удаления работника
//    private void showDeleteGoodDialog() {
//        String[] options = {"ID", "Category", "Title", "Musician", "Genre", "Country of manufacture", "Price", "Availability"};
//        String field = (String) JOptionPane.showInputDialog(frame, "Select field to delete by:", "Delete Good",
//                JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
//
//        if (field != null) {
//            String value = JOptionPane.showInputDialog("Enter value to delete:");
//            if (value != null) {
//                database.deleteGoodByOneField(field, value);
//                JOptionPane.showMessageDialog(frame, "Good(s) deleted successfully!");
//                showAllGoods();
//            }
//        }
//    }
//
//    // Диалог для редактирования работника
//    private void showEditWorkerDialog() {
//        JTextField idF = new JTextField(8);
//        JTextField categoryF = new JTextField(8);
//        JTextField titleF = new JTextField(8);
//        JTextField musicianF = new JTextField(8);
//        JTextField genreF = new JTextField(8);
//        JTextField countryOfManufactureF = new JTextField(8);
//        JTextField priceF = new JTextField(8);
//        JTextField availabilityF = new JTextField(8);
//
//        JPanel panel = new JPanel();
//        panel.add(new JLabel("ID:"));
//        panel.add(idF);
//        panel.add(new JLabel("Category:"));
//        panel.add(categoryF);
//        panel.add(new JLabel("Title:"));
//        panel.add(titleF);
//        panel.add(new JLabel("Musician:"));
//        panel.add(musicianF);
//        panel.add(new JLabel("Genre:"));
//        panel.add(genreF);
//        panel.add(new JLabel("Country Of Manufacture:"));
//        panel.add(countryOfManufactureF);
//        panel.add(new JLabel("Price:"));
//        panel.add(priceF);
//        panel.add(new JLabel("Availability:"));
//        panel.add(availabilityF);
//
//        int option = JOptionPane.showConfirmDialog(frame, panel, "Edit Good", JOptionPane.OK_CANCEL_OPTION);
//        if (option == JOptionPane.OK_OPTION) {
//            try {
//                int id = Integer.parseInt(idF.getText());
//                String category = categoryF.getText();
//                String title = titleF.getText();
//                String musician = musicianF.getText();
//                String genre = genreF.getText();
//                String countryOfManufacture = countryOfManufactureF.getText();
//                double price = Double.parseDouble(priceF.getText());
//                boolean availability = Boolean.parseBoolean(availabilityF.getText());
//
//
//
//                if (database.editGoodInfo(id, category, title, musician, genre, countryOfManufacture, price, availability)) {
//                    JOptionPane.showMessageDialog(frame, "Good updated successfully!");
//                } else {
//                    JOptionPane.showMessageDialog(frame, "Good not found.");
//                }
//            } catch (NumberFormatException e) {
//                JOptionPane.showMessageDialog(frame, "Invalid input!");
//            }
//        }
//    }
//
//    // Диалог для поиска работника
//    private void showSearchGoodDialog() {
//        String[] options = {"ID", "Category", "Title", "Musician", "Genre", "Country of manufacture", "Price", "Availability"};
//        String field = (String) JOptionPane.showInputDialog(frame, "Select field to search by:", "Search Worker", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
//        if (field != null) {
//            String value = JOptionPane.showInputDialog("Enter value to search:");
//            if (value != null) {
//                List<Good> result = database.searchGoodByOneField(field, value);
//                textArea.setText("");
//                for (Good w : result) {
//                    textArea.append(w.toString() + "\n");
//                }
//            }
//        }
//    }
//}