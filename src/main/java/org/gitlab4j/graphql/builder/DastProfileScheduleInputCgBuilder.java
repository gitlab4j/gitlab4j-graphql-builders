package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for DAST Profile Schedules
 */
public class DastProfileScheduleInputCgBuilder extends CgInputBuilder<DastProfileScheduleInputCgBuilder> {

    public DastProfileScheduleInputCgBuilder() {
        super("DastProfileScheduleInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DastProfileScheduleInputCgBuilder $_addAllFields() {
        $_field("active");
        $_field("startsAt");
        $_field("timezone");
        $_field("cadence");
        return this;
    }

    /**
     * Status of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder active() {
        return $_field("active");
    }

    /**
     * Status of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder active(Consumer<CgInputFieldBuilder> options) {
        return $_field("active", options);
    }

    /**
     * Start time of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Start time of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder startsAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("startsAt", options);
    }

    /**
     * Time Zone for the Start time of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder timezone() {
        return $_field("timezone");
    }

    /**
     * Time Zone for the Start time of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder timezone(Consumer<CgInputFieldBuilder> options) {
        return $_field("timezone", options);
    }

    /**
     * Cadence of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder cadence() {
        return $_field("cadence");
    }

    /**
     * Cadence of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder cadence(Consumer<DastProfileCadenceInputCgBuilder> selection) {
        return $_field("cadence", new DastProfileCadenceInputCgBuilder(), selection);
    }

    /**
     * Cadence of a Dast Profile Schedule.
     */
    public DastProfileScheduleInputCgBuilder cadence(Consumer<DastProfileCadenceInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("cadence", new DastProfileCadenceInputCgBuilder(), selection, options);
    }
}
