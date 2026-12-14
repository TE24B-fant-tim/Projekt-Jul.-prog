public class Infantry extends Unit implements FLyboy {
private int Ammo;

    public Infantry(int ammo){
        super(100, "Infantry", 30, true);
        this.Ammo = ammo;
    }

    public void Attackera(int Skada, int mål, int ammo){
       if(Ammo > 0){
           mål = mål - Skada;
           Ammo--; 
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


