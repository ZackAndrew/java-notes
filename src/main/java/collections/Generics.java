package collections;

import java.util.ArrayList;
import java.util.List;

public class Generics {
    int count;
    String name;

    public Generics(int count, String name) {
        this.count = count;
        this.name = name;
        System.out.println(name + ":\t" + count);
    }

    @Override
    public String toString() {
        return name + ":\t" + count;
    }

    public static void main(String[] args) {
        List<Generics> list = new ArrayList<>();
        String str = "Text";

        list.add(new Generics(20, "Andrii"));
//        list.add(str);

        System.out.println(list);

        List objectList = new ArrayList();

        objectList.add("Text");
        Object s1 = objectList.get(0);
        System.out.println(s1.toString());
        System.out.println(s1.getClass());
        System.out.println(objectList.getClass());

        List list1 = new ArrayList();

        list1.add("A");
        list1.add("B");
        list1.add("C");

        for(Object s : list1){
            System.out.println(s);
        }
    }
}
