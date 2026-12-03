package models;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.*; //Added
import org.junit.jupiter.api.Test;

import sudoku.model.models.SudokuField;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.List;

public class SudokuFieldTest {

    @Test
    void testCompareTo() {
        SudokuField field1 = new SudokuField(1);
        SudokuField field2 = new SudokuField(2);
        SudokuField field3 = new SudokuField(3);

        assertDoesNotThrow(() -> {
            assertTrue(field1.compareTo(field2) < 0);
            assertTrue(field2.compareTo(field3) < 0);
            assertTrue(field1.compareTo(field3) < 0);
        });

        assertDoesNotThrow(() -> {
            assertTrue(field2.compareTo(field1) > 0);
            assertTrue(field3.compareTo(field2) > 0);
            assertTrue(field3.compareTo(field1) > 0);
        });
    }

    //My test!!
    @Test
    void removedListenerDoesNotRecieveUpdates() {
        SudokuField field = new SudokuField(1);

        List<PropertyChangeEvent> events = new ArrayList<>();

        PropertyChangeListener listener = events::add;

        field.addPropertyChangeListener(listener);

        field.setValue(2);

        assertEquals(1, events.size());

        //Now remove it

        field.removePropertyChangeListener(listener);

        field.setValue(3);

        assertEquals(1, events.size());

    }


}
