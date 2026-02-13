package app;

import model.Dimensions;
import model.Shipment;
import java.math.BigDecimal;
import service.PostCell;
import service.Postamat;



public class Main {
    public static void main(String[] args) {

        // 1️⃣ Создаём несколько ячеек
        PostCell cell1 = new PostCell(new Dimensions(20, 15, 10));
        PostCell cell2 = new PostCell(new Dimensions(25, 20, 15));
        PostCell cell3 = new PostCell(new Dimensions(10, 10, 5));

        // 2️⃣ Создаём Postamat с этими ячейками
        Postamat postamat = new Postamat(new PostCell[]{cell1, cell2, cell3});

        // 3️⃣ Создаём несколько посылок
        Shipment parcel1 = new Shipment(new Dimensions(10, 5, 3), new BigDecimal("2.5"), "Книга");
        Shipment parcel2 = new Shipment(new Dimensions(15, 10, 8), new BigDecimal("5.0"), "Игрушка");
        Shipment parcel3 = new Shipment(new Dimensions(30, 25, 20), new BigDecimal("10.0"), "Большая коробка"); // не помещается
        Shipment parcel4 = new Shipment(new Dimensions(8, 8, 4), new BigDecimal("1.2"), "Маленькая коробка");

        // 4️⃣ Пытаемся положить все посылки в постамат
        int index1 = postamat.putShipment(parcel1);
        System.out.println("parcel1 положена в ячейку: " + index1);

        int index2 = postamat.putShipment(parcel2);
        System.out.println("parcel2 положена в ячейку: " + index2);

        int index3 = postamat.putShipment(parcel3);
        System.out.println("parcel3 положена в ячейку: " + index3 + " (не помещается, -1)");

        int index4 = postamat.putShipment(parcel4);
        System.out.println("parcel4 положена в ячейку: " + index4);

        // 5️⃣ Проверяем общий вес всех посылок
        System.out.println("Общий вес посылок в постамате: " + postamat.weightAllShipments() + " кг");

        // 6️⃣ Извлекаем все посылки и проверяем состояние
        for (int i = 0; i < 3; i++) {
            Shipment s = postamat.getShipment(i);
            System.out.println("Ячейка " + i + " извлекла посылку: " + (s != null ? s.description() : "пусто"));
        }

        // 7️⃣ Проверяем, что теперь все ячейки пустые
        System.out.println("После извлечения общий вес: " + postamat.weightAllShipments() + " кг");
    }
}
