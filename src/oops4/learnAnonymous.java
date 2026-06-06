package oops4;

public class learnAnonymous {


    Outerclass obj = new Outerclass() {


    };
    SuperInterFace obj2 = new SuperInterFace() {
        @Override
        public void interFaceMethod() {

        }
    };
    SuperInterFace obj3 = () -> {//lambda Expression

    };

    public static void main(String[] args) {
        WalkAble walkAble = (steps) -> {
            System.out.println("Walked" + steps + "steps");
            return steps;
        };
        walkAble.walks(100);

        WalkAble obj2 = ( steps)-> 2*steps;
        System.out.println(obj2.walks(8));
    }
}

interface WalkAble{
        int walks(int steps);
    }

    class Outerclass{
    public void Outermethod(){

    }

}

@FunctionalInterface
interface SuperInterFace{
    void interFaceMethod();




}



