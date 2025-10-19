package assignment2;

import java.util.*;

public class Recursive {

    /**
     * @param specialists
     *            A list of the number of minutes that each of the m = specialists.size()
     *            specialists will be available, in the order that the specialists will be
     *            available. For i from 0 to specialists.size()-1, inclusive,
     *            specialists.get(i) is the number of minutes that ith specialist will be
     *            available for consultations. The amount of time that each specialist
     *            will be available for consultations is greater than zero.
     * @param consultations
     *            A list describing each of the bookings made for patient consultations.
     *            <p>
     *            For each of the n = consultations.size() consultations, each
     *            consultation is booked for a specialist numbered from 0 to
     *            specialists.size()-2, inclusive. (This means that there is always a
     *            specialist that is scheduled immediately after the specialist that the
     *            consultation is booked for.)
     *            <p>
     *            The consultations are ordered in non-decreasing order of the specialist
     *            that each consultation is booked for, i.e. for any i in 0, 1, ...,
     *            consultations.size()-2, consultations.get(i).specialist() <=
     *            consultations.get(i+1).specialist(). Additionally, there is at least one
     *            consultation, i.e. consultations.size() > 0.
     * @return Returns the profit of an optimal specialist allocation for the given
     *         specialists and consultations. (See the assignment handout for details.)
     *         <p>
     *         This method must be implemented using a naive recursive programming
     *         solution that identifies the optimal substructure of the problem. It is
     *         expected to have an exponential running time.
     *         <p>
     *         (It is anticipated that you will need to introduce a new private helper
     *         method in the implementation of this solution.)
     */
    public static int optimalRecursive(ArrayList<Integer> specialists,
            ArrayList<Consultation> consultations) {
        return Integer.MIN_VALUE; // REMOVE THIS LINE AND IMPLEMENT THIS METHOD
    }

    /*
     * NOTE: For Q1(a), you need to work out (i) how to characterise a sub-problem, (for
     * that you might need some more parameters than just those that define the overall
     * problem that you are trying to solve), and (ii) how to specify big problems in
     * terms of those smaller sub-problems.
     * 
     * It is true that to define a sub-problem you might need more parameters than just
     * those that define the overall problem that you are trying to solve.
     * 
     * You cannot add more parameters to the optimalRecursive method (above), however, you
     * can implement an additional private helper method in this class, that you can then
     * use to implement method optimalRecursive.
     */

}
