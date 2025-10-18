import java.util.Scanner;

public class BigMonster extends Monster {
    private String image = "\uD83C\uDFC3";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int key) {
        if (key == 1) {
            return taskMonster();
        } else {
            System.out.println("Решите задачу:");
            int x = r.nextInt(15);
            int y = r.nextInt(10);
            int z = r.nextInt(20);
            int trueAnswer = x * y + z - x ;
            System.out.println("Реши пример: " + x + " * " + y + " + " + z + " - " + x + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил футболиста");
                return true;
            }
            System.out.println("У ТЕБЯ ОТНЯЛИ МЯЧ  ");
            return false;
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}

