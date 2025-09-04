package main.sealed;

import java.util.Objects;

public record AllowedInt(Integer value) implements AllowedSortedType {

    @Override
    public int compareTo(AllowedSortedType o) {
        if (o instanceof AllowedInt(Integer value1)) {
            return this.value.compareTo(value1);
        }
        throw new IllegalArgumentException("Incompatible type: " + o.getClass());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AllowedInt(Integer value1))) return false;
        return Objects.equals(value, value1);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
