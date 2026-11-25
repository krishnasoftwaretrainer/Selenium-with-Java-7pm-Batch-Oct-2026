package testngscripts;

import org.testng.annotations.Test;

public class ParallelExecution {

	@Test
    public void testCase1() {

		//System.out.println("Test Case 1: ");
        System.out.println("Test Case 1: " +
        		Thread.currentThread().threadId());
               // Thread.currentThread().getId());
    }

    @Test
    public void testCase2() {

        System.out.println("Test Case 2: " +
                Thread.currentThread().getId());
    }

    @Test
    public void testCase3() {

        System.out.println("Test Case 3: " +
                Thread.currentThread().getId());
    }
    @Test
    public void testCase4() {

        System.out.println("Test Case 4: " +
                Thread.currentThread().getId());
    }
    @Test
    public void testCase5() {

        System.out.println("Test Case 5: " +
                Thread.currentThread().getId());
    }
    @Test
    public void testCase6() {

        System.out.println("Test Case 6: " +
                Thread.currentThread().getId());
    }
    @Test
    public void testCase7() {

        System.out.println("Test Case 7: " +
                Thread.currentThread().getId());
    }
    @Test
    public void testCase8() {

        System.out.println("Test Case 8: " +
                Thread.currentThread().getId());
    }
}
