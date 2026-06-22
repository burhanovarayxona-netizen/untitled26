package uz.imaan;

public class Smartphone extends Device {
    private double storage;
    public Smartphone(String brand,double storage ) {
        super(brand);
        this.storage=storage;
    }
    public void installApp(int size){
        if (size > storage ){
            System.out.println(" Not enough storage ");
        }else{
            storage -= size;
        }
    }

    public double getStorage() {
        return storage;
    }

    public void setStorage(double storage) {
        this.storage = storage;
    }
    public void showInfo (){
        System.out.println("brand: " + getBrand());
        System.out.println(" Storage: " + getStorage());

    }
}
