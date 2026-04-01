//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//System.out.println("Задача 1");
    int[] numbers = new int[]{1, 2, 3,};
    System.out.println(numbers[1]);
    double[] weights = {1.57, 7.654, 9.986};
    System.out.println(weights[2]);
    String[] fruts = new String[]{"apple", "banana", "orang", "lemon"};
    System.out.println(fruts[0]);
//System.out.println("Задача 2");
    for (int i = 0; i < numbers.length - 1; i++) {
        System.out.print(numbers[i] + ", ");
    }
    System.out.print(numbers[numbers.length - 1]);
    System.out.println();
    for (int i = 0; i < weights.length - 1; i++) {
        System.out.print(weights[i] + " , ");
    }
    System.out.print(weights[weights.length - 1]);
    System.out.println();
    for (int i = 0; i < fruts.length - 1; i++) {
        System.out.print(fruts[i] + " , ");
    }
    System.out.print(fruts[fruts.length - 1]);
    System.out.println();
    //System.out.println("Задача 3");
    for (int i = numbers.length-1; i > 0; i--) {
        System.out.print(numbers[i] + " , ");
    }
    System.out.print(numbers[0]);
    System.out.println();
    for (int i = weights.length - 1; i > 0; i --){
        System.out.print(weights[i] + " , ");
    }
    System.out.print(weights[0]);
    System.out.println();
    for (int i = fruts.length - 1; i > 0; i --) {
        System.out.print(fruts[i] + " , ");
    }
    System.out.print(fruts[0]);
    System.out.println();
    //System.out.println("Задача 4");
    int [] arr = {1, 2, 3};
    for(int i = 0; i < arr.length; i ++) {
        if (arr [i] %2 != 0) {
            arr[i] += 1;
        }
        }
    System.out.println(Arrays.toString(arr));
    }











