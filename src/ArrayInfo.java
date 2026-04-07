import java.util.Arrays;

public class ArrayInfo {

    private int[] numbers;
    private int min;
    private int max;
    private int sum;

    public ArrayInfo(int[] numbers){
        this.numbers = numbers;
        this.min = Arrays.stream(numbers).min().getAsInt();
        this.max = Arrays.stream(numbers).max().getAsInt();
        this.sum = Arrays.stream(numbers).sum();
    }

    public int getMin(){
        return this.min;
    }
    public int getMax(){
        return this.max;
    }
    public int getSum(){
        return this.sum;
    }
    public String toString(){
        return  "Массив: " + Arrays.toString(this.numbers) +
                " максимум: " + this.max +
                " минимум: " + this.min +
                " сумма значений: " + this.sum;
    }
}
