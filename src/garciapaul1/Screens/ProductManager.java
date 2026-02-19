package garciapaul1.Screens;

import java.io.*;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ProductManager {
    private static ProductManager instance;

    private ArrayList<Product> productList;
    private static final String FILE_PATH = "products.dat";

    private ProductManager() {
        productList = new ArrayList<>();
        loadProducts();
    }

    public static ProductManager getInstance() {
        if (instance == null) {
            instance = new ProductManager();
        }
        return instance;
    }

    // Add product
    public void addProduct(Product product) {
        productList.add(product);
        saveProducts();
    }

    // Update product
    public boolean updateProduct(String productID, Product updatedProduct) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getProductID().equals(productID)) {
                productList.set(i, updatedProduct);
                saveProducts();
                return true;
            }
        }
        return false;
    }

    // Delete product
    public boolean deleteProduct(String productID) {
        boolean removed = productList.removeIf(p -> p.getProductID().equals(productID));
        if (removed) saveProducts();
        return removed;
    }

    // IMPORTANT: return a COPY so other classes can’t modify without saving
    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }

    public boolean productExists(String productID) {
        for (Product p : productList) {
            if (p.getProductID().equals(productID)) return true;
        }
        return false;
    }

    public Product getProductByID(String productID) {
        for (Product p : productList) {
            if (p.getProductID().equals(productID)) return p;
        }
        return null;
    }

    // ===== FILE PERSISTENCE =====

    private void saveProducts() {
        Path target = Path.of(FILE_PATH);
        Path temp = Path.of(FILE_PATH + ".tmp");

        // 1) Write to temp file first
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(temp)))) {

            oos.writeObject(productList);
            oos.flush();

        } catch (IOException e) {
            System.err.println("❌ Error saving products: " + e.getMessage());
            e.printStackTrace();
            return; // don't overwrite the good file
        }

        // 2) Replace the real file only if write succeeded
        try {
            Files.move(temp, target,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
            System.out.println("✅ Products saved successfully! Total: " + productList.size());
        } catch (IOException e) {
            System.err.println("❌ Error finalizing save (move failed): " + e.getMessage());
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadProducts() {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println("ℹ️ No saved products found. Starting with empty list.");
            productList = new ArrayList<>();
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(FILE_PATH)))) {

            Object obj = ois.readObject();
            if (obj instanceof ArrayList) {
                productList = (ArrayList<Product>) obj;
            } else {
                productList = new ArrayList<>();
            }

            System.out.println("✅ Products loaded successfully! Total: " + productList.size());

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ Error loading products: " + e.getMessage());
            e.printStackTrace();

            // Reset to empty list
            productList = new ArrayList<>();

            // Rename corrupted file so it won't crash next time
            File renamed = new File("products_corrupt_" + System.currentTimeMillis() + ".dat");
            boolean ok = file.renameTo(renamed);
            System.out.println(ok
                    ? "⚠️ Corrupt file renamed to: " + renamed.getName()
                    : "⚠️ Failed to rename corrupt file.");
        }
    }

    public void forceSave() {
        saveProducts();
    }

    public void clearAllProducts() {
        productList.clear();
        File file = new File(FILE_PATH);
        if (file.exists()) file.delete();
        System.out.println("🗑️ All products cleared and file deleted.");
    }
}
