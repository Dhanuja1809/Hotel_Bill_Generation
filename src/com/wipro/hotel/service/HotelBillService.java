package com.wipro.hotel.service;

import java.util.Date;

import com.wipro.hotel.entity.Customer;
import com.wipro.hotel.exception.InvalidDataException;
import com.wipro.hotel.exception.InvalidRoomTypeException;

public class HotelBillService {

    public String validateData(String customerId,
                               Date bookingDate,
                               Date departureDate,
                               String roomType) {

        try {
            if (customerId == null || customerId.length() != 8) {
                throw new InvalidDataException("InvalidDataException");
            }

            if (bookingDate.after(departureDate)) {
                throw new InvalidDataException("InvalidDataException");
            }

            if (!roomType.equalsIgnoreCase("AC") &&
                !roomType.equalsIgnoreCase("Non-AC")) {
                throw new InvalidRoomTypeException("InvalidRoomTypeException");
            }

        } catch (InvalidDataException | InvalidRoomTypeException e) {
            return e.getMessage();
        }

        return "Valid";
    }

    public int getDaysStayed(Date bookingDate, Date departureDate) {
        return (int) ((departureDate.getTime() - bookingDate.getTime()) / 86400000);
    }

    public String calculateBill(String customerId,
                                Date bookingDate,
                                Date departureDate,
                                String roomType) {

        String result = validateData(customerId, bookingDate, departureDate, roomType);

        if (!result.equals("Valid")) {
            return result;
        }

        Customer customer = new Customer(customerId, departureDate, departureDate, roomType);

        int daysStayed = getDaysStayed(bookingDate, departureDate);
        double tariffPerDay = customer.getTariffPerDay();

        double billAmount = daysStayed * tariffPerDay;

        double tax;
        if (billAmount <= 5000) {
            tax = billAmount * 0.05;
        } else if (billAmount <= 10000) {
            tax = billAmount * 0.10;
        } else {
            tax = billAmount * 0.20;
        }

        double totalBill = billAmount + tax;

        return customer.toString() +
               "\nDays Stayed: " + daysStayed +
               "\nBill Amount: " + billAmount +
               "\nTax: " + tax +
               "\nTotal Bill Amount: " + totalBill;
    }
}
