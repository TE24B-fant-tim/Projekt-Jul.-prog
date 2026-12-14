public class Mech extends Unit implements FLyboy{
    private int Shells;

    public Mech(int Shells){
        super(100, "Infantry", 30, true);
        this.Shells = Shells;
    }

    public void Attackera(int Skada, int mål, int ammo){
       if(Shells > 0){
           mål = mål - Skada;
           Shells--; 
       }
    }
    public void taSkada(int Liv, int attack, boolean lever){
        Liv=- attack;
        if (Liv < 0){
            lever = false;
        }
    }
    @Override
    public boolean getAreal() {
        return false;
    }
}
