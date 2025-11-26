public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
        System.out.println("Přidávám prvky: 10, 20, 30");
        list.add(10);
        list.add(20);
        list.add(30);
        
        list.printList();
        
        System.out.println("Obsahuje prvek 20? " + list.contains(20));
        
        System.out.println("Odstraňuji prvek 20...");
        list.remove(20);
        
        list.printList();
        
        System.out.println("Velikost seznamu: " + list.size());
        
        System.out.println("\nPřidávám prvek 5 na začátek");
        list.addFirst(5);
        list.printList();
        
        System.out.println("Obsahuje prvek 100? " + list.contains(100));
        
        System.out.println("\nMažu celý seznam...");
        list.clear();
        list.printList();
    }
}