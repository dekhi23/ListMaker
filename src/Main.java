import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<String> lines = new ArrayList<>();
    final static String MENU_PROMPT = "A - Add D - Delete I - Insert P - Print Q - Quit";
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        String cmd = " "; // one of the legal menu choices

        boolean done = false;

        do {
            //display the current list
            showList();
            //display the menu
            showMenu();

            cmd = SafeInput.getRegExString(in, "Enter choice ", "[AaDdIiPpQq]").toUpperCase();
            switch (cmd) {
                case "A":
                    System.out.println("You chose add ");
                    addItem();
                    break;
                case "D":
                    if(lines.size()==0)
                    {
                        System.out.println("the list is empty, nothing to delete");
                    }
                    else
                    {
                        int itemNum = SafeInput.getRangedInt(in, "Enter the item number to delete ", 1, lines.size());
                        itemNum--;
                        String removedItem = lines.remove(itemNum);
                        System.out.println("The item number "+ (itemNum + 1)+" has been removed");
                    }
                    System.out.println("You chose delete ");
                    break;
                case "I":
                    String item = " ";
                    if(lines.size() > 0)
                    {
                        int itemNum = SafeInput.getRangedInt(in, "Enter the location to insert [1 - " + lines.size() +"] " , 1, lines.size());
                        itemNum--;
                        item = SafeInput.getNonZeroLenString(in, "Enter the item to insert into the list ");
                        lines.add(itemNum, item);
                    }
                    else
                    {
                        item = SafeInput.getNonZeroLenString(in, "Enter the item to insert ");
                        lines.add(item);
                    }
                    System.out.println("You chose insert ");
                    break;
                case "P":
                    System.out.println("You chose print  ");
                    break;
                case "Q":
                    System.exit(0);
                    break;

            }
        } while (!done);


    }

    private static void showList()
    {
        if (lines.size() == 0)
        {
            System.out.println("The list is empty");
            return;
        } else
        {
            for (int l = 0; l < lines.size(); l++)
            {
                System.out.printf("%2d %-75s\n", l + 1, lines.get(l));
            }
            System.out.println("\n----------------");

        }

    }
    private static void showMenu()
    {
        System.out.println("------------");
        System.out.println(MENU_PROMPT);
        System.out.println("------------");
    }
    private static void addItem()
    {
        String item =  SafeInput.getNonZeroLenString(in, "Enter the item to add to the list: ");
        lines.add(item);
    }

}