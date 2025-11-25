public class Practice {
    public static void main(String[] args) {

for(int index = 1; index <= 6; index ++) {
    for(int space = 1; space <= index; space ++) {
        System.out.print(" ");
    }
    for(int star = index; star <= 6; star ++) {
        System.out.print("*");
    }
    System.out.println();
}


    }
}
