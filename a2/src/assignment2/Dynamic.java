package assignment2;

import java.util.*;

public class Dynamic {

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
     *         This method must be implemented using an efficient bottom-up dynamic
     *         programming solution to the problem.
     */
    public static int optimalDynamic(ArrayList<Integer> specialists,
            ArrayList<Consultation> consultations) {
        return Integer.MIN_VALUE; // REMOVE THIS LINE AND IMPLEMENT THIS METHOD
    }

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
     * @return Returns an optimal specialist allocation for the given specialists and
     *         consultations. (See the assignment handout for details.)
     *         <p>
     *         The length of the returned allocation list should be equal to the number of
     *         consultations, and the ith position in the list should contain an integer
     *         denoting the specialist (either specialist
     *         consultations.get(i).specialist() or specialist
     *         consultations.get(i).specialist() +1) that the ith consultation in
     *         consultations has been allocated to, or the distinguished value "-1" if the
     *         ith consultation is not allocated to any specialist, i.e. the consultation
     *         is cancelled.
     *         <p>
     *         This method must be implemented using an efficient bottom-up dynamic
     *         programming solution to the problem.
     */
    public static ArrayList<Integer> optimalSolutionDynamic(ArrayList<Integer> specialists,
            ArrayList<Consultation> consultations) {
        return null; // REMOVE THIS LINE AND IMPLEMENT THIS METHOD
    }
}
