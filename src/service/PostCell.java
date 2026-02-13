package service;

import model.CellStatus;
import model.Dimensions;
import model.FitResult;
import model.Shipment;

public class PostCell {
    private final Dimensions dimensions;
    private CellStatus status;
    private Shipment shipment;

    public PostCell(Dimensions dimensions) {
        this.dimensions = dimensions;
        this.status = CellStatus.WORK;
        this.shipment = null;
    }


    public Dimensions getDimensions() {
        return dimensions;
    }

    public CellStatus getStatus() {
        return status;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public boolean hasShipment() {
        return shipment != null;
    }
    public boolean canAcceptShipment(Shipment shipment) {
        return !hasShipment()
                && status == CellStatus.WORK
                && shipment.dimensions().checkFit(this.dimensions) == FitResult.FITS;
    }
    // Кладёт посылку в ячейку, если возможно
    public boolean putShipment(Shipment shipment) {
        if (canAcceptShipment(shipment)) {
            this.shipment = shipment;
            return true;
        }
        return false;
    }
    // Извлекает посылку из ячейки
    public Shipment extractShipment() {
        if (!hasShipment()) return null;
        Shipment temp = this.shipment;
        this.shipment = null;
        return temp;
    }

    // Переводит ячейку в режим обслуживания (только если пустая)
    public boolean turnMaintenanceMode() {
        if (!hasShipment()) {
            this.status = CellStatus.AT_MAINTENANCE;
            return true;
        }
        return false; // нельзя перевести, если есть посылка
    }

    // Переводит ячейку обратно в рабочий режим
    public void turnWorkingMode() {
        this.status = CellStatus.WORK;
    }



}
