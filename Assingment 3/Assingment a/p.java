// import java.util.Scanner;
// class Test{
//     public static void main(String args[])
//     {
//         Scanner sc=new Scanner(System.in);
//         int row=sc.nextInt();
//         int col=row;
//         for(int i=0;i<row;i++)
//         {
//             for(int j=0;j<col;j++)
//             {
//                 if(i==row-1)
//                 {
//                     System.out.print("*");
//                 }
//                 else if(i>1 && (j>=1 && j<i))
//                 {
//                     System.out.print("@");

//                 }
//                 else if(j<=i)
//                 {
//                     System.out.print("*");
//                 }
//                 else
//                 {
//                     System.out.print(" ");
//                 }
                
//             }
//             System.out.print("\n");
//         }
       

//     }
// }

// // import java.util.Scanner;

// // class PascalTriangle {
// //     public static void main(String[] args) {
// //         Scanner sc = new Scanner(System.in);
// //         System.out.print("Enter number of rows: ");
// //         int rows = sc.nextInt();

// //         for (int i = 0; i < rows; i++) {
// //             // Print spaces for formatting
// //             for (int space = 0; space < rows - i; space++) {
// //                 System.out.print(" ");
// //             }

// //             int number = 1;
// //             for (int j = 0; j <= i; j++) {
// //                 System.out.print(number + " ");
// //                 number = number * (i - j) / (j + 1);
// //             }

// //             System.out.println();  // Move to next row
// //         }
// //     }
// // }


import java.util.Scanner;

class Test{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int row=sc.nextInt();
        int col=(row*2)-1;
        System.out.println(row);
        System.out.println(col);
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                
                        if(j>=(col/2)-i && j<=(col/2+i) )
                {
                    System.out.print("*");
                }
                
                else System.out.print(" ");

            }
            System.out.println();
        }

    }
