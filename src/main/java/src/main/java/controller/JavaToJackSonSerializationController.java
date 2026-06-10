package src.main.java.controller;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import src.main.java.bindings.Customer;
import src.main.java.bindings.Invoice;

public class JavaToJackSonSerializationController {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	Invoice in=new Invoice();
	Customer ct=new Customer();
	
	in.setInvoiceID("INVOICE-01");
	in.setInvoiceType("Purchase");
	
	ct.setFirstName("First");
	ct.setLastName("Last");
	ct.setPhoneNumber(123456789l);
	in.setCust(ct);
	
	ObjectMapper om=new ObjectMapper();
	om.writeValue(new File("invoice.json"), in);
	System.out.println(" Json file created successfully ");
	
}
}
