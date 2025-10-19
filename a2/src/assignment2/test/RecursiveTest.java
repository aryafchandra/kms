package assignment2.test;

import assignment2.*;
import java.util.*;

import org.junit.Assert;
import org.junit.Test;

/**
 * Basic tests for the {@link Recursive} implementation class.
 * <p>
 * We will use a much more comprehensive test suite to test your code, so you should add
 * your own tests to this test suite to help you to debug your implementation.
 */
public class RecursiveTest {

    /**
     * Typical case: many specialists and consultations.
     */
    @Test
    public void handoutTestRecursive1() {
        ArrayList<Integer> specialists = new ArrayList<>();
        specialists.add(4);
        specialists.add(11);
        specialists.add(10);
        specialists.add(1);
        specialists.add(20);

        ArrayList<Consultation> consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 2, 3, 2, 0)); // (sp,t,p,d,c)
        consultations.add(new Consultation(0, 9, 10, 5, 2));
        consultations.add(new Consultation(0, 3, 5, 4, 5));
        consultations.add(new Consultation(1, 5, 7, 1, 6));
        consultations.add(new Consultation(1, 2, 3, 2, 4));
        consultations.add(new Consultation(2, 15, 10, 2, 2));
        consultations.add(new Consultation(3, 5, 2, 1, 0));

        int expectedProfit = 18;
        int actualProfit = Recursive.optimalRecursive(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

    /**
     * Base case: two specialists, one consultation: tests all combinations of options for
     * one consultation.
     */
    @Test
    public void handoutTestRecursive2() {
        ArrayList<Integer> specialists;
        ArrayList<Consultation> consultations;
        int expectedProfit;
        int actualProfit;

        // One consultation: chosen specialist is optimal
        specialists = new ArrayList<>();
        specialists.add(7);
        specialists.add(9);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 6, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = 5;
        actualProfit = Recursive.optimalRecursive(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: next specialist is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 6, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = 4;
        actualProfit = Recursive.optimalRecursive(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: compensation is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 8, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = -3;
        actualProfit = Recursive.optimalRecursive(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

}
