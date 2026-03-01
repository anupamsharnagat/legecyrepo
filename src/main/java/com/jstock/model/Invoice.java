package com.jstock.model;

import java.sql.Timestamp;
import java.util.List;

public class Invoice {
    private int id;
    private String customerName;
    private Timestamp invoiceDate;
    private List<InvoiceItem> items;

    public Invoice() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Timestamp getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Timestamp invoiceDate) { this.invoiceDate = invoiceDate; }
    public List<InvoiceItem> getItems() { return items; }
    public void setItems(List<InvoiceItem> items) { this.items = items; }
}
