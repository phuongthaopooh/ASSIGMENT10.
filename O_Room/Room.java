package O_Room;

import java.util.*;

public abstract class Room implements IRoom {

    private String id;
    private String name;
    private double baseCost;

    public Room() {

    }

    public Room(String id, String name, double baseCost) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
    }

    public String getID() {
        return id;
    }

    public void setID(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;

    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }
    Scanner sc = new Scanner(System.in);
    @Override
    public void addRoom(){
        System.out.print("id:");
        setID(sc.nextLine());
        System.out.print(" name:");
        setName(sc.nextLine());
        System.out.print("baseCost:");
        setBaseCost(sc.nextDouble());
    }
    @Override
    public void updateRoom() {
        sc.nextLine();
        System.out.print(" Id:");
        setID(sc.nextLine());
        System.out.print(" Name:");
        setName(sc.nextLine());
        System.out.print("baseCost:");
        setBaseCost(sc.nextDouble());
    }
        @Override
        public void displayDetails(){
    System.out.println("id:"+ getID()+",name:"+getName()+",baseCost:"+getBaseCost());
}
}
