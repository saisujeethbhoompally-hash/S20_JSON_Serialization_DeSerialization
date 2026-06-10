package src.main.java.bindings;

public class Invoice {
private String invoiceID;

private String invoiceType;

private Customer cust;

public Customer getCust() {
	return cust;
}
public void setCust(Customer cust) {
	this.cust=cust;
}
public String getInvoiceID() {
	return invoiceID;
}
public void setInvoiceID(String invoiceID) {
	this.invoiceID = invoiceID;
}
public String getInvoiceType() {
	return invoiceType;
}
public void setInvoiceType(String invoiceType) {
	this.invoiceType = invoiceType;
}
@Override
public String toString() {
	return "Invoice [invoiceID=" + invoiceID + ", invoiceType=" + invoiceType + ", cust=" + cust + "]";
}



}
