package utils;

import dsa.dsa1_ca2.utils.LinkedList;
import dsa.dsa1_ca2.utils.HashTable;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;


public class HashTableTest {
    HashTable<String> nullTable, emptyTable, zeroTable, threeTable = null;

    @BeforeEach
    public void setUp(){
        emptyTable= new HashTable<>(2);
        zeroTable=new HashTable<>(0);
        threeTable=new HashTable<>(3);

        threeTable.setList(0, new LinkedList<String>().add("B").add("c"));
        threeTable.setList(1, new LinkedList<String>().add("C").add("a"));
        threeTable.setList(2, new LinkedList<String>().add("A").add("D"));
    }

    @AfterEach
    public void tearDown(){nullTable=emptyTable=zeroTable=threeTable=null;}

    @Test
    public void constructor(){
       assertNull(nullTable);
       assertNotNull(emptyTable);
       assertNotNull(zeroTable);
       assertNotNull(threeTable);

       assertEquals(2, emptyTable.getArray().length);
       assertEquals(0, zeroTable.getArray().length);
       assertEquals(3, threeTable.getArray().length);

        for (int i = 0; i < 2; i++) {
            assertEquals(0, emptyTable.getArray()[i].size());
        }

        for (int i = 0; i < 3; i++) {
            assertEquals(2, threeTable.getArray()[i].size());
        }
    }

    @Test
    public void getList(){
        assertEquals(threeTable.getArray()[0], threeTable.getList("B"));
        assertEquals(threeTable.getArray()[1], threeTable.getList("C"));
        assertEquals(threeTable.getArray()[2], threeTable.getList("A"));
        assertEquals(threeTable.getArray()[0], threeTable.getList("r"));
        assertNull(zeroTable.getList("B"));
        assertNull(threeTable.getList(null));
    }

    @Test
    public void getAll(){
        assertEquals("B, c, C, a, A, D", threeTable.getAll().toString());
        assertNull(zeroTable.getAll());
    }

    @Test
    public void setList(){
        // set with index has been tested by setup
        threeTable.setList("r", threeTable.getList("r").add("r"));
        assertEquals("B, c, r", threeTable.getList("r").toString());
        LinkedList<String> tmp = threeTable.getList(2);
        threeTable.setList(null, new LinkedList<String>().add("temp"));
        assertEquals(tmp, threeTable.getList(2));
    }

    @Test
    public void add(){
        assertEquals("X", threeTable.getList("X").get(threeTable.add("X")));
        assertEquals("X", emptyTable.getList("X").get(emptyTable.add("X")));
        assertEquals(-1, threeTable.add(null));
    }

    @Test
    public void remove(){
        assertNull(zeroTable.remove("A"));
        assertNull(threeTable.remove(null));
        assertNull(emptyTable.remove("A"));
        assertNull(threeTable.remove("N"));
        assertEquals("A", threeTable.remove("A"));
        assertEquals("D", threeTable.getList("A").toString());
    }

    @Test
    public void quickSort(){
        threeTable.quickSort(null);
        assertEquals("B, c", threeTable.getList(0).toString());
        threeTable.quickSort((a,b) -> -1*a.compareTo(b));
        assertEquals("D, A", threeTable.getList(2).toString());
    }

    @Test
    public void getAllQSorted(){
        assertEquals("B, c, C, a, A, D", threeTable.getAll().toString());
        assertNull( threeTable.getAllQSorted(null));
        assertEquals("B, c, C, a, A, D", threeTable.getAll().toString());
        assertEquals("A, B, C, D, a, c", threeTable.getAllQSorted().toString());
        assertEquals("c, a, D, C, B, A", threeTable.getAllQSorted((a,b) -> -1*a.compareTo(b)).toString());
    }

    @Test
    public void find(){
        assertEquals(-1, zeroTable.find("A"));
        assertEquals(-1, threeTable.find(null));
        assertEquals(-1, threeTable.find("X"));
        assertEquals(0, threeTable.find("B"));
        assertEquals("B", threeTable.getList("B").get(threeTable.find("B")));
        assertEquals(1, threeTable.find("D"));
        assertEquals("D", threeTable.getList("D").get(threeTable.find("D")));

    }
}
