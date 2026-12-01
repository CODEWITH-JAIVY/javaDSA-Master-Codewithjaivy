package Domtac;

import java.util.HashSet;
import java.util.Set;

public class NewInstancOF {

    int x, y;

    NewInstancOF(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof NewInstancOF other))
            return false;

        return x == other.x && y == other.y;
    }

    public static void main(String[] args) {

        NewInstancOF a = new NewInstancOF(1, 2);
        NewInstancOF b = new NewInstancOF(1, 2);

        System.out.println(a == b);
        System.out.println(a.equals(b));

        Set<NewInstancOF> set = new HashSet<>();

        set.add(a);
        set.add(b);

        System.out.println(set.size());
        System.out.println();
    }
}