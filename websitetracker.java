public class websitetracker {

    public static void main(String[] args)
 {
  String str = "lllvvpp";
 char[] a= str.toCharArray();

 for (int i = 0; i < a.length; i++) 
{
int count=1;
for(int j=i+1;j<a.length;j++)
{
if(a[i]== a[j])
{
count++;
}
else
{
break;
}
}
System.out.print(a[i]+""+count);
i=i+count-1;
}
}
}