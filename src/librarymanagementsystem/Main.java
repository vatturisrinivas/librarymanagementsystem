package librarymanagementsystem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("start using our app!");
		Scanner sc = new Scanner(System.in);

		Service service = new ServiceImpl();
		
		boolean flag=true;
		
		while(flag) {
			System.out.println("1.Create book");
			System.out.println("2.Update book");
			System.out.println("3.Delete book");
			System.out.println("4.Find book by ID");
			System.out.println("5.display All books");
			System.out.println("6.EXIT");
			System.out.println("Choose any service btw(1-6)");
			int choice = sc.nextInt();
			
			switch (choice) {
			case 1: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String aothor = sc.nextLine();
				System.out.println("enter price");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();
				
				Book book=new  Book(bookId, name, aothor, price, year);
				service.createBook(book);
				break;

			}
			case 2: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String aothor = sc.nextLine();
				System.out.println("enter price");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();
				
				service.updateBook(bookId, name, aothor, price, year);
               break;
			}
			case 3: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				service.deleteBook(bookId);
				break;
			}
			case 4: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				service.FindBookById(bookId);
				break;
			}
			case 5:{
				service.FindAllBooks();
				break;
			}
			case 6 :{
				System.out.println("Thanks for coming visit again");
				flag=false;
				break;
			}
			default:
				System.out.println("Invalid choice choose again");
                break;
			}
		}
	}

}
