public class instance{
    String name;
    static void cityname(){
        System.out.println("Sathyamangalam");
    }
    void name(){
        System.out.println("Personname:" + name);
    }
    public static void main(String[] args){
        instance.cityname();
        instance s1 = new instance();
        s1.name = "Varsha";
        s1.name();
    }
}
