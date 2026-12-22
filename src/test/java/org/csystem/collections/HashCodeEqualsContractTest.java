package org.csystem.collections;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HashCodeEqualsContractTest {


    @Test
    void testBrokenStudent(){
        Set<BrokenStudent> studentSet = new HashSet<>();
        studentSet.add(new BrokenStudent(1, "Hüseyin"));
        studentSet.add(new BrokenStudent(1, "Hüseyin"));
        assertEquals(2, studentSet.size());
    }

    @Test
    void testValidStudent(){
        Set<ValidStudent> studentSet = new HashSet<>();
        studentSet.add(new ValidStudent(1, "Hüseyin"));
        studentSet.add(new ValidStudent(1, "Hüseyin"));
        assertEquals(1, studentSet.size());
    }
}

class BrokenStudent {
    int id;
    String name;

    public BrokenStudent(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BrokenStudent that = (BrokenStudent) o;
        return id == that.id && Objects.equals(name, that.name);
    }
}


class ValidStudent {
    int id;
    String name;

    public ValidStudent(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ValidStudent that = (ValidStudent) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
