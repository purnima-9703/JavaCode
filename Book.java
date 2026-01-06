Class Books{
  String title;
String author;
  int isbn;
  Static totalBooks=0;
  public void borrowBook(string title,string author,int isbn){
  this.title=title;
    this.author=author;
    this.isbn=isbn;
    System.out.println("Book is issued at :"+isbn);
    totalBooks+=1;
  }
  public void returnBook(int isbn){
    if(this.isbn==isbn){
    System.out.println("Book is returned successfully");
    }
  else{
    System.out.println("This is not the same book that was issued");
}
  static void getTotalBooks(){
    System.out.println("Total books in library are:"+totalBooks);
  }
}
public class Book{
  public static void main (String[]args){
    Books obj=new Books();
    obj.borrowBook("Hindi","RamDash",10234);
    obj.returnBook(10234);
    Books.getTotalBooks();
  }}
  
