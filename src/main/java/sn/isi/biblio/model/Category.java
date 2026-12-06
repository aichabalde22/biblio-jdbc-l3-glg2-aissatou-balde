package sn.isi.biblio.model;

public class Category {
    private int id;
    private String label;

    public Category(int id, String label){
        setId(id);
        setLabel(label);
    }

    public int getId(){
        return id;
    }
    public String getLabel(){
        return label;
    }
    public void setId(int id){
        if(id<0){
            throw new IllegalArgumentException("L'identifiant ne doit pas etre negatif");
        }
        this.id=id;
    }
    public void setLabel(String label){
        if(label==null || label.trim().length()>100 || label.isBlank()){
            throw new IllegalArgumentException("Le label ne doit pas etre vide et sa longueur ne doit pas depasser 100");
        }
        this.label=label.trim();
    }

    @Override
    public String toString(){
        return "ID Categorie: "+ id + "\n"+
                "Son Label: "+ label ;
    }
}
