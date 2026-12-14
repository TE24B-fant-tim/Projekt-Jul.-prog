abstract class Unit {
    private int Liv;
    private String Namn;
    private int Skada; 
    private boolean Lever;
    

    public Unit(int Liv, String namn, int Skada, boolean lever){
        this.Liv = Liv;
        this.Namn = namn;
        this.Skada = Skada;
        this.Lever = lever;
    } 
    public int getLiv(){
        return Liv;
    }
    public int getSkada(){
        return Skada;
    }
    public String getNamn(){
        return Namn;
    }
    public void Attackera(int Skada, int mål){
        mål = mål - Skada;
    }
    public void taSkada(int Liv, int attack, boolean lever){
        Liv=- attack;
        if (Liv < 0){
            lever = false;
        }
    }
    // public void getAreal(){
    // return areal; }
    // 
}
