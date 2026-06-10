package src.main.java.controller;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import src.main.java.bindings.Invoice;

public class JackSonToJavaDeSerializationController {
public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
	ObjectMapper om=new ObjectMapper();
	Invoice invoiceObj = om.readValue(new File("invoice.json"), Invoice.class);
	System.out.println(invoiceObj.toString());
	
}
}
