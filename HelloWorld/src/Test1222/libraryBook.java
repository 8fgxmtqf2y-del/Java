package Test1222;

public class libraryBook {

	private String title;
	private final String bookId;
	private Boolean borrowed;
	public static int booksCount = 0;

	public libraryBook(String title, String bookId) {
		super();
		this.title = title;
		this.bookId = bookId;
		this.borrowed = false;
		booksCount++;
	}

	public static int getBooksCount() {
		return booksCount;
	}

	public String getBookId() {
		return bookId;
	}

	// 租借 : false -> 才可以出借
	public void borrowBook() {
		if (borrowed) {
			System.out.println("此書已被借出");
		} else {
			System.out.println("借出成功");
			borrowed = true;
		}
	}

	// 歸還 true -> false
	public void returnBook() {
		if (borrowed) {
			System.out.println("歸還成功");
			borrowed = false;
		} else {
			System.out.println("此書尚未被借出");

		}
	}
}
