import entities.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Product b1 = new Product("Il mastino dei Baskerville","Books",15.00);
        Product b2 = new Product("Le croncache del fuoco e del ghiaccio","Books",19.00);
        Product b3 = new Product("Manuale di Ingegneria Elettronica","Books",120.00);
        Product b4 = new Product("Manuale di Ingegneria Informatica","Books",120.00);
        Product baby1 = new Product("Pannolini","Baby",9.00);
        Product baby2 = new Product("Omogeneizzato 50g","Baby",5.00);
        Product baby3 = new Product("Salviette umidificata","Baby",3.99);
        Product boys1 = new Product("Set LEGO - F1 - MCL39","Boys",239.99);
        Product boys2 = new Product("Set LEGO - F1 - SF25","Boys",239.99);
        Product boys3 = new Product("Set LEGO - F1 - RB19","Boys",209.99);
        Product generic1 = new Product("Acqua CLAUDIA x6","Bevande",2.50);
        Product generic2 = new Product("Carta Igienica","Igiene Casa",4.00);
        ArrayList<Product> storeList = new ArrayList<>(List.of(b1,b2,b3,b4,baby1,baby2,baby3,boys1,boys2,boys3,generic1,generic2));
        List<Product> arrayDiBooks = storeList.stream()
                .filter(product -> product.getCategory().equals("Books"))
                .filter(product -> product.getPrice()>100).toList();
        System.out.println(storeList);
        System.out.println(arrayDiBooks);

//        System.out.println(b1);
//        System.out.println(b3);
//        System.out.println(generic1);


    }
}
