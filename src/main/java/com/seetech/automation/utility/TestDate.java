package com.seetech.automation.utility;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDate {

	public static void main(String[] args) throws Exception {
		String s = "7-7-2024";
		SimpleDateFormat sdf = new SimpleDateFormat("mm-dd-yyyy");
		String date1 = sdf.format(sdf.parse(s)).replace('-', '/');
		System.out.println(date1);
	}

}
