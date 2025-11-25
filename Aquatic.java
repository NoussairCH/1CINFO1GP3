package entities;

public sealed abstract  class  Aquatic extends Animal permits Dolphin, Penguin {

    protected String habitat;

    public Aquatic(){

    }

    public Aquatic(String family, String name, int age, boolean isMammal,String habitat) {
//        super(family, name, age, isMammal);
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat = habitat;
    }
    public String getHabitat(){
        return this.habitat;
    }
    public void setHabitat(String habitat){
        this.habitat = habitat;
    }
    public abstract void swim();
    //@Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        return true;
    } 



    
}
