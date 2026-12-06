package sn.isi.biblio.model;

public class Author {
    private int id;
    private String lastName;
    private String firstName;
    private String nationality;

    public Author(int id, String lastName, String firstName, String nationality){
        setId(id);
        setLastName(lastName);
        setFirstName(firstName);
        setNationality(nationality);
    }

    public int getId(){
        return id;
    }
    public String getLastName(){
        return lastName;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getNationality(){
        return nationality;
    }

    public void setId(int id){
        if(id < 0){
            throw new IllegalArgumentException("L'id ne doit pas etre negatif");
        }
        this.id=id;
    }
    public void setLastName(String lastName){
        if(lastName==null || lastName.trim().length()>100 || lastName.isBlank()){
            throw new IllegalArgumentException("Le nom ne doit pas etre vide et sa longueur est inferieur a 101");
        }
        this.lastName=lastName.trim();
    }
    public void setFirstName(String firstName){
        if(firstName==null || firstName.isBlank()){
            this.firstName=null;
        }else if(firstName.trim().length()>100){
            throw new IllegalArgumentException("La longueur du prenom doit etre inferieur ou egal a 100");
        } else{
            this.firstName=firstName.trim();
        }
    }
    public void setNationality(String nationality){
        if(nationality==null || nationality.isBlank()){
            this.nationality=null;
        }else if(nationality.trim().length()>60){
            throw new IllegalArgumentException("La longueur de la nationalite doit etre inferieur ou egal a 60");
        } else{
            this.nationality=nationality.trim();
        }
    }

    @Override
    public String toString(){
        return "ID de l'auteur: "+ id +"\n" +
                "Son nom: "+ lastName +"\n" +
                "Son prenom: "+ firstName +"\n" +
                "Sa Nationalite: "+ nationality ;
    }













}
