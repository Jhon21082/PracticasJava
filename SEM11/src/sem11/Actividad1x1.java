package sem11;
import java.util.Arrays;

public class Actividad1x1 {
	public static void burbuja(int[] xVector) {
	    int n = xVector.length;
	    int i,j;
	    for (i = 0; i < n - 1; i++) {
	        for (j = i+1; j < n ; j++) {
	            if (xVector[i] > xVector[j]) {	                
	                int temp = xVector[i];
	                xVector[i] = xVector[j];
	                xVector[j] = temp;
	            }
	        }
	    }
	}
	public static void main(String[] args) {
		int[] xA={7,-5,8,4,3,1,8,9,0,8};
		System.out.println(Arrays.toString(xA));
		burbuja(xA);
		System.out.println(Arrays.toString(xA));

	}

}
