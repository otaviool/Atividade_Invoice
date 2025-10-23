package view;

import model.Invoice;
import model.Item;
import model.InvoiceFormatter;
import model.EmailService;

public class Main {
    public static void main(String[] args) {


        Invoice invoice = new Invoice("Emerson Carvalho");
        invoice.addItem(new Item("Produto A", 2, 50));
        invoice.addItem(new Item("Produto B", 3, 30));


        InvoiceFormatter formatter = new InvoiceFormatter();
        String formattedInvoice = formatter.formatInvoice(invoice);


        EmailService emailService = new EmailService();
        emailService.sendByEmail("emerson@email.com", formattedInvoice);
    }
}