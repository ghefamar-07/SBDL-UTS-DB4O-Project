package app;

import java.util.Scanner;

import qbe.QBE_Select;
import qbe.QBE_Update;
import qbe.QBE_Delete;

import nativequery.NQ_SelectWhere;
import nativequery.NQ_Range;
import nativequery.NQ_Sorting;

import soda.SODA_Select;
import soda.SODA_NOT;
import soda.SODA_AND_OR;
import soda.SODA_Sorting;

public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" E-BUSINESS DB4O APPLICATION");
            System.out.println("=================================");

            System.out.println("1. QBE SELECT");
            System.out.println("2. QBE UPDATE");
            System.out.println("3. QBE DELETE");

            System.out.println("4. Native Query SELECT");
            System.out.println("5. Native Query RANGE");
            System.out.println("6. Native Query SORTING");

            System.out.println("7. SODA SELECT");
            System.out.println("8. SODA NOT");
            System.out.println("9. SODA AND");

            System.out.println("10. SODA SORTING");

            System.out.println("0. EXIT");

            System.out.print("Choose Menu: ");

            choice = input.nextInt();

            switch(choice) {

                case 1:
                    QBE_Select.main(null);
                    break;

                case 2:
                    QBE_Update.main(null);
                    break;

                case 3:
                    QBE_Delete.main(null);
                    break;

                case 4:
                    NQ_SelectWhere.main(null);
                    break;

                case 5:
                    NQ_Range.main(null);
                    break;

                case 6:
                    NQ_Sorting.main(null);
                    break;

                case 7:
                    SODA_Select.main(null);
                    break;

                case 8:
                    SODA_NOT.main(null);
                    break;

                case 9:
                    SODA_AND_OR.main(null);
                    break;

                case 10:
                    SODA_Sorting.main(null);
                    break;

                case 0:
                    System.out.println("APPLICATION CLOSED.");
                    break;

                default:
                    System.out.println("INVALID MENU.");
            }

        } while(choice != 0);

        input.close();
    }
}