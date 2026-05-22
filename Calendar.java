import java.util.*;
class Calendar
{   int date[]={31,28,31,30,31,30,31,31,30,31,30,31};
    String days[]={"M","T","W","T","F","S","S"};
    String months[]={"JANUARY","FEBRUARY","MARCH","APRIL","MAY","JUNE","JULY","AUGUST","SEPTEMBER","OCTOBER","NOVEMBER","DECEMBER"};
    int y;
    void read(int z)
    {
        y=z;
    }
    int d(int p)
    {   int n = 0;
        for(int i=2001;i<p;i++)
        {
           if(i%4==0)
           n+=366;
           else
           n+=365;
        } n = n%7;
        return n;
    }
    int r(int q)
    {
        int n=0;
        for(int i=2000;i>=q;i--)
        {
           if(i%4==0)
           n+=366;
           else
           n+=365;
        } n = n%7;
        return n;
    }
    void show()
    {   int h;int v;
        if(y>=2001)
        h=d(y); 
        else
        h=7-r(y);
        for(int i=0;i<12;i++)
        { if(i==1 && y%4==0)
           {    date[1]=29;}
            System.out.println("    "+ months[i]);
            for(int j=0;j<7;j++)
            {
               System.out.print(days[j]+"    ");
            }
            System.out.println();
            
              v=1;
              for(int k=1;v<=date[i];k++)
              {   if(k<=h)
                  System.out.print("    ");
                  else if(k>h&&k<15)
                  { System.out.print(" "+v+"   ");
                      v++;
                    }
                    else
                    {
                        System.out.print(v+"   ");
                        v++;
                    }
                  if(k%7==0)
                  System.out.println();
                  
              }
            
            System.out.println();
            h=(h+date[i])%7;
        }
    }

    public static void main(String args[])
    {
        System.out.println("Welcome to Calendar Project");
        System.out.println("Calendar of which year?");
        Scanner scnr = new Scanner(System.in);
        int x = scnr.nextInt();
        Calendar ob = new Calendar();
        ob.read(x);
        ob.show();
    }
}