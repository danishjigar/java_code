class volum
{
    int l,b,h,v;
    volum (int l1,int b1, int h1)
    {
        l= l1;
        b=b1;
        h=h1;
    }
    void calculate()
    {
        v=l*b*h;
    }
    void showData()
    {
        System.out.println("Volume ="+ v);
    }
}
class volumedemo {
    public static void main (String [] args)
    {
        volum v =new volum (10,5,8);
        v.calculate();
        v.showData();
    }
}