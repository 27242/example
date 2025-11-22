package Variante;

class Power {
    private int psy;
    private String ability;

    public Power(int psy, String ability) {
        this.psy = psy;
        this.ability = ability;
    }

    public int getPsy() {
        return psy;
    }

    public void setPsy(int psy) {
        if(psy<=0||psy>=101)
            System.out.println("Invalid Psy: "+psy+" - must be between 0 to 100");
        else
            this.psy = psy;
    }

    public String getAbility() {
        return ability;
    }

    public void setAbility(String ability) {
        this.ability = ability;
    }
}
