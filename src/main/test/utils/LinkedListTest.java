package utils;

import dsa.dsa1_ca2.utils.LinkedList;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTest {
    LinkedList<String> emptyList;
    LinkedList<String> oneList;
    LinkedList<String> twoList;
    LinkedList<String> fiveList;

    @BeforeEach
    public void setUp(){
        emptyList = new LinkedList<String>();
        assertEquals(0, emptyList.size());
        assertNull(emptyList.getFirst());
        assertNull(emptyList.getLast());

        oneList = new LinkedList<String>().add("head");
        assertEquals(1, oneList.size());
        assertEquals("head", oneList.getFirst());
        assertSame(oneList.getFirst(), oneList.getLast());

        twoList = new LinkedList<String>().add("head").add("tail");
        assertEquals(2, twoList.size());
        assertEquals("head", twoList.getFirst());
        assertEquals("tail", twoList.getLast());

        fiveList = new LinkedList<String>().add("head").add("1").add("2").add("3").add("tail");
        assertEquals(5, fiveList.size());
        assertEquals("head", fiveList.getFirst());
        assertEquals("tail", fiveList.getLast());
    }

    @AfterEach
    public void tearDown(){
        emptyList=oneList=twoList=fiveList=null;
    }

    @Test
    public void addIndex() {
//    add(index, item)
//    check add invalid index -> -1
        assertEquals(-1, oneList.add(1, "invalid index"));
//    check add to empty list -> 1 and list head & tail = new item
        assertEquals(1, emptyList.add(0, "head"));
        assertEquals("head", emptyList.getFirst());
        assertEquals("head", emptyList.getLast());
//    check add to end -> list size & tail is new item
        assertEquals(3, twoList.add(1, "new tail"));
        assertEquals("new tail", twoList.getLast());
//    check add to start -> list size & head is new item
        assertEquals(2, oneList.add(0, "new head"));
        assertEquals("new head", oneList.getFirst());
//    check add to random middle index -> list size & item at that position is new item
        assertEquals(6, fiveList.add(2, "new item"));
        assertEquals("new item", fiveList.get(2));
    }

    @Test
    public void addItem() {
//    add(item)
//    check add to empty list -> list with 1 item, head = tail = new item
        assertEquals(1, emptyList.add("head").size());
        assertEquals("head", emptyList.getFirst());
        assertEquals("head", emptyList.getLast());
//    check add to non-empty list -> list with new item added to end & tail is new item
        assertEquals(3, twoList.add("new tail").size());
        assertEquals("tail", twoList.get(1));
        assertEquals("new tail", twoList.getLast());
    }

    @Test
    public void addList() {
//    add(list)
//    check add list to empty list -> returns added list
        assertEquals(2, emptyList.add(twoList).size());
        assertEquals("head", emptyList.getFirst());
        assertEquals("tail", emptyList.getLast());
//    check add empty list to empty list -> empty list
        emptyList = new LinkedList<>();
        assertEquals(0, emptyList.size());
        assertEquals(0, emptyList.add(emptyList).size());
//    check add list to list -> 2nd list added to end of 1st list
        assertEquals(3, oneList.add(twoList).size());
        assertEquals("head", oneList.getFirst());
        assertEquals("head", oneList.get(1));
        assertEquals("tail", oneList.getLast());
    }

    @Test
    public void prependTest(){
//    prepend(item)
//    check add to empty list -> 1 & head=tail=new item
        assertEquals(1, emptyList.prepend("new"));
        assertEquals("new", emptyList.getFirst());
        assertEquals("new", emptyList.getLast());
//    check add to non-empty list  -> size + head=new item
        assertEquals(6, fiveList.prepend("new head"));
        assertEquals("new head", fiveList.getFirst());
    }

    @Test
    public void deleteIndex(){
//    delete(index)
//    delete from empty list -> null
        assertNull(emptyList.delete(0));
//    delete from single item list -> item & head=tail=null
        assertEquals("head", oneList.delete(0));
        assertNull(oneList.getFirst());
        assertNull(oneList.getLast());
        assertEquals(0, oneList.size());
//    delete head -> head item & 2nd item is new head
        assertEquals("head", twoList.delete(0));
        assertEquals("tail", twoList.getFirst());
        assertEquals(1, twoList.size());
//    delete tail -> tail item & 2nd last item is new tail
        assertEquals("tail", fiveList.delete(4));
        assertEquals("3", fiveList.getLast());
        assertEquals(4, fiveList.size());
//    delete node before tail -> 2nd last item & tail item is the same as before
        assertEquals("2", fiveList.delete(2));
        assertEquals("3", fiveList.getLast());
        assertEquals(3, fiveList.size());
//    delete middle node -> item & rest of list not orphaned
        assertEquals(5, fiveList.add("new1").add("new2").size());
        assertEquals("3", fiveList.delete(2));
        assertEquals(4, fiveList.size());
        assertEquals("new2", fiveList.getLast());
        assertEquals("new1", fiveList.get(2));
    }

    @Test
    public void deleteItem() {
//    delete(item)
//    delete from empty list -> null
        assertNull(emptyList.delete(""));
//    delete item not in list -> null
        assertNull(twoList.delete("meow"));
//    delete from single item list -> item & head=tail=null
        assertEquals("head", oneList.delete("head"));
        assertEquals(0, oneList.size());
        assertNull(oneList.getFirst());
        assertNull(oneList.getLast());
//    delete head -> head item & 2nd item is new head
        assertEquals("head", twoList.delete("head"));
        assertEquals(1, twoList.size());
        assertEquals("tail",twoList.getFirst());
//    delete tail -> tail item & 2nd last item is new tail
        assertEquals("tail", fiveList.delete("tail"));
        assertEquals(4, fiveList.size());
        assertEquals("3", fiveList.getLast());
//    delete node before tail -> 2nd last item & tail item is the same as before
        assertEquals("2", fiveList.delete("2"));
        assertEquals(3, fiveList.size());
        assertEquals("3", fiveList.getLast());
//    delete middle node -> item & rest of list not orphaned
        assertEquals(5, fiveList.add("new1").add("new2").size());
        assertEquals("3", fiveList.delete("3"));
        assertEquals(4, fiveList.size());
        assertEquals("new1", fiveList.get(2));
    }

    @Test
    public void replaceTest() {
//    replace(index, item)
//    replace item in empty list -> null
        try {
            assertNull(emptyList.replace(0, "test"));
        } catch(NullPointerException e){
            assert(true);
        }
//    replace invalid index -> null
        assertNull(oneList.replace(1,"test"));
//    replace head -> head data & new item is head data
        assertEquals("head", oneList.replace(0, "test"));
        assertEquals("test", oneList.getFirst());
//    replace tail -> tail data & new item is tail data
        assertEquals("tail", twoList.replace(1, "test"));
        assertEquals("test", twoList.getLast());
//    replace random middle node -> node data & node data is new node data
        assertEquals("2", fiveList.replace(2, "test"));
        assertEquals("test", fiveList.get(2));
    }

    @Test
    public void popTest() {
//    pop
//    pop from empty list -> null
        assertNull(emptyList.pop());
//    pop from single item list -> item & head=tail=null (ie list now empty)
        assertEquals("head", oneList.pop());
        assertNull(oneList.getFirst());
        assertNull(oneList.getLast());
        assertEquals(0, oneList.size());
//    pop from 2 item list -> tail & head is now also tail
        assertEquals("tail", twoList.pop());
        assertEquals("head", twoList.getFirst());
        assertEquals("head", twoList.getLast());
        assertEquals(1, twoList.size());
//    pop from 3+ item list -> tail & 2nd last item is tail
        assertEquals("tail", fiveList.pop());
        assertEquals("3", fiveList.getLast());
        assertEquals(4, fiveList.size());
    }

    @Test
    public void shiftTest() {
//    shift
//    shift from empty list -> null
        assertNull(emptyList.shift());
//    shift from single item list -> head & list now empty -- head=tail=null
        assertEquals("head", oneList.shift());
        assertNull(oneList.getFirst());
        assertNull(oneList.getLast());
        assertEquals(0, oneList.size());
//    shift from 2item list -> head & tail is now also head
        assertEquals("head", twoList.shift());
        assertEquals("tail", twoList.getFirst());
        assertEquals("tail", twoList.getLast());
        assertEquals(1, twoList.size());
//    shift from 3+ item list -> head and 2nd item is now head
        assertEquals("head", fiveList.shift());
        assertEquals("1", fiveList.getFirst());
        assertEquals(4, fiveList.size());
    }

    @Test
    public void getIndex() {
//    get(index)
//    get from empty -> null
        assertNull(emptyList.get(0));
//    get invalid index -> null
        assertNull(oneList.get(1));
//    get head -> head
        assertEquals("head", fiveList.get(0));
//    get tail -> tail
        assertEquals("tail", fiveList.get(4));
//    get random middle -> node data @ index
        assertEquals("2", fiveList.get(2));
    }

    @Test
    public void findItem() {
//    find(item)
//    find in empty list -> -1
        assertEquals(-1, emptyList.find(""));
//    find head -> 0
        assertEquals(0, fiveList.find("head"));
//    find tail -> size-1
        assertEquals(4, fiveList.find("tail"));
//    find random middle -> index of item
        assertEquals(2, fiveList.find("2"));
//    find item not in list -> -1
        assertEquals(-1, fiveList.find("not in list"));
    }

    @Test
    public void quickSort(){
        assertEquals("head, 1, 2, 3, tail", fiveList.toString());
        assertEquals("tail, head, 3, 2, 1", fiveList.quickSort((a,b) -> -1*a.compareTo(b), 0, 4).toString());
        assertEquals("1, 2, 3, head, tail", fiveList.quickSort(0, 4).toString());
    }

    @Test
    public void binarySearch(){
        assertEquals("head, 1, 2, 3, tail", fiveList.toString());
        assertEquals("tail, head, 3, 2, 1", fiveList.quickSort((a,b) -> -1*a.compareTo(b), 0, 4).toString());
        assertEquals(0, fiveList.binarySearch((a,b) -> -1*a.compareTo(b), "tail"));
        assertEquals(2, fiveList.binarySearch((a,b) -> -1*a.compareTo(b), "3"));
        assertEquals(1, fiveList.binarySearch((a,b) -> -1*a.compareTo(b),"head"));
        assertEquals(3, fiveList.binarySearch((a,b) -> -1*a.compareTo(b),"2"));
        assertEquals(4, fiveList.binarySearch((a,b) -> -1*a.compareTo(b),"1"));
        assertEquals(-3, fiveList.binarySearch((a,b) -> -1*a.compareTo(b), "4"));
        // REQUIRES TESTING FOR COMPARATORS THAT ARE NOT JUST DESCENDING ORDER
        // may just need to overload binary search w/ a (Comparator<T> c, T item, boolean desc) version & leave the default assuming ascending
        // because if sorting & searching on something other than the default property, sign of compareTo may be meaningless

        assertEquals("1, 2, 3, head, tail", fiveList.quickSort(0, 4).toString());
        assertEquals(0, fiveList.binarySearch("1"));
        assertEquals(-1, fiveList.binarySearch("0"));
        assertEquals(-5, fiveList.binarySearch("music"));
    }

    @Test
    public void toStringTest(){
        assertEquals("", emptyList.toString());
        assertEquals("head", oneList.toString());
        assertEquals("head, tail", twoList.toString());
        assertEquals("head, 1, 2, 3, tail", fiveList.toString());
    }
}
