package org.csystem.language;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class VarTypeInferenceTest {

    @Test
    @DisplayName("var infers exact compile-time types (Integer, String)")
    void testLocalVariableTypeInference() {
        var number = 42;
        var text  = "CSD";

        assertInstanceOf(Integer.class, number);
        assertInstanceOf(String.class, text);
    }


    @Test
    @DisplayName("var works with generic collections and for loops")
    void testVarWithCollectionsAndLoops() {

        var list = new ArrayList<String>();

        for(var i = 0 ; i<3; i++) {
            list.add(i+".0");
        }
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("var is a contextual keyword and remains valid as an identifier")
    void testVarAsContextualKeywordIdentifier() {
        int var = 3;

        assertEquals(3, var);
    }

}
