package learnPolymorphism;

class Data {
    int data;

    public void printData() {
        System.out.println(data);
    }

    public void printData(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(data);

        }
    }
}

class ChildData extends Data{
         public void printData(){
             System.out.println("Overriden "+ data);
         }



    }

public class learnPolymorphism {

    public static void main(String[] args) {

        Data d;
        d = new ChildData();
        Data d2 = new Data();
        d.printData(5);
//        Integer a = 5;
//        Data obj = new Data();
//        obj.data = 5;
//        changeValue(a,obj);
//        System.out.println(a);
//        System.out.println(obj.data);

    }
}

//    static void changeValue(int a,Data obj){
//        a = 10;
//        obj.data = 100;
//    }
//}
