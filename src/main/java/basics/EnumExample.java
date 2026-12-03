package basics;

public enum EnumExample {
    LIKE(1),
    DISLIKE(2),
    COMMENT(3),
    REPOST(4);

    int number;

    EnumExample(int number) {
        this.number = number;
    }

    public static void main(String[] args) {
        EnumExample example = EnumExample.LIKE;

        switch (example.number) {
            case 1:
                System.out.println(example);
                break;
            default:
                System.out.println("sad");
        }

        for (EnumExample example2 : EnumExample.values()) {
            System.out.println(example2);
            System.out.println(example2.number);
        }
    }
}
