import java.util.ArrayList;
import java.util.List;

interface Visitor {
    void visit(Bank bank);
    void visit(Company company);
    void visit(Resident resident);
    void visit(Restaurant restaurant);
}

interface Client {
    void accept(Visitor visitor);
}

class Company implements Client {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Bank implements Client {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Resident implements Client {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Restaurant implements Client {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class Person implements Client {
    @Override
    public void accept(Visitor visitor) {
        ((ExtendedInsuranceMessagingVisitor) visitor).visit(this);
    }
}

class InsuranceMessagingVisitor implements Visitor {

    public void sendInsuranceMails(List<Client> clients) {
        for (Client client : clients) {
            client.accept(this);
        }
    }

    @Override
    public void visit(Bank bank) {
        System.out.println("Sending mail about theft insurance...");
    }

    @Override
    public void visit(Company company) {
        System.out.println("Sending employees and equipment insurance mail...");
    }

    @Override
    public void visit(Resident resident) {
        System.out.println("Sending mail about medical insurance...");
    }

    @Override
    public void visit(Restaurant restaurant) {
        System.out.println("Sending mail about fire and food insurance...");
    }
}

class ExtendedInsuranceMessagingVisitor extends InsuranceMessagingVisitor {
    public void visit(Person person) {
        System.out.println("Sending mail about life insurance...");
    }
}

public class VisitorExample {
    public static void main(String[] args) {
        List<Client> clients = new ArrayList<>();
        clients.add(new Bank());
        clients.add(new Company());
        clients.add(new Resident());
        clients.add(new Restaurant());
        clients.add(new Person());

        InsuranceMessagingVisitor insuranceVisitor = new ExtendedInsuranceMessagingVisitor();
        insuranceVisitor.sendInsuranceMails(clients);
    }
}
