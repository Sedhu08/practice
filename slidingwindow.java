package sliding_window;

public class slidingwindow {
	public static int Arraysum(int[]arr,int k) {
		int maxsum=0;
		int windowsum=0;
		
		//arraysum
		for(int i=0;i<k;i++) {
			windowsum+=arr[i];
			}
		maxsum=windowsum;
		int start=0;
		//slidingwindow
		for(int j=k;j<arr.length;j++) {
			windowsum+=arr[j]-arr[start];
			start++;
			maxsum=Math.max(maxsum, windowsum);
		}
		
		return maxsum;
		
	}
	public static void main(String[]args) {
		int[]arr= {5,9,8,8,5};
		int result=Arraysum(arr,3);
		System.out.println(result);
	}
			

}
