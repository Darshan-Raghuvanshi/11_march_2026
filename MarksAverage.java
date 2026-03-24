public class MarksAverage {
    public static void main(String[] args) {
        double marks[]={50.5,64.3,79.3,82.2,56.3};
        double sum = 0;
        System.out.println("--------Student aversge marks--------");
        for(int i =0;i<=4;i++)
        {
            sum=sum+marks[i];
        }
        double avg = sum/5;
        System.out.println("Average of the marks:"+avg);
    }
}
