import java.util.Random;

class PrimeThread extends Thread {
    private int[] arr;
    private int start;
    private int end;
    private int count = 0;
    private String threadName;

    public PrimeThread(String threadName, int[] arr, int start, int end) {
        this.threadName = threadName;
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    @Override
    public void run () {
        for (int i = start; i < end; i++) {
            if (isPrime(arr[i])) {
                count++;

                System.out.println(
                        threadName + ": " +
                                arr[i] + " : " +
                                java.time.LocalTime.now()
                );
            }
        }
    }

    public int getCount() {
        return count;
    }
}

public class Main {
    public static void main(String[] args) {

        int N = 10;
        int[] A = new int[N];

        Random rd = new Random();

        // Sinh dữ liệu ngẫu nhiên
        for (int i = 0; i < N; i++) {
            A[i] = rd.nextInt(99) + 1;
            if(i == N- 1) {
                A[i] = 3;
            }
        }

        for(int i = 0; i < N; i++) {
            System.out.println("\nA[" + i + "] = " + A[i]);
        }

        int k = 3; // số luồng bất kỳ

        PrimeThread[] threads = new PrimeThread[k];

        int size = N / k;

        // Tạo thread bằng vòng lặp
        for (int i = 0; i < k; i++) {

            int start = i * size;

            int end;

            // Thread cuối lấy phần dư
            if (i == k - 1) {
                end = N;
            } else {
                end = start + size;
            }

            threads[i] = new PrimeThread(
                    "T" + (i + 1),
                    A,
                    start,
                    end
            );
        }

        // Chạy tất cả thread
        for (int i = 0; i < k; i++) {
            threads[i].start();
        }

        // Chờ tất cả hoàn thành
        for (int i = 0; i < k; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Tổng hợp kết quả
        int total = 0;

        for (int i = 0; i < k; i++) {
            total += threads[i].getCount();
        }

        System.out.println("\nTong so nguyen to: " + total);
    }
}