package com.wipro.hotel.main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.hotel.service.HotelBillService;

public class Main_class {

	public static void main(String[] args) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	    HotelBillService h = new HotelBillService();

	    Date bookingDate = null;
		try {
			bookingDate = formatter.parse("11/06/2017");
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    Date departureDate = null;
		try {
			departureDate = formatter.parse("10/07/2017");
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    System.out.println(
	        h.calculateBill("CC112233", bookingDate, departureDate, "AC")
	    );

	}

}
