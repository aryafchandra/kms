package assignment2;

/**
 * An immutable representation of a booking made by a patient for a consultation with a
 * specialist.
 * <p>
 * A consultation has the number of the specialist that the consultation is booked for; an
 * amount of time (in minutes) that the consultation will take; a payment (in dollars)
 * that will be made for completing the consultation with the booked specialist; a
 * discount (in dollars) to the booked-specialist payment that will be granted if the
 * consultation is completed with the specialist that is on duty immediately after the
 * booked specialist, instead of with the booked specialist; and an amount of money (in
 * dollars) that will be paid to the patient in compensation if the booking is not
 * completed with either the booked specialist or the specialist on duty immediately after
 * the booked specialist.
 * <p>
 * The number of the specialist that the consultation is booked for must be greater than
 * or equal to zero.
 * <p>
 * The consultation time must be greater than zero.
 * <p>
 * The payment must be greater than zero, and the discount must be less than the payment,
 * and greater than or equal to zero.
 * <p>
 * The compensation must be greater than or equal to zero.
 * <p>
 * DO NOT MODIFY THIS FILE IN ANY WAY.
 */
public class Consultation {

    /* The number of the specialist that the consultation is booked for. */
    private final int specialist;

    /* The time (in minutes) that the consultation will take. */
    private final int time;

    /*
     * The payment (in dollars) that will be received if the consultation is completed
     * with the specialist that the appointment is booked for.
     */
    private final int payment;

    /*
     * The discount (in dollars) from the payment that will be received if the
     * consultation is completed with the specialist on duty immediately after the
     * booked-specialist, instead of with the booked specialist.
     */
    private final int discount;

    /*
     * The compensation (in dollars) that will be paid to the customer if the consultation
     * is not completed with either the booked specialist or the specialist on duty
     * immediately after the booked specialist.
     */
    private final int compensation;

    /**
     * @param specialist
     *            The number of the specialist that the consultation is booked for, where
     *            specialist >= 0.
     * @param time
     *            The time (in minutes) that the consultation will take, where time > 0.
     * @param payment
     *            The payment (in dollars) that will be received if the consultation is
     *            completed with the specialist that the appointment is booked for, where
     *            payment > 0.
     * @param discount
     *            The discount (in dollars) from the payment that will be received if the
     *            consultation is completed with the specialist on duty immediately after
     *            the booked-specialist, instead of with the booked specialist, where 0 <=
     *            discount < payment.
     * @param compensation
     *            The compensation (in dollars) that will be paid to the customer if the
     *            consultation is not completed with either the booked specialist or the
     *            specialist on duty immediately after the booked specialist, where
     *            compensation >= 0.
     * Creates a new consultation booking with the given parameters.
     */
    public Consultation(int specialist, int time, int payment, int discount, int compensation) {
        if (!(specialist >= 0)) {
            throw new IllegalArgumentException(
                    "Specialist number " + specialist + " must be greater than or equal to zero.");
        }
        if (!(time > 0)) {
            throw new IllegalArgumentException("Time " + time + " must be greater than zero.");
        }
        if (!(payment > 0)) {
            throw new IllegalArgumentException(
                    "The payment " + payment + " must be greater than zero.");
        }
        if (!(0 <= discount && discount < payment)) {
            throw new IllegalArgumentException("The discount " + discount
                    + " must be greater than or equal to zero and less than the payment amount.");
        }
        if (!(compensation >= 0)) {
            throw new IllegalArgumentException(
                    "The compensation " + compensation + " must be greater than or equal to zero.");
        }
        this.specialist = specialist;
        this.time = time;
        this.payment = payment;
        this.discount = discount;
        this.compensation = compensation;
    }

    /**
     * @return Returns the number of the specialist that the consultation is booked for.
     */
    public int specialist() {
        return specialist;
    }

    /**
     * @return Returns the time (in minutes) that the consultation will take.
     */
    public int time() {
        return time;
    }

    /**
     * @return Returns the payment (in dollars) that will be received if the consultation
     *         is completed with the specialist that the appointment is booked for.
     */
    public int payment() {
        return payment;
    }

    /**
     * @return Returns the discount (in dollars) from the payment that will be received if
     *         the consultation is completed with the specialist on duty immediately after
     *         the booked-specialist, instead of with the booked specialist.
     */
    public int discount() {
        return discount;
    }

    /**
     * @return Returns the compensation (in dollars) that will be paid to the customer if
     *         the consultation is not completed with either the booked specialist or the
     *         specialist on duty immediately after the booked specialist.
     */
    public int compensation() {
        return compensation;
    }

    @Override
    public String toString() {
        return "(" + specialist + ", " + time + ", " + payment + ", " + discount + ", "
                + compensation + ")";
    }

}
