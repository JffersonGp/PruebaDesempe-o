package model;

public class PartnerModel {

    private int id;
    private String name;
    private boolean status;

    // creation of builders:


    public PartnerModel() {
    }

    public PartnerModel(int id, String name, boolean status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    // creation of setters and getters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // creation of toString


    @Override
    public String toString() {
        return "LoanModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status=" + status +
                '}';
    }
}
