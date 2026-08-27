package ArrayLogic;

import java.util.ArrayList;

public class learningArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(0, 2);
        list.add(1, 5);
        list.add(2, 50);
        list.add(2, 8);
        list.add(1, 2);


        int[] arr = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }


        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}