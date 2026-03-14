import java.util.Arrays;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Calculate Execution Time║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      CALCULATE EXECUTION TIME        ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        System.out.println("-- PART 1: Big-O verification --\n");
        compareComplexities();

        System.out.println("\n-- PART 2: Sort algorithm comparison --\n");
        compareSortAlgorithms();

        System.out.println("\n-- PART 3: Search algorithm comparison --\n");
        compareSearchAlgorithms();

        System.out.println("\n-- PART 4: Useful timing patterns --\n");
        timingPatterns();
    }

    static void compareComplexities() {
        int n = 50_000;
        long start, end;

        // O(n)
        start = System.nanoTime();
        long sum = 0;
        for (int i = 0; i < n; i++) sum += i;
        end = System.nanoTime();
        System.out.printf("O(n)    n=%,6d: %6d ms  (sum=%d)%n", n, (end-start)/1_000_000, sum);

        // O(n log n)
        int[] arr = generateRandom(n);
        start = System.nanoTime();
        Arrays.sort(arr);
        end = System.nanoTime();
        System.out.printf("O(nlogn)n=%,6d: %6d ms  (Arrays.sort)%n", n, (end-start)/1_000_000);

        // O(n^2) on smaller input
        int m = 5_000;
        start = System.nanoTime();
        long count = 0;
        for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) count++;
        end = System.nanoTime();
        System.out.printf("O(n^2)  n=%,6d: %6d ms%n", m, (end-start)/1_000_000);
    }

    static void compareSortAlgorithms() {
        int n = 10_000;
        int[] base = generateRandom(n);
        System.out.println("Sorting " + n + " random integers:");

        // Bubble sort
        int[] arr1 = base.clone();
        long start = System.nanoTime();
        bubbleSort(arr1);
        System.out.printf("  Bubble Sort  O(n^2): %4d ms%n", (System.nanoTime()-start)/1_000_000);

        // Merge sort
        int[] arr2 = base.clone();
        start = System.nanoTime();
        mergeSort(arr2, 0, arr2.length-1);
        System.out.printf("  Merge Sort O(nlogn): %4d ms%n", (System.nanoTime()-start)/1_000_000);

        // Arrays.sort (Java's built-in)
        int[] arr3 = base.clone();
        start = System.nanoTime();
        Arrays.sort(arr3);
        System.out.printf("  Arrays.sort (built-in): %4d ms%n", (System.nanoTime()-start)/1_000_000);
    }

    static void compareSearchAlgorithms() {
        int n = 1_000_000;
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) sorted[i] = i;
        int target = 999_999; // worst case for linear

        System.out.println("Searching for " + target + " in " + n + " elements:");

        long start = System.nanoTime();
        int r1 = linearSearch(sorted, target);
        System.out.printf("  Linear Search O(n):    %5d ms  (idx=%d)%n", (System.nanoTime()-start)/1_000_000, r1);

        start = System.nanoTime();
        for (int i = 0; i < 1_000_000; i++) { // run many times to measure accurately
            binarySearch(sorted, target);
        }
        long binaryTime = System.nanoTime() - start;
        System.out.printf("  Binary Search O(logn): ~0 ms   (avg over 1M calls: %d ns/call)%n", binaryTime/1_000_000);
    }

    static void timingPatterns() {
        System.out.println("Useful patterns:");
        System.out.println("  // High precision (nanoseconds):");
        System.out.println("  long start = System.nanoTime();");
        System.out.println("  // ... your code ...");
        System.out.println("  long elapsed = System.nanoTime() - start;");
        System.out.println("  System.out.println(elapsed + \" ns  =  \" + elapsed/1_000_000 + \" ms\");");
        System.out.println();
        System.out.println("  // For JVM warmup: run the code 3-5 times, discard first few runs.");
        System.out.println("  // JIT compilation makes later runs faster than the first.");
    }

    static int linearSearch(int[] arr, int t) { for(int i=0;i<arr.length;i++) if(arr[i]==t) return i; return -1; }
    static int binarySearch(int[] arr, int t) { int l=0,r=arr.length-1; while(l<=r){int m=l+(r-l)/2; if(arr[m]==t)return m; if(arr[m]<t)l=m+1; else r=m-1;} return -1; }
    static void bubbleSort(int[] a) { for(int i=0;i<a.length-1;i++) for(int j=0;j<a.length-1-i;j++) if(a[j]>a[j+1]){int t=a[j];a[j]=a[j+1];a[j+1]=t;} }
    static void mergeSort(int[] a,int l,int r){if(l>=r)return; int m=l+(r-l)/2; mergeSort(a,l,m); mergeSort(a,m+1,r); merge(a,l,m,r);}
    static void merge(int[] a,int l,int m,int r){int n1=m-l+1,n2=r-m; int[] L=new int[n1],R=new int[n2]; for(int i=0;i<n1;i++)L[i]=a[l+i]; for(int j=0;j<n2;j++)R[j]=a[m+1+j]; int i=0,j=0,k=l; while(i<n1&&j<n2)a[k++]=(L[i]<=R[j])?L[i++]:R[j++]; while(i<n1)a[k++]=L[i++]; while(j<n2)a[k++]=R[j++];}
    static int[] generateRandom(int n) { int[] a=new int[n]; for(int i=0;i<n;i++) a[i]=(int)(Math.random()*1000000); return a; }
}
