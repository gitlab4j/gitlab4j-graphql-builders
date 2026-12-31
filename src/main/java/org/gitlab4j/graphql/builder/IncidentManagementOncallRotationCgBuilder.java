package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an incident management on-call rotation
 */
public class IncidentManagementOncallRotationCgBuilder extends CgTypeBuilder<IncidentManagementOncallRotationCgBuilder> {

    public IncidentManagementOncallRotationCgBuilder() {
        super("IncidentManagementOncallRotation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallRotationCgBuilder $_addAllFields() {
        $_field("endsAt");
        $_field("id");
        $_field("length");
        $_field("lengthUnit");
        $_field("name");
        $_field("startsAt");
        return this;
    }

    /**
     * Active period for the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder activePeriod(Consumer<OncallRotationActivePeriodTypeCgBuilder> selection) {
        return $_field("activePeriod", new OncallRotationActivePeriodTypeCgBuilder(), selection);
    }

    /**
     * Active period for the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder activePeriod(OncallRotationActivePeriodTypeCgBuilder selection) {
        return $_field("activePeriod", selection);
    }

    /**
     * Active period for the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder activePeriod(Consumer<OncallRotationActivePeriodTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activePeriod", new OncallRotationActivePeriodTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Active period for the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder activePeriod(OncallRotationActivePeriodTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activePeriod", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End date and time of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder endsAt() {
        return $_field("endsAt");
    }

    /**
     * End date and time of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder endsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Length of the on-call schedule, in the units specified by lengthUnit.
     */
    public IncidentManagementOncallRotationCgBuilder length() {
        return $_field("length");
    }

    /**
     * Length of the on-call schedule, in the units specified by lengthUnit.
     */
    public IncidentManagementOncallRotationCgBuilder length(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("length", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unit of the on-call rotation length.
     */
    public IncidentManagementOncallRotationCgBuilder lengthUnit() {
        return $_field("lengthUnit");
    }

    /**
     * Unit of the on-call rotation length.
     */
    public IncidentManagementOncallRotationCgBuilder lengthUnit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lengthUnit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Participants of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder participants(Consumer<OncallParticipantTypeConnectionCgBuilder> selection) {
        return $_field("participants", new OncallParticipantTypeConnectionCgBuilder(), selection);
    }

    /**
     * Participants of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder participants(OncallParticipantTypeConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * Participants of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder participants(Consumer<OncallParticipantTypeConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new OncallParticipantTypeConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * Participants of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder participants(OncallParticipantTypeConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * Blocks of time for which a participant is on-call within a given time frame. Time frame cannot exceed one month.
     */
    public IncidentManagementOncallRotationCgBuilder shifts(Consumer<IncidentManagementOncallShiftConnectionCgBuilder> selection) {
        return $_field("shifts", new IncidentManagementOncallShiftConnectionCgBuilder(), selection);
    }

    /**
     * Blocks of time for which a participant is on-call within a given time frame. Time frame cannot exceed one month.
     */
    public IncidentManagementOncallRotationCgBuilder shifts(IncidentManagementOncallShiftConnectionCgBuilder selection) {
        return $_field("shifts", selection);
    }

    /**
     * Blocks of time for which a participant is on-call within a given time frame. Time frame cannot exceed one month.
     */
    public IncidentManagementOncallRotationCgBuilder shifts(Consumer<IncidentManagementOncallShiftConnectionCgBuilder> selection, Consumer<ShiftsArgs> options) {
        return $_field("shifts", new IncidentManagementOncallShiftConnectionCgBuilder(), selection, new ShiftsArgs(), options);
    }

    /**
     * Blocks of time for which a participant is on-call within a given time frame. Time frame cannot exceed one month.
     */
    public IncidentManagementOncallRotationCgBuilder shifts(IncidentManagementOncallShiftConnectionCgBuilder selection, Consumer<ShiftsArgs> options) {
        return $_field("shifts", selection, new ShiftsArgs(), options);
    }

    /**
     * Start date of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Start date of the on-call rotation.
     */
    public IncidentManagementOncallRotationCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>participants</code>. The required ones are always parameters of the method.
     */
    public static class ParticipantsArgs extends CgFieldBuilder<ParticipantsArgs> {

        public ParticipantsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>shifts</code>. The required ones are always parameters of the method.
     */
    public static class ShiftsArgs extends CgFieldBuilder<ShiftsArgs> {

        public ShiftsArgs $_addAllArgs() {
            $_arg("startTime");
            $_arg("endTime");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Start of timeframe to include shifts for.
         */
        public ShiftsArgs startTime() {
            return $_arg("startTime");
        }

        /**
         * Start of timeframe to include shifts for.
         */
        public ShiftsArgs startTime(Consumer<CgArgBuilder> options) {
            return $_arg("startTime", options);
        }

        /**
         * End of timeframe to include shifts for. Cannot exceed one month after start.
         */
        public ShiftsArgs endTime() {
            return $_arg("endTime");
        }

        /**
         * End of timeframe to include shifts for. Cannot exceed one month after start.
         */
        public ShiftsArgs endTime(Consumer<CgArgBuilder> options) {
            return $_arg("endTime", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ShiftsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ShiftsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ShiftsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ShiftsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ShiftsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ShiftsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ShiftsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ShiftsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
