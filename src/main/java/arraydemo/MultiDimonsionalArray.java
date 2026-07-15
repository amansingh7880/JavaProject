package arraydemo;

public class MultiDimonsionalArray {
    public static void main(String[] args) {
        int arr[][]={
                {
                        1,2,3,4
                },
                {
                        5,6,7,8
                }
        };
        //int arr[][]=new [3][4];
        int arr1[][]=new int [3][4];

//        for (int i = 0; i <arr.length ; i++) {
//            for (int j = 0; j <4; j++) {
//                System.out.println(arr[i][j]);
//            }
        int random=0;
        for (int i = 0; i <3 ; i++) {
            for (int j = 0; j < 4; j++) {
                {
                    arr1[i][j]=(int) (Math.random()*10);
                }
            }
        }

            for (int i = 0; i <3 ; i++) {
                for (int j = 0; j <4; j++) {
                    System.out.print(arr1[i][j]+" ");
                }
                System.out.println();
        }
    }
}
