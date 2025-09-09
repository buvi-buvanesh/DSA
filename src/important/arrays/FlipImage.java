package important.arrays;

public class FlipImage {

    public static int[][] flipAndInvertImage(int[][] image) {
        int [][]result=new int[image.length][image[0].length];
        for (int i=0;i<image.length;i++){
            int k=0;
            for (int j=image[0].length-1;j<=0;j--){
                result[i][k++]=image[i][j]==0?1:0;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(flipAndInvertImage(new int[][]{{1,1,0},{1, 0, 1},{0,0,0}}));
    }
}
