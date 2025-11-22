package Variante;

class Heros extends Power{
    private int id;
    private String name;


    public Heros(int psy, String ability) {
        super(psy, ability);
    }

    public Heros(int psy, String ability, int id, String name) {
        super(psy, ability);
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id<=0 || id>=1000)
            System.out.println("Id invalid: "+id+" - must be between 1 and 999");
        else
            this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
