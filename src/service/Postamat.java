package service;


import model.Shipment;

import java.math.BigDecimal;

public class Postamat {
    private final PostCell[] cells;

    public Postamat(PostCell[] cells) {
        this.cells = cells;
    }

    public int putShipment(Shipment shipment) {
        for (int i = 0; i < cells.length; i++) {
            if (cells[i].canAcceptShipment(shipment)) {
                cells[i].putShipment(shipment);
                return i;
            }
        }
        return -1; // не нашлось подходящей ячейки
    }

    public Shipment getShipment(int numberOfCell) {
        if (numberOfCell < 0 || numberOfCell >= cells.length) return null;
        return cells[numberOfCell].extractShipment();
    }

    public BigDecimal weightAllShipments() {
        BigDecimal total = BigDecimal.ZERO;
        for (PostCell cell : cells) {
            if (cell.hasShipment()) {
                total = total.add(cell.getShipment().weight());
            }
        }
        return total;
    }
}
