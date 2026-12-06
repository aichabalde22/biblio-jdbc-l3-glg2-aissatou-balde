package sn.isi.biblio.model;

public enum Level {
    L1,
    L2,
    L3,
    M1,
    M2;

    public String nomLevel;

    public String getNameLevel(){
        if(nomLevel.equals("L1")){
            return "Licence 1";
        }else if(nomLevel.equals("L2")){
            return "Licence 2";
        }else if(nomLevel.equals("L3")){
            return "Licence 3";
        }else if(nomLevel.equals("M1")){
            return "Master 1";
        }else if(nomLevel.equals("M2")){
            return "Master 2";
        }else{
            return nomLevel;
        }
    }

}
