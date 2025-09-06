public class Hello {

    public static void main(String a []) {
        int nums[][]=new int [3][]; //jagged
        nums[0]=new int [3];
        nums[1]=new int [4];
        nums[2]=new int [2];

        for(int i=0;i<nums.length;i++)
		{
			for(int j=0;j<nums[i].length;j++)
			{
				nums[i][j]=(int)(Math.random()*10);
			}

        }

        for(int n[]:nums)
		{
			for(int m:n)
			{
				System.out.print(m+" ");
			}
			System.out.println();
		}

        int num[][][]=new int [3][4][5]; //3d
    for(int i=0;i<num.length;i++){
        for(int j=0;j<num[i].length;j++){
            for(int k=0;k<num[i][j].length;k++){
                num[i][j][k]=(int)(Math.random()*10);
            }
        }
    }
    
    for (int[][] layer : num) {  // For each 2D layer in the 3D array
        for (int[] row : layer) {  // For each row in the current 2D layer
            for (int element : row) {  // For each element in the current row
                System.out.print(element + " ");
            }
            System.out.println();  // Newline after each row
        }
        System.out.println();  // Extra newline between layers
    }
    
    // array obj
    student s1= new student();
    s1.name="suyog";
    s1.marks=88;
    
    student s2=new student();
    s2.name="sadf";
    s2.marks=33;

    student students[]=new student[2];
    students[0]=s1;
    students[1]=s2;

    for(student std: students){
        System.out.println(std.name+":"+std.marks);
    }

    }

 }

 class student{
    int marks;
    String name;
 }




    

