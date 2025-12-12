package h2;

public class H2_main {

    public static void main(String[] args) {
        
        SimpleList list = new SimpleList();

        list.append(12);
        list.append(45);
        list.append(66);
        list.append(12);
        list.append(45);
        list.append(60);

        System.out.println("Liste erstellt.");

        list.insertAfter(45, 4);
        System.out.println("4 nach 45 eingefügt.");

        Node found = list.findFirst(45);
        if (found != null) {
            System.out.println("Gefunden: " + found.value);
        }

        list.delete(45);
        System.out.println("45 gelöscht.");

        Node current = list.getFirst();
        System.out.print("Inhalt: ");
        while (current != null) {
            System.out.print(current.value + ",");
            current = current.next;
        }
//        System.out.println("Ende");
    }
}