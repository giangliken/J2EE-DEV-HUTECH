import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);

        String msg = """
                -------------------------------
                CHUONG TRINH QUAN LY SACH
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay doi sach
                4. Xuat thong tin
                5. Tim sach 'Lap trinh'
                6. Lay sach toi da theo gia
                7. Tim kiem theo danh sach tac gia
                0. Thoat
                Chon chuc nang: """;

        int chon = 0;
        do {
            System.out.print(msg);
            chon = x.nextInt();
            x.nextLine(); // Xu ly troi lenh sau khi nhap so

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                    System.out.println("Da them sach thanh cong!");
                }

                case 2 -> {
                    System.out.print("Nhap vao ma sach can xoa: ");
                    int bookId = x.nextInt();
                    Book find = listBook.stream()
                            .filter(p -> p.getId() == bookId)
                            .findFirst()
                            .orElse(null);

                    if (find != null) {
                        listBook.remove(find);
                        System.out.println("Da xoa sach thanh cong.");
                    } else {
                        System.out.println("Khong tim thay ma sach nay.");
                    }
                }

                case 3 -> {
                    System.out.print("Nhap vao ma sach can sua: ");
                    int bookId = x.nextInt();
                    Book find = listBook.stream()
                            .filter(p -> p.getId() == bookId)
                            .findFirst()
                            .orElse(null);

                    if (find != null) {
                        System.out.println("Nhap thong tin moi (Ma sach giu nguyen):");
                        find.input(); // Goi lai ham nhap de de thong tin cu
                        find.setId(bookId); // Dam bao ID khong bi doi neu khong muon
                        System.out.println("Cap nhat thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach.");
                    }
                }

                case 4 -> {
                    System.out.println("--- Danh sach sach ---");
                    // Su dung Method Reference [cite: 303]
                    listBook.forEach(Book::output);
                }

                case 5 -> {
                    System.out.println("--- Sach Lap Trinh ---");
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                            .toList(); // Tu Java 16 tro len
                    list5.forEach(Book::output);
                }

                case 6 -> {
                    System.out.print("Nhap so luong sach toi da (K): ");
                    int k = x.nextInt();
                    System.out.print("Nhap muc gia tran (P): ");
                    double p = x.nextDouble();

                    System.out.println("--- Ket qua loc ---");
                    listBook.stream()
                            .filter(book -> book.getPrice() <= p) // Loc theo gia
                            .limit(k)                             // Gioi han so luong (Goi y PDF)
                            .forEach(Book::output);
                }

                case 7 -> {
                    System.out.print("Nhap danh sach tac gia (ngan cach bang dau phay): ");
                    String inputAuthors = x.nextLine();
                    // Chuyen chuoi nhap vao thanh Set de tim kiem nhanh hon (Goi y PDF)
                    Set<String> authorSet = Arrays.stream(inputAuthors.split(","))
                            .map(String::trim) // Xoa khoang trang thua
                            .collect(Collectors.toSet());

                    System.out.println("--- Sach cua cac tac gia: " + authorSet + " ---");
                    listBook.stream()
                            .filter(book -> authorSet.contains(book.getAuthor()))
                            .forEach(Book::output);
                }

                case 0 -> System.out.println("Dang thoat...");
                default -> System.out.println("Vui long chon lai!");
            }
        } while (chon != 0);
    }
}
