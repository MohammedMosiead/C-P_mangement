//Contracts And Property Managements Program:
//ادارة العقود والممتلكات: 
package c.p_management;
import java.util.Scanner;



public class CP_management {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        AssetManager manager = new AssetManager();

        int choice = -1;

        while (choice != 0) {
            System.out.println("\n==== Asset Management System ====");
            System.out.println("1 - إظهار كل العهد");
            System.out.println("2 - إضافة عهدة الكترونية");
            System.out.println("3 - البحث عن عهدة");
            System.out.println("4 - حذف عهدة");
            System.out.println("5 - اجمالي العهد");
            System.out.println("0 - اغلاق");
            System.out.print("اختر من العمليات اعلاه: ");

            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    manager.viewAssets();
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Value: ");
                    double value = input.nextDouble();
                    input.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = input.nextLine();

                    System.out.print("Enter Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Warranty years: ");
                    int warranty = input.nextInt();

                    manager.addAsset(new ElectronicAsset(
                            id, name, value, dept, brand, warranty
                    ));
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    String searchId = input.nextLine();
                    Asset found = manager.searchById(searchId);

                    if (found != null) found.displayInfo();
                    else System.out.println("عذرا العهدة التي تريدها غير موجودة!");
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    String delId = input.nextLine();
                    if (manager.deleteAsset(delId))
                        System.out.println("تم الحذف بنجاح!");
                    else
                        System.out.println("العهدة التي تريد حذفها لاتوجد!");
                    break;

                case 5:
                    System.out.println("Total Assets: " + manager.getTotalAssets());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("عذرا اختيار غير موجود!!");
            }
        }

        input.close();  
    }
    
}
