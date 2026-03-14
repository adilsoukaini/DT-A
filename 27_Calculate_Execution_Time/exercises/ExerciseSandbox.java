import java.util.Arrays;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Execution Time         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Execution Time Exercises ===\n");

        System.out.println("Exercise 1: Time three sorting algorithms");
        System.out.println("Sort 5,000 elements:");
        benchmarkSorts(5_000);
        System.out.println();

        System.out.println("Exercise 2: Verify O(n) vs O(n^2) growth");
        System.out.println("If time doubles when n doubles -> O(n)");
        System.out.println("If time quadruples when n doubles -> O(n^2)");
        verifyGrowth();
        System.out.println();

        System.out.println("Exercise 3: JVM warmup effect");
        showWarmupEffect();
    }

    /** TODO: Time bubble sort, merge sort, and Arrays.sort on same data */
    static void benchmarkSorts(int n) {
        int[] base = generateRandom(n);
        // TODO: for each algorithm, clone base, time it, print result
        System.out.println("  (implement timing here)");
    }

    /** TODO: Run O(n) and O(n^2) code for n=1000 and n=2000.
     *  Show that O(n) time ~doubles but O(n^2) time ~quadruples */
    static void verifyGrowth() {
        // TODO: time a simple loop for n=1000 and n=2000
        // time a nested loop for n=500 and n=1000
        System.out.println("  (implement growth verification here)");
    }

    /** TODO: Run the same code 5 times, print each time.
     *  Observe that the first run is often slower (JIT not warmed up) */
    static void showWarmupEffect() {
        System.out.println("  Running same code 5 times:");
        for (int run = 1; run <= 5; run++) {
            // TODO: time sorting 10,000 random integers
            System.out.println("    Run " + run + ": (implement)");
        }
    }

    static int[] generateRandom(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = (int)(Math.random() * 1_000_000);
        return arr;
    }

    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length-1; i++)
            for (int j = 0; j < a.length-1-i; j++)
                if (a[j] > a[j+1]) { int t=a[j]; a[j]=a[j+1]; a[j+1]=t; }
    }

    static void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;
        int m = l + (r - l) / 2;
        mergeSort(a, l, m); mergeSort(a, m+1, r);
        int n1=m-l+1, n2=r-m; int[] L=new int[n1], R=new int[n2];
        for(int i=0;i<n1;i++) L[i]=a[l+i]; for(int j=0;j<n2;j++) R[j]=a[m+1+j];
        int i=0,j=0,k=l; while(i<n1&&j<n2) a[k++]=(L[i]<=R[j])?L[i++]:R[j++];
        while(i<n1) a[k++]=L[i++]; while(j<n2) a[k++]=R[j++];
    }
}
