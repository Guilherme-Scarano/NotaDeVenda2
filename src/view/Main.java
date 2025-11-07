package view;

import model.Sale;

public class Main {
    public static void main(String[] args) {
        Sale sale = new Sale();
        sale.createSale();
        sale.showSale();
    }
}
