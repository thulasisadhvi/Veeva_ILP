package src.ConstructorChaining;

class phone{
    String brand;
    phone(String brand){
        this.brand=brand;
    }
}
class smartphone extends phone{
    int storageDB;
    smartphone(String brand) {
        this(brand,64);
    }
    smartphone(String brand,int storageGB){
        super(brand);
        this.storageDB=storageGB;
    }
    public void print(){
        System.out.println("name:"+this.brand);
        System.out.println("storage:"+this.storageDB);
    }
}
public class chaining2 {
    public static void main(String[] args){
        smartphone p=new smartphone("apple");
        p.print();
    }
}
