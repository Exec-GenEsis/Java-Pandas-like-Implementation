import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {
    HashTable<Integer> hashTest;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        hashTest = new HashTable<>();
        hashTest.insert("a", 1);
        hashTest.insert("b", 2);
        hashTest.insert("try again", 3);
        System.out.println(hashTest);
    }

    @org.junit.jupiter.api.Test
    void testOne(){
        hashTest.getHashIndex("a");
    }
    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.out.println(hashTest);
    }
}