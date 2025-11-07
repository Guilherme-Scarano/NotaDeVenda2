package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sale {
    private List<SaleItem> items;

    public Sale() {
        items = new ArrayList<>();
    }

    public void createSale() {
        Product rice = new Product("Pileco Nobre", 30.0);
        Product beans = new Product("Malta", 45.0);

        items.add(new SaleItem(rice, 5));
        items.add(new SaleItem(beans, 2));
    }

    public double getTotalAmount() {
        double totalAmount = 0;
        for (SaleItem saleItem : items)
            totalAmount += saleItem.getTotalAmount();
        return totalAmount;
    }

    public void showSale() {
        System.out.println("Nota de Venda - " + LocalDate.now());
        System.out.printf("%-15s %-10s %-10s %-10s\n",
                "Produto", "Preço", "Quantidade", "Total");

        for (SaleItem item : items) {
            System.out.printf("%-15s %-10.2f %-10d %-10.2f\n",
                    item.getProduct().getDescription(),
                    item.getProduct().getPrice(),
                    item.getAmount(),
                    item.getTotalAmount());
        }

        System.out.printf("%37s %.2f\n", "Total", getTotalAmount());
    }
}

