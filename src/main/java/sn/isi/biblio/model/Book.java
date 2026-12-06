package sn.isi.biblio.model;

import java.time.LocalDate;

public class Book {
    private int id;
    private String isbn;
    private String title;
    private int publicationYear;
    private String publisher;
    private int pageCount;
    private int totalCopies;
    private int availableCopies;
    private Category category;
    private Author author;

    public Book(int id, String isbn, String title,int publicationYear, String publisher, int pageCount,int totalCopies, int availableCopies,Category category, Author author ){
        setId(id);
        setISBN(isbn);
        setTitle(title);
        setPublicationYear(publicationYear);
        setPublisher(publisher);
        setPageCount(pageCount);
        setTotalCopies(totalCopies);
        setAvailableCopies(availableCopies);
        setCategory(category);
        setAuthor(author);
    }

    public int getId(){
        return id;
    }
    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return title;
    }
    public int getPublicationYear(){
        return publicationYear;
    }
    public String getPublisher(){
        return publisher;
    }
    public int getPageCount(){
        return pageCount;
    }
    public int getTotalCopies(){
        return totalCopies;
    }
    public int getAvailableCopies(){
        return availableCopies;
    }
    public int getCategory(){
        return category.getId();
    }
    public int getAuthor(){
        return author.getId();
    }

    public void setId(int id) {
        if(id<0){
            throw new IllegalArgumentException("L'identifiant ne doit pas etre negatif");
        }
        this.id=id;
    }
    public void setISBN(String isbn){
        if(isbn==null || isbn.isBlank() || isbn.trim().length()>17){
            throw new IllegalArgumentException("Le ISBN ne doit pas etre null ni superieur a 17 carateres.");
        }
        this.isbn=isbn.trim();
    }
    public void setTitle(String title){
        if(title==null || title.isBlank() || title.trim().length()>255){
            throw new IllegalArgumentException("Le titre ne doit pas etre null ni superieur a 255 caracteres");
        }
        this.title=title;
    }
    public void setPublicationYear(int publicationYear){
        if(publicationYear> LocalDate.now().getYear()+5 || publicationYear<=0){
            throw new IllegalArgumentException("La date de publication ne doit pas etre inferieur ou egal a 0 et ne doit pas depasser l'annee en cours + 5ans");
        }
        this.publicationYear=publicationYear;
    }
    public void setPublisher(String publisher){
        if(publisher.trim().length()>150){
            throw new IllegalArgumentException("La longueur du publisher ne doit pas depasser 150 caracteres.");
        }
        this.publisher=publisher;
    }
    public void setPageCount(int pageCount){
        if(pageCount<=0){
            throw new IllegalArgumentException("Le nombre de page doit etre strictement superieur a 0");
        }
        this.pageCount=pageCount;
    }
    public void setTotalCopies(int totalCopies){
        if(totalCopies<0){
            throw new IllegalArgumentException("Le nombre total d'exemplaire doit etre superieur ou egal a 0");
        }
        this.totalCopies=totalCopies;
    }
    public void setAvailableCopies(int availableCopies){
        if(availableCopies<0 || availableCopies>totalCopies){
            throw new IllegalArgumentException("Le nombre d'exemplaire doit etre compris entre 0 et le nombre total d'exemplaire ");
        }
        this.availableCopies=availableCopies;
    }
    public void setCategory(Category category){
        if(category==null){
            throw new IllegalArgumentException("Ce Livre doit obligatoirement avoir une categorie");
        }
        this.category=category;
    }
    public void setAuthor(Author author){
        if(author==null){
            throw new IllegalArgumentException("Un Livre doit obligatoirement etre ecrit par un quelqu'un");
        }
        this.author=author;
    }

    @Override
    public String toString(){
        return "ID du libre: "+ id +"\n" +
                "Son ISBN: "+ isbn +"\n" +
                "Son titre: "+ title +"\n" +
                "Son annee de publication: "+ publicationYear +"\n" +
                "Son editeur: "+ publisher +"\n" +
                "Son nombre de page: "+ pageCount +"\n" +
                "Total d'exemplaires: "+ totalCopies +"\n" +
                "Nombre d'exemplaires disponibles: "+ availableCopies +"\n" +
                "ID de sa categorie: "+ category.getId() +"\n" +
                "ID de son auteur: "+ author.getId() ;
    }

}
