package Variante;

class Nmembre extends Power{
    private int id;
    private String name;

    public Nmembre(int psy, String ability) {
        super(psy, ability);
    }

    public Nmembre(int psy, String ability, int id, String name) {
        super(psy, ability);
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
       this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
