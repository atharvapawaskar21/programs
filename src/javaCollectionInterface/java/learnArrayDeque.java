package javaCollectionInterface.java;

import java.util.ArrayDeque;
import java.util.Deque;

public class learnArrayDeque {
    public static void main(String[] args) {

        ArrayDeque<Integer> dq = new ArrayDeque<>();
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        stack.push(50);
        stack.push(60);
        stack.push(70);
        stack.push(80);

        System.out.println(stack.pop());
        System.out.println(stack.peek());

        System.out.println(stack);


        dq.offer(10);
        dq.offerLast(20);
        dq.offerFirst(30);
        dq.offerFirst(40);
////
//        System.out.println(dq.pollFirst());
//        System.out.println(dq.poll());
//        System.out.println(dq.pollLast());
//
//        System.out.println(dq.peekFirst());
//        System.out.println(dq.peek());
//        System.out.println(dq.peekLast());


        System.out.println(dq);
    }
}
