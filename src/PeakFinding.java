import java.util.Arrays;

public class PeakFinding {

    public static void main(String[] args) {
        System.out.println("Peak finding (outputs the index of a peak)");

        Integer[] xs = {3,9,10,14,15,7,2};
        System.out.print("xs: ");
        System.out.println(Arrays.toString(xs));

        System.out.print("findPeak: ");     System.out.println(findPeak(xs));
        System.out.print("findPeakFast: "); System.out.println(findPeakFast(xs));

        Integer[] ys = {3,7,22,47,36,33,31,30,25,21,20,15,7,4,10,22};
        System.out.print("ys: ");
        System.out.println(Arrays.toString(ys));

        System.out.print("findPeak: ");     System.out.println(findPeak(ys));
        System.out.print("findPeakFast: "); System.out.println(findPeakFast(ys));
    }

    public static int findPeak(Integer[] A) {
        int length=A.length;
        if (length==0) return -1;
        if (length==1) return A[0];
        else if (length==2){
            if (A[0]>=A[1]) return A[0];
            else return A[1];
        }else {
            if (A[length - 1] >= A[length - 2]) return A[length - 1];
            else {
                for (int b = 1; b < length - 1; b++) {
                    if (A[b] >= A[b - 1] && A[b] >= A[b + 1]) return A[b];
                }
            }
        }
        return -1;

    }

    public static int findPeakFast(Integer[] A) {
        int length=A.length;
        if (length==1) return A[0];
        else if (length==2) return (A[0]>=A[1]) ? A[0]:A[1];
        else{
            int mid=length/2;
            if (A[mid]>=A[mid+1] && A[mid]>=A[mid-1]){
                return A[mid];
            }else{
                if (A[mid]<=A[mid+1]){
                    return findPeakFast(Arrays.copyOfRange(A,mid+1,length-1));
                }else{
                    return findPeakFast(Arrays.copyOfRange(A,0,mid-1));
                }
            }

        }
    }

}

