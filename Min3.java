import java.util.Arrays;
public class Min3
{
    public static void main(String[] args)
    {
        int []a={9,123,20,75,7,5};
        int min2=a[0];
        int min1=a[0]; 
        int min3=a[0];
        for(int i=0;i<a.length;i++)
        {
            if(a[i]<min1)
            {
                min3=min2;
                min2=min1;
                min1=a[i];
            }
            else if(a[i]<min2&& a[i]!=min1)
            {
                min3=min2;
                min2=a[i];
            }
            else if (a[i]<min3 && a[i]!=min2)
            {
                min3=a[i];
            }
        }
        System.out.println(min1);
        System.out.println(min2);
        System.out.println(min3);
    }
}
