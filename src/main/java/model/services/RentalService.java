package model.services;

import model.entities.CarRental;
import model.entities.Invoice;

import java.time.Duration;

public class RentalService {

    private Double valuePerHour;
    private Double valuePerDay;
    private TaxService TaxService;

    public RentalService(Double valuePerHour, Double valuePerDay, TaxService TaxService) {
        this.valuePerHour = valuePerHour;
        this.valuePerDay = valuePerDay;
        this.TaxService = TaxService;
    }

    public void processInvoice(CarRental carRental) {

        double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
        double hours = minutes / 60;
        double basicPayment;
        if (hours <= 12.0) {
            basicPayment = valuePerHour * Math.ceil(hours);
        } else {
            basicPayment = valuePerDay * Math.ceil(hours / 24.0);
        }
        double tax = TaxService.tax(basicPayment);

        carRental.setInvoice(new Invoice(basicPayment, tax));
    }
}
