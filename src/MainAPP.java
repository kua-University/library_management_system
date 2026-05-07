import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainAPP extends Application {

    MemberDAO memberDAO = new MemberDAO();
    BookDAO bookDAO = new BookDAO();
    BorrowDAO borrowDAO = new BorrowDAO();

    @Override
    public void start(Stage stage) {

        System.out.println("Application Started");

        // ================= MEMBER SECTION =================
        Label memberLabel = new Label("MEMBERS");

        TextField memberName = new TextField();
        memberName.setPromptText("Member Name");

        Button addMember = new Button("Add Member");
        Button viewMembers = new Button("View Members");

        ListView<String> memberList = new ListView<>();

        addMember.setOnAction(e -> {
            if (!memberName.getText().isEmpty()) {
                memberDAO.addMember(memberName.getText());
                memberName.clear();
            }
        });

        viewMembers.setOnAction(e ->
            memberList.getItems().setAll(memberDAO.getMembers())
        );

        // ================= BOOK SECTION =================
        Label bookLabel = new Label("BOOKS");

        TextField bookTitle = new TextField();
        bookTitle.setPromptText("Book Title");

        TextField bookAuthor = new TextField();
        bookAuthor.setPromptText("Author");

        Button addBook = new Button("Add Book");
        Button viewBooks = new Button("View Books");

        ListView<String> bookList = new ListView<>();

        addBook.setOnAction(e -> {
            if (!bookTitle.getText().isEmpty()) {
                bookDAO.addBook(bookTitle.getText(), bookAuthor.getText());
                bookTitle.clear();
                bookAuthor.clear();
            }
        });

        viewBooks.setOnAction(e ->
            bookList.getItems().setAll(bookDAO.getBooks())
        );

        // ================= BORROW SECTION =================
        Label borrowLabel = new Label("BORROW BOOK");

        TextField memberId = new TextField();
        memberId.setPromptText("Member ID");

        TextField bookId = new TextField();
        bookId.setPromptText("Book ID");

        Button borrowBtn = new Button("Borrow Book");
        Button viewBorrowed = new Button("View Borrowed");

        ListView<String> borrowList = new ListView<>();

        borrowBtn.setOnAction(e -> {
            try {
                borrowDAO.borrowBook(
                    Integer.parseInt(memberId.getText()),
                    Integer.parseInt(bookId.getText())
                );
                memberId.clear();
                bookId.clear();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        viewBorrowed.setOnAction(e ->
            borrowList.getItems().setAll(borrowDAO.getBorrowed())
        );

        // ================= LAYOUT =================
        VBox root = new VBox(10,

            memberLabel,
            memberName, addMember, viewMembers, memberList,

            new Separator(),

            bookLabel,
            bookTitle, bookAuthor, addBook, viewBooks, bookList,

            new Separator(),

            borrowLabel,
            memberId, bookId, borrowBtn, viewBorrowed, borrowList
        );

        root.setStyle("""
            -fx-padding: 15;
            -fx-background-color: #1e1e1e;
        """);

        Scene scene = new Scene(root, 600, 750);

        stage.setTitle("student_A - Library Management System Prototype");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}