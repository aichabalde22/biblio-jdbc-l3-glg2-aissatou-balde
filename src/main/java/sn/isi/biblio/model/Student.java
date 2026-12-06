package sn.isi.biblio.model;

public class Student {
    private int id;
    private String studentNumber;
    private String lastName;
    private String firstName;
    private String email;
    private String program;
    private Level level;

    public Student(int id, String studentNumber,String lastName, String firstName, String email, String program, Level level){
        setId(id);
        setStudentNumber(studentNumber);
        setLastName(lastName);
        setFirstName(firstName);
        setEmail(email);
        setProgram(program);
        setLevel(level);
    }

    public int getId(){
        return id;
    }
    public String getStudentNumber(){
        return studentNumber;
    }
    public String getLastName(){
        return lastName;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getEmail(){
        return email;
    }
    public String getProgram(){
        return program;
    }
    public Level getLevel(){
        return level;
    }

    public String getNomLevel(){
        if(level==null){
            return "Level nom renseigne";
        }
        return level.getNameLevel();
    }

    public void setId(int id){
        if(id<0){
            throw new IllegalArgumentException("L'identifiant ne doit pas etre negatif");
        }
        this.id=id;
    }
    public void setStudentNumber(String studentNumber){
        if(studentNumber==null || studentNumber.isBlank() || studentNumber.trim().length()>20){
            throw new IllegalArgumentException("Le numero etudiant ne doit pas etre null et ne doit pas depasser 20caracteres");
        }
        this.studentNumber=studentNumber.trim();
    }
    public void setLastName(String lastName){
        if(lastName==null || lastName.isBlank() || lastName.trim().length()>100){
            throw new IllegalArgumentException("Le nom ne doit pas etre null et ne doit pas depasser 100 caracteres");
        }
        this.lastName=lastName.trim();
    }
    public void setFirstName(String firstName){
        if(firstName==null || firstName.isBlank() || firstName.trim().length()>100){
            throw new IllegalArgumentException("Le prenom ne doit pas etre null et ne doit pas depasser 100 caracteres");
        }
        this.firstName=firstName.trim();
    }
    public void setEmail(String email){
        if(email==null || email.isBlank() || email.trim().length()>150){
            throw new IllegalArgumentException("L'email ne doit pas etre null et ne doit pas depasser 150 caracteres");
        }
        this.email=email.trim();
    }
    public void setProgram(String program){
        if(program==null || program.isBlank()){
            this.program=null;
        }else if(program.trim().length()>100){
            throw new IllegalArgumentException("La longueur du programme ne doit pas depasser 100 caracteres ");
        }else{
            this.program=program.trim();
        }
    }
    public void setLevel(Level level){
        if(level==null){
            this.level=null;
        }else{
            this.level=level;
        }
    }

    @Override
    public String toString(){
        return "ID Etudiant: "+ id + "\n"+
                "Numero Etudiant: "+ studentNumber + "\n"+
                "Nom: "+ lastName + "\n"+
                "Prenom: "+ firstName + "\n"+
                "Email: "+ email + "\n"+
                "Programme: "+ program + "\n"+
                "Level: "+ level ;
    }




















}
