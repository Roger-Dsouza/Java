import java.util.ArrayList;

public class SetArray extends Set {

    // Could use ArrayList, or any other class that implements List
    ArrayList<Integer> data;

    SetArray() {
        data = new ArrayList<Integer>();
    }

    public String toString() {
        return data.toString();
    }

    // ---------------------------------------------------------
    //         Your code goes under here
    // ---------------------------------------------------------

    private int search(ArrayList<Integer> nums,int lo,int hi, int target){
        if (hi-lo==0){
            if (nums.get(hi)==target) return hi;
        }else if (hi-lo==1){
            if (nums.get(hi)==target) return hi;
            else if (nums.get(lo)==target) return lo;
            else if (nums.get(lo)<target && nums.get(hi)>target) return hi;
        }


        if (nums.get(hi)<target) return hi+1;
        else if (nums.get(lo)>target) return lo;
        else{
            int mid=(hi+lo)/2;
            if (nums.get(mid)==target) return mid;
            else{
                if (nums.get(mid)>target) return search(nums,0,mid-1,target);
                else return search(nums,mid+1,hi,target);
            }
        }

    }
    private int invertCount(ArrayList<Integer> nums1,int lo1,int hi1,int lo2,int hi2){
        int returnTotal=0;

        int point1=lo1;
        int point2=lo2;

        while (point1<=hi1 && point2<=hi2){


        }


        for (int a=lo1;a<=hi1;a++){
            for (int b=lo2;b<=hi2;b++){
                if (nums1.get(a)>nums1.get(b)){
                    returnTotal++;

                }
            }
        }
        return returnTotal;
    }



    private int invertSect(ArrayList<Integer> nums,int lo,int hi){
        if (hi-lo==0) return 0;
        else if (hi-lo==1) return nums.get(hi)>nums.get(lo) ? 0:1;
        else{
            int mid=(hi+lo)/2;
            int interim= invertSect(nums,lo,mid)+invertSect(nums,mid+1,hi);
            return interim+invertCount(nums,lo,mid,mid+1,hi);

        }

    }


    public int numInverts(){
        return invertSect(this.data,0,this.data.size()-1);
    }

    public SetArray insert(Integer t) {
        if (this.data.isEmpty()) this.data.add(t);
        int place=search(this.data, 0, this.data.size() - 1, t);
        System.out.println(place);
        if (place>this.data.size()-1) this.data.add(t);
        else this.data.add(search(this.data,0,this.data.size()-1,t),t);
        return this;
    }

    public boolean member(Integer t) {
        int place=search(this.data,0,this.data.size()-1,t);
        if (place>=this.data.size()) return false;
        return (this.data.get(place).equals(t));
    }

}

