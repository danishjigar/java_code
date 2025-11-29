interface callback{
    void callback (int param);
}
class client implements callback{
    //implement callback's interface
    public void callback(int p) {
        System.out.println("callback called with " + p);
    }
}
class TestFace {
    public static void main(String [] args){
        callback c = new client();
        c.callback(42);
    }
}
