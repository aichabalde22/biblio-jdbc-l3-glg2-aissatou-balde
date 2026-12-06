package sn.isi.biblio.model;

import java.time.LocalDate;

public class Loan {
    private int id;
    private Student student;
    private Book book;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int penalty=0;

    public Loan(int id, Student student,Book book,LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, int penalty){
        setId(id);
        setStudent(student);
        setBook(book);
        setLoanDate(loanDate);
        setDueDate(dueDate);
        setReturnDate(returnDate);
        setPenalty(penalty);
    }


}
