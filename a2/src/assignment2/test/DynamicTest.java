package assignment2.test;

import assignment2.*;
import java.util.*;

import org.junit.Assert;
import org.junit.Test;

/**
 * Basic tests for the {@link Dynamic} implementation class.
 * <p>
 * We will use a much more comprehensive test suite to test your code, so you should add
 * your own tests to this test suite to help you to debug your implementation.
 */
public class DynamicTest {

    /**
     * Typical case: many specialists and consultations.
     */
    @Test
    public void handoutTestDynamic1() {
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
        int actualProfit = Dynamic.optimalDynamic(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

    /**
     * Base case: two specialists, one consultation: tests all combinations of options for
     * one consultation.
     */
    @Test
    public void handoutTestDynamic2() {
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
        actualProfit = Dynamic.optimalDynamic(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: next specialist is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 6, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = 4;
        actualProfit = Dynamic.optimalDynamic(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: compensation is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 8, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = -3;
        actualProfit = Dynamic.optimalDynamic(specialists, consultations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

    /**
     * Typical case: many specialists and consultations.
     */
    @Test
    public void handoutTestSolutionDynamic1() {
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
        ArrayList<Integer> allocations = Dynamic.optimalSolutionDynamic(
                new ArrayList<>(specialists), new ArrayList<>(consultations));
        Assert.assertTrue(validAllocation(specialists, consultations, allocations));
        int actualProfit = getAllocationProfit(consultations, allocations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

    /**
     * Base case: two specialists, one consultation: tests all combinations of options for
     * one consultation.
     */
    @Test
    public void handoutTestSolutionDynamic2() {
        ArrayList<Integer> specialists;
        ArrayList<Consultation> consultations;
        int expectedProfit;
        int actualProfit;
        ArrayList<Integer> actualAllocations;

        // One consultation: chosen specialist is optimal
        specialists = new ArrayList<>();
        specialists.add(7);
        specialists.add(9);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 6, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = 5;
        actualAllocations = Dynamic.optimalSolutionDynamic(new ArrayList<>(specialists),
                new ArrayList<>(consultations));
        Assert.assertTrue(validAllocation(specialists, consultations, actualAllocations));
        actualProfit = getAllocationProfit(consultations, actualAllocations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: next specialist is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 6, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = 4;
        actualAllocations = Dynamic.optimalSolutionDynamic(new ArrayList<>(specialists),
                new ArrayList<>(consultations));
        Assert.assertTrue(validAllocation(specialists, consultations, actualAllocations));
        actualProfit = getAllocationProfit(consultations, actualAllocations);
        Assert.assertEquals(expectedProfit, actualProfit);

        // One consultation: compensation is optimal
        specialists = new ArrayList<>();
        specialists.add(5);
        specialists.add(7);
        consultations = new ArrayList<>();
        consultations.add(new Consultation(0, 8, 5, 1, 3)); // (sp,t,p,d,c)
        expectedProfit = -3;
        actualAllocations = Dynamic.optimalSolutionDynamic(new ArrayList<>(specialists),
                new ArrayList<>(consultations));
        Assert.assertTrue(validAllocation(specialists, consultations, actualAllocations));
        actualProfit = getAllocationProfit(consultations, actualAllocations);
        Assert.assertEquals(expectedProfit, actualProfit);
    }

    /*--------Helper methods------------*/

    /**
     * @return Returns true if the allocations are valid for the given specialists and
     *         consultations, and false otherwise.
     */
    private boolean validAllocation(ArrayList<Integer> specialists,
            ArrayList<Consultation> consultations, ArrayList<Integer> allocations) {
        // Check that there is exactly one allocation for each consultation.
        if (allocations == null || allocations.contains(null)
                || allocations.size() != consultations.size()) {
            return false;
        }
        /*
         * The total consultation time allocated to each specialist. (Initially 0 for each
         * specialist.)
         */
        ArrayList<Integer> specialistUsage = new ArrayList<>();
        for (int i = 0; i < specialists.size(); i++) {
            specialistUsage.add(0);
        }
        /*
         * Allocate consultations to specialists based on given allocation, and check that
         * each consultation is allocated either to its booked specialist, the next
         * specialist on duty, or none.
         */
        for (int i = 0; i < consultations.size(); i++) {
            Consultation consult = consultations.get(i);
            int allocation = allocations.get(i);
            if (allocation == consult.specialist() || allocation == (consult.specialist() + 1)) {
                specialistUsage.set(allocation, specialistUsage.get(allocation) + consult.time());
            } else if (allocation != -1) {
                // consultation must be allocated to its booked specialist, the next, or
                // none
                return false;
            }
        }
        /*
         * Check that the total consultation time allocated to each specialist, does not
         * exceed the time that the specialist is available for consultations.
         */
        for (int i = 0; i < specialists.size(); i++) {
            if (specialistUsage.get(i) > specialists.get(i)) {
                return false;
            }
        }
        return true;
    }

    /**
     * @return Returns the profit of the given allocations.
     */
    private int getAllocationProfit(ArrayList<Consultation> consultations,
            ArrayList<Integer> allocations) {
        int profit = 0;
        for (int i = 0; i < consultations.size(); i++) {
            Consultation consult = consultations.get(i);
            int allocation = allocations.get(i);
            if (allocation == consult.specialist()) {
                profit = profit + consult.payment();
            } else if (allocation == (consult.specialist() + 1)) {
                profit = profit + (consult.payment() - consult.discount());
            } else if (allocation == -1) {
                profit = profit - consult.compensation();
            }
        }
        return profit;
    }

}
