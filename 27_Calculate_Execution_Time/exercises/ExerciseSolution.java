import java.util.Arrays;

/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Execution Time  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Execution Time Exercise Solutions ===\n");

        System.out.println("Exercise 1: Benchmark sorts (n=5000)");
        benchmarkSorts(5_000);

        System.out.println("\nExercise 2: Verify growth rates");
        verifyGrowth();

        System.out.println("\nExercise 3: Warmup effect");
        showWarmupEffect();
    }

    static void benchmarkSorts(int n) {
        int[] base = generateRandom(n);

        int[] a1 = base.clone();
        long s = System.nanoTime(); bubbleSort(a1);
        System.out.printf("  Bubble Sort:  %4d ms%n", (System.nanoTime()-s)/1_000_000);

        int[] a2 = base.clone();
        s = System.nanoTime(); mergeSort(a2, 0, a2.length-1);
        System.out.printf("  Merge Sort:   %4d ms%n", (System.nanoTime()-s)/1_000_000);

        int[] a3 = base.clone();
        s = System.nanoTime(); Arrays.sort(a3);
        System.out.printf("  Arrays.sort:  %4d ms%n", (System.nanoTime()-s)/1_000_000);
    }

    static void verifyGrowth() {
        // O(n): time should ~double when n doubles
        for (int n : new int[]{10_000, 20_000}) {
            long sum = 0, s = System.nanoTime();
            for (int i = 0; i < n; i++) sum += i;
            System.out.printf("  O(n)  n=%,6d: %4d ms (sum=%d)%n", n, (System.nanoTime()-s)/1_000_000, sum);
        }
        // O(n^2): time should ~quadruple when n doubles
        for (int n : new int[]{1_000, 2_000}) {
            long count = 0, s = System.nanoTime();
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) count++;
            System.out.printf("  O(n^2) n=%,5d: %4d ms%n", n, (System.nanoTime()-s)/1_000_000);
        }
    }

    static void showWarmupEffect() {
        for (int run = 1; run <= 5; run++) {
            int[] arr = generateRandom(30_000);
            long s = System.nanoTime();
            Arrays.sort(arr);
            System.out.printf("  Run %d: %d ms%n", run, (System.nanoTime()-s)/1_000_000);
        }
        System.out.println("  (First run often slowest due to JIT compilation warmup)");
    }

    static int[] generateRandom(int n) { int[] a=new int[n]; for(int i=0;i<n;i++) a[i]=(int)(Math.random()*1000000); return a; }
    static void bubbleSort(int[] a) { for(int i=0;i<a.length-1;i++) for(int j=0;j<a.length-1-i;j++) if(a[j]>a[j+1]){int t=a[j];a[j]=a[j+1];a[j+1]=t;} }
    static void mergeSort(int[] a,int l,int r){if(l>=r)return; int m=l+(r-l)/2; mergeSort(a,l,m); mergeSort(a,m+1,r); int n1=m-l+1,n2=r-m; int[] L=new int[n1],R=new int[n2]; for(int i=0;i<n1;i++)L[i]=a[l+i]; for(int j=0;j<n2;j++)R[j]=a[m+1+j]; int i=0,j=0,k=l; while(i<n1&&j<n2)a[k++]=(L[i]<=R[j])?L[i++]:R[j++]; while(i<n1)a[k++]=L[i++]; while(j<n2)a[k++]=R[j++];}
}
