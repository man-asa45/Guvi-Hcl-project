import java.util.*;

public class AssignmentPortalUI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AssignmentService service = new AssignmentService();

        while(true) {
            System.out.println("\n--- Student Assignment Tracker ---");
            System.out.println("1. Submit Assignment");
            System.out.println("2. View All Assignments");
            System.out.println("3. Update Assignment");
            System.out.println("4. Delete Assignment");
            System.out.println("5. View Top Assignments");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Assignment ID: "); String id = sc.nextLine();
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Description: "); String desc = sc.nextLine();
                    System.out.print("Submitted By: "); String by = sc.nextLine();
                    System.out.print("Priority (1-10): "); int pr = sc.nextInt(); sc.nextLine();
                    System.out.print("Status: "); String status = sc.nextLine();
                    service.addAssignment(new Assignment(id,title,desc,by,pr,status));
                    System.out.println("Assignment Added!");
                    break;
                case 2:
                    List<Assignment> all = service.getAllAssignments();
                    all.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Assignment ID to update: "); String uid = sc.nextLine();
                    System.out.print("New Priority: "); int np = sc.nextInt(); sc.nextLine();
                    System.out.print("New Status: "); String ns = sc.nextLine();
                    service.updateAssignment(uid,np,ns);
                    System.out.println("Assignment Updated!");
                    break;
                case 4:
                    System.out.print("Assignment ID to delete: "); String did = sc.nextLine();
                    service.deleteAssignment(did);
                    System.out.println("Assignment Deleted!");
                    break;
                case 5:
                    System.out.print("How many top assignments? "); int n = sc.nextInt(); sc.nextLine();
                    List<Assignment> top = service.getTopAssignments(n);
                    top.forEach(System.out::println);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
