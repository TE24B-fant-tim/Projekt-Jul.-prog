public class Aircraft extends Unit implements FLyboy{
    private int Missiles;
    

    public Aircraft(int Missiles){
        super(100, "Infantry", 30, true);
        this.Missiles = Missiles;
    }

    public void Attackera(int Skada, int mål, int Ammo){
       if(Ammo > 0){
           mål = mål - Skada;
           Missiles--; 
       }
       else{
        
       }
    }
    public void taSkada(int Liv, int attack, boolean lever){
        Liv=- attack;
        if (Liv <= 0){
            lever = false;
        }
    }
    @Override
    public boolean getAreal() {
        return true;
    }
}
