import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Book> books = new ArrayList<>();

    public static void main(String[] args) {
        // Pre-populate some data for testing if needed, or leave empty.
        // books.add(new Book(1, "Lập trình Java", "Nam", 100000));

        while (true) {
            System.out.println("\n--- MENU QUẢN LÝ SÁCH ---");
            System.out.println("1. Thêm 1 cuốn sách");
            System.out.println("2. Xóa 1 cuốn sách");
            System.out.println("3. Thay đổi cuốn sách");
            System.out.println("4. Xuất thông tin tất cả các cuốn sách");
            System.out.println("5. Tìm cuốn sách có tựa đề chứa chữ “Lập trình”");
            System.out.println("6. Lấy tối đa K sách có giá <= P");
            System.out.println("7. Tìm sách theo danh sách tác giả");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    updateBook();
                    break;
                case 4:
                    printAllBooks();
                    break;
                case 5:
                    searchProgrammingBooks();
                    break;
                case 6:
                    getBooksByPriceLimit();
                    break;
                case 7:
                    searchByAuthors();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    private static void addBook() {
        System.out.println("\n-- Thêm sách mới --");
        try {
            System.out.print("Nhập Mã sách: ");
            int id = Integer.parseInt(scanner.nextLine());

            // Check if ID exists
            for (Book b : books) {
                if (b.getId() == id) {
                    System.out.println("Mã sách đã tồn tại!");
                    return;
                }
            }

            System.out.print("Nhập Tên sách: ");
            String title = scanner.nextLine();

            System.out.print("Nhập Tác giả: ");
            String author = scanner.nextLine();

            System.out.print("Nhập Đơn giá: ");
            double price = Double.parseDouble(scanner.nextLine());

            books.add(new Book(id, title, author, price));
            System.out.println("Thêm thành công!");
        } catch (NumberFormatException e) {
            System.out.println("Lỗi nhập liệu: Vui lòng nhập đúng định dạng số.");
        }
    }

    private static void deleteBook() {
        System.out.println("\n-- Xóa sách --");
        try {
            System.out.print("Nhập Mã sách cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine());

            Book toDelete = null;
            for (Book b : books) {
                if (b.getId() == id) {
                    toDelete = b;
                    break;
                }
            }

            if (toDelete != null) {
                books.remove(toDelete);
                System.out.println("Đã xóa sách có mã " + id);
            } else {
                System.out.println("Không tìm thấy sách có mã " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập mã là số nguyên.");
        }
    }

    private static void updateBook() {
        System.out.println("\n-- Cập nhật sách --");
        try {
            System.out.print("Nhập Mã sách cần sửa: ");
            int id = Integer.parseInt(scanner.nextLine());

            Book book = null;
            for (Book b : books) {
                if (b.getId() == id) {
                    book = b;
                    break;
                }
            }

            if (book != null) {
                System.out.print("Nhập Tên sách mới (Enter để giữ nguyên): ");
                String title = scanner.nextLine();
                if (!title.isEmpty())
                    book.setTitle(title);

                System.out.print("Nhập Tác giả mới (Enter để giữ nguyên): ");
                String author = scanner.nextLine();
                if (!author.isEmpty())
                    book.setAuthor(author);

                System.out.print("Nhập Đơn giá mới (Enter để giữ nguyên): ");
                String priceStr = scanner.nextLine();
                if (!priceStr.isEmpty()) {
                    book.setPrice(Double.parseDouble(priceStr));
                }

                System.out.println("Cập nhật thành công!");
            } else {
                System.out.println("Không tìm thấy sách có mã " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Lỗi nhập liệu.");
        }
    }

    private static void printAllBooks() {
        System.out.println("\n-- Danh sách sách --");
        if (books.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        System.out.printf("%-10s %-30s %-20s %-15s\n", "Mã", "Tên sách", "Tác giả", "Giá");
        for (Book b : books) {
            System.out.printf("%-10d %-30s %-20s %-15.2f\n", b.getId(), b.getTitle(), b.getAuthor(), b.getPrice());
        }
    }

    private static void searchProgrammingBooks() {
        System.out.println("\n-- Tìm sách 'Lập trình' --");
        boolean found = false;
        for (Book b : books) {
            // Không phân biệt hoa thường
            if (b.getTitle().toLowerCase().contains("lập trình")) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found)
            System.out.println("Không tìm thấy sách nào có chữ 'Lập trình'.");
    }

    private static void getBooksByPriceLimit() {
        System.out.println("\n-- Lấy K sách có giá <= P --");
        try {
            System.out.print("Nhập số lượng K: ");
            int k = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhập mức giá P: ");
            double p = Double.parseDouble(scanner.nextLine());

            int count = 0;
            System.out.println("Kết quả:");
            for (Book b : books) {
                if (count >= k)
                    break;
                if (b.getPrice() <= p) {
                    System.out.println(b);
                    count++;
                }
            }
            if (count == 0)
                System.out.println("Không có cuốn sách nào thỏa mãn.");
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số hợp lệ.");
        }
    }

    private static void searchByAuthors() {
        System.out.println("\n-- Tìm sách theo danh sách tác giả --");
        System.out.print("Nhập các tác giả (cách nhau bởi dấu phẩy): ");
        String input = scanner.nextLine();
        String[] authors = input.split(",");

        // Clean whitespace
        for (int i = 0; i < authors.length; i++) {
            authors[i] = authors[i].trim().toLowerCase();
        }

        boolean foundAny = false;
        for (Book b : books) {
            String bookAuthor = b.getAuthor().toLowerCase();
            for (String a : authors) {
                if (!a.isEmpty() && bookAuthor.contains(a)) {
                    System.out.println(b);
                    foundAny = true;
                    break; // Matched one author, move to next book
                }
            }
        }
        if (!foundAny)
            System.out.println("Không tìm thấy sách của các tác giả này.");
    }
}