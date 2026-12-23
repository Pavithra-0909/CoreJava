package corejava.oop.encapsulation;

import java.util.Scanner;

public class BooksOverdue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CalculateOverdue overdue = new CalculateOverdue();

        // Taking five inputs
        int bookId = sc.nextInt();
        int overDueDays = sc.nextInt();
        int days2 = sc.nextInt();
        int dummy = sc.nextInt();
        int days3 = sc.nextInt();


        overdue.setbookId(bookId);
        overdue.setoverDueDays(overDueDays);


        System.out.println(overdue.fineByDays(days2));

        System.out.println(overdue.fixedFine());

        System.out.println(overdue.fineByDaysPlusFixed(days3));

        System.out.println(overdue.getbookId());

        System.out.println(overdue.getoverDueDays());

        sc.close();
    }
}
