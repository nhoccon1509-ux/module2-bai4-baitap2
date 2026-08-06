import java.util.Random;

public class Main {
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            //Đổi chỗ
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
    public static void main(String[] args) {
        int[] number = new int[100000];
        Random random = new Random();

        //Sinh 100000 số ngẫu nhiên
        for (int i = 0; i < number.length; i++) {
            number[i] = random.nextInt(100000);
        }
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();
        selectionSort(number);
        stopWatch.stop();
        System.out.println("Thời gian thực thi: " + stopWatch.getElapsedTime() + " ms");
    }
}