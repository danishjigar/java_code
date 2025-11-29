class volume
{
    int l,b,h,v;
    void getdata()
    {
        l=10;
        b=14;
        h=12;
    }
    int calculate()
    {
        v=l*b*h;
        return v;
    }
}
class volu
{
    public static void main(String [] args)
    {
        int vol;
        volume v = new volume();
        v.getdata();
        vol=v.calculate();
        System.out.println("volume = "+vol);
    }
}