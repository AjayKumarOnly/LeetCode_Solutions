class Solution {
    public String largestNumber(int[] nums) {

        String[] arr = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }
        // ["3","30","34","5","9"]

       // Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));
       Arrays.sort(arr , new Comparator<String>(){
            public int compare(String a , String b){
                String order1 = a+b;
                String order2 = b+a;
                return order2.compareTo(order1); // decrease order , id order2 is greater then swap needed.
            }
       });

        if (arr[0].equals("0")) {
            return "0";
        }

        String res = "";

        for (String s : arr) {
            res += s;
        }

        return res;
    }
}