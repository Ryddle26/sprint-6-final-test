package main;

import java.util.Objects;

public class Pair<F, S> {
    private final F fisrt;
    private final S second;

    public Pair(F fisrt, S second) {
        this.fisrt = fisrt;
        this.second = second;
    }

    public F getFirst() {
        return fisrt;
    }

    public S getSecond() {
        return second;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair)) return false;
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(fisrt, pair.fisrt) && Objects.equals(second, pair.second);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fisrt, second);
    }
}
