import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {25, 15, 5, 50, 20};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (final int element : inputArray1) {
            sum = sum + element;
            if (element > max) {
                max = element;
            }
            if (element < min) {
                min = element;
            }
        }
        float verage = (float) sum / inputArray1.length;
        float[] outputArray1 = new float[4];
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = verage;
        System.out.println("Исходный массив" + Arrays.toString(inputArray1));
        System.out.println("Массив с результатами" + Arrays.toString(outputArray1));
//задача 2
        int[] inputArray2 = {250, 150, 50, 500, 200};
        float[] outputArray2 = new float[inputArray2.length];
        int index = 0;
        for (float payout : inputArray2) {
            float tax = payout * 0.13f;
            outputArray2[index] = tax;
            index++;
        }
        System.out.println("Исходный массив" + Arrays.toString(inputArray2));
        System.out.println("Налоги: " + Arrays.toString(outputArray2));
//задача 3
        int[] inputArray3 = {25000, 15000, 500, 5000, 2000};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int index2 = 0;
        for (int bonus : inputArray3) {
            if (bonus > 5000) {
                outputArray3[index2] = true;
            } else {
                outputArray3[index2] = false;
            }
            index2++;
        }
        System.out.println("Исходный массив" + Arrays.toString(inputArray3));
        System.out.println("Бонусы " + Arrays.toString(outputArray3));
//задача 4
        int[] inputArray4 = {25000, 15000, -500, 5000, 2000};
        boolean[] outputArray4 = new boolean[1];
        for (int accountBalance : inputArray4) {
            if (accountBalance < 0) {
                outputArray4[0] = false;
                break;
            } else {
                outputArray4[0] = true;
            }
        }
        System.out.println("Исходный массив" + Arrays.toString(inputArray4));
        System.out.println("конечный " + Arrays.toString(outputArray4));
//задача 5
        int[] inputArray5 = {25000, 15000, -500, 0, 2000};
        int[] outputArray5 = new int[5];
        int quantity = 0;
        int index3 = 0;
        for (int balance : inputArray5) {
            outputArray5[index3] = balance;
            index3++;
            if (balance > 0) {
                quantity++;
            }
        }
        System.out.println("Исходный массив" + Arrays.toString(inputArray5));
        System.out.println("Количество рентабельных месяцев " + quantity);
        System.out.println("конечный " + Arrays.toString(outputArray5));
    }
}










