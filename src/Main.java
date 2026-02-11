//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //Задача 1
    System.out.println("Задача 1");
    int size = 15;
    int[] nums = new int[size];
    int value = 0;

    for (int i =0; i < nums.length; i++){
        nums[i] = 2*i+1;
    }

    for (int i = 0; i < nums.length; i++){
        System.out.print(nums[i] + " ");
    }

    System.out.println();

    for (int i = nums.length - 1; i >= 0; i--){
        System.out.print(nums[i] + " ");
    }

    System.out.println();

    System.out.println();

    //Задача 2
    System.out.println("Задача 2");
    int start = 2;
    int end = 25;
    int firstEven = (start % 2 == 0) ? start : start + 1;
    int lastEven = (end % 2 == 0) ? end : end - 1;
    int size2 = 0;
    if (firstEven <= lastEven) {
        size2 = (lastEven - firstEven) / 2 + 1;
    }
    int[] evenNums = new int[size2];
    for (int i = 0; i < evenNums.length; i++) {
        evenNums[i] = firstEven + 2 * i;
    }
    for (int i = 0; i < evenNums.length; i++) {
        System.out.print(evenNums[i] + " ");
    }

    System.out.println();

    for (int i = 0; i < evenNums.length; i++){
        System.out.println(evenNums[i]);
    }

    System.out.println();

    //Задача 3
    System.out.println("Задача 3");
    int[] randomNums = new int[100];

    for (int i = 0; i < randomNums.length; i++){
        randomNums[i] = (int) (Math.random() * 300);
    }

    int max = randomNums[0];
    int min = randomNums[0];
    int sum = 0;

    for (int i = 1; i < randomNums.length; i++){
        if (randomNums[i] > max){
            max = randomNums[i];
        }
    }
    for (int i = 1; i < randomNums.length; i++){
        if (randomNums[i] < min){
            min = randomNums[i];
        }
    }
    for (int i = 0; i < randomNums.length; i++){
        sum = sum + randomNums[i];
    }
    double average = (double)sum / randomNums.length;

    System.out.println("Массив случайных чисел:");
    for (int i = 0; i < randomNums.length; i++) {
        System.out.print(randomNums[i] + " ");
        if ((i + 1) % 10 == 0) {
            System.out.println();
        }
    }

    System.out.println("Максимальное значение: " + max);
    System.out.println("Минимальное значение: " + min);
    System.out.println("Среднее значение: " + average);

    System.out.println();

    //Задача 4
    System.out.println("Задача 4");
    int num = 1;
    int end4 = 100;
    do {
        if (num % 5 == 0) {
            System.out.println(num);
        }
        num++;
    } while (num <= end4);

    System.out.println();

    //Задача 5
    System.out.println("Задача 5");
    int[] digits = new int[25];
    for (int i = 0; i < digits.length; i++){
        digits[i] = (int) (Math.random() * 2);
        System.out.print(digits[i] + " ");
    }
    System.out.println();
    for (int i = 0; i < digits.length; i++){
        if (digits[i] == 1){
            digits[i] = 0;
        } else {
            digits[i] = 1;
        }
        System.out.print(digits[i] + " ");
    }

    System.out.println();
    System.out.println();

    //Задача 6
    System.out.println("Задача 6");
    int size6 = 3;
    int[][] matrix = new int[size6][size6];

    for (int i = 0; i < size6; i++) {
        matrix[i][i] = 1;
        matrix[i][size6 - 1 - i] = 1;
    }


    for (int i = 0; i < size6; i++) {
        for (int j = 0; j < size6; j++) {
            System.out.print(matrix[i][j] + " ");
        }
        System.out.println();
    }

}
