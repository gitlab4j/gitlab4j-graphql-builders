package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A block of time for which a participant is on-call.
 */
public class IncidentManagementOncallShiftCgBuilder extends CgTypeBuilder<IncidentManagementOncallShiftCgBuilder> {

    public IncidentManagementOncallShiftCgBuilder() {
        super("IncidentManagementOncallShift");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallShiftCgBuilder $_addAllFields() {
        $_field("endsAt");
        $_field("startsAt");
        return this;
    }

    /**
     * End time of the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder endsAt() {
        return $_field("endsAt");
    }

    /**
     * End time of the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder endsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Participant assigned to the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder participant(Consumer<OncallParticipantTypeCgBuilder> selection) {
        return $_field("participant", new OncallParticipantTypeCgBuilder(), selection);
    }

    /**
     * Participant assigned to the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder participant(OncallParticipantTypeCgBuilder selection) {
        return $_field("participant", selection);
    }

    /**
     * Participant assigned to the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder participant(Consumer<OncallParticipantTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("participant", new OncallParticipantTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Participant assigned to the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder participant(OncallParticipantTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("participant", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start time of the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Start time of the on-call shift.
     */
    public IncidentManagementOncallShiftCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
