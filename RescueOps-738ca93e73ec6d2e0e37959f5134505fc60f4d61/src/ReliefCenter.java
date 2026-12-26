class ReliefCenter {
    private int medkit;
    private int fuel;
    private int medicine;
    private int food;
    private double x;
    private double y;
    ReliefCenter(int x,int y,int a,int b) {
        medkit=x;
        fuel=y;
        medicine=a;
        food=b;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void SetCenter(double x, double y){
        this.x=x;
        this.y=y;
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

}
