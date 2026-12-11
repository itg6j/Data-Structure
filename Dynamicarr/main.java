static void main() {
Dynamicarr list = new Dynamicarr(); // capacity 4
list.add(10);
list.add(20);
list.add(30);
list.add(40);
list.print(); // 10 20 30 40 (capacity 4: full)
list.add(50); // full -> resize to 8, then add
list.print(); // 10 20 30 40 50 (capacity 8)
list.add(1, 15); // insert 15 at index 1 (shifting)
list.print(); // 10 15 20 30 40 50
System.out.println("get(2) = " + list.get(2)); // 20
list.set(0, 5);
list.print(); // 5 15 20 30 40 50
System.out.println("remove(1) = " + list.remove(1)); // 15
list.print(); // 5 20 30 40 50
}
