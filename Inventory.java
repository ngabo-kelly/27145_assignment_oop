package id_27145.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
import java.util.Scanner;
public class Inventory extends Sale {
    private final List<Stockitem> products = new ArrayList<>();
    private final List<Purchase> purchases = new ArrayList<>();
    private final List<Sale> sales = new ArrayList<>();

    public Inventory() {

        super(1, LocalDate.now(), LocalDate.now(),
                "DEFAULT_WH", "NOWHERE", "0000000000",
                "DEFAULT_CAT", "DEF",
                "DEFAULT_SUP", "a@b.com", "0000000000",
                "DEFAULT_PROD", 1.0, 0,
                0, 0,
                LocalDate.now(), 1, "DEFAULT_SUP",
                LocalDate.now(), 1, "DEFAULT_CUST");
    }


    public void addProduct(Stockitem item) {
        Objects.requireNonNull(item);
        products.add(item);
    }


    public void recordPurchase(Purchase p) {
        Objects.requireNonNull(p);

        Optional<Stockitem> maybe = products.stream()
                .filter(si -> si.getProductName().equalsIgnoreCase(p.getProductName()))
                .findFirst();
        if (maybe.isPresent()) {
            Stockitem si = maybe.get();
            si.setQuantityAvailable(si.getQuantityAvailable() + p.getPurchasedQuantity());
        } else {

            Stockitem newItem = new Stockitem(p.getId(), p.getCreatedDate(), p.getUpdatedDate(),
                    p.getWarehouseName(), p.getLocation(), p.getContactNumber(),
                    p.getCategoryName(), p.getCategoryCode(),
                    p.getSupplierName(), p.getSupplierEmail(), p.getSupplierPhone(),
                    p.getProductName(), p.getUnitPrice(), p.getStockLimit(),
                    p.getPurchasedQuantity(), p.getReorderLevel());
            products.add(newItem);
        }
        purchases.add(p);
    }
    public String recordSale(Sale s) {
        Objects.requireNonNull(s);
        Optional<Stockitem> maybe = products.stream()
                .filter(si -> si.getProductName().equalsIgnoreCase(s.getProductName()))
                .findFirst();
        if (maybe.isEmpty()) {
            return "Product not available in inventory";
        }
        Stockitem si = maybe.get();
        if (si.getQuantityAvailable() < s.getSoldQuantity()) {
            return "Insufficient stock: available=" + si.getQuantityAvailable();
        }
        si.setQuantityAvailable(si.getQuantityAvailable() - s.getSoldQuantity());
        sales.add(s);
        return "Sale recorded";
    }

    public List<Stockitem> getProducts() { return Collections.unmodifiableList(products); }
    public List<Purchase> getPurchases() { return Collections.unmodifiableList(purchases); }
    public List<Sale> getSales() { return Collections.unmodifiableList(sales); }
}
