package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Active period time range for on-call rotation
 */
public class OncallRotationActivePeriodInputTypeCgBuilder extends CgInputBuilder<OncallRotationActivePeriodInputTypeCgBuilder> {

    public OncallRotationActivePeriodInputTypeCgBuilder() {
        super("OncallRotationActivePeriodInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public OncallRotationActivePeriodInputTypeCgBuilder $_addAllFields() {
        $_field("startTime");
        $_field("endTime");
        return this;
    }

    /**
     * Start of the rotation active period in 24 hour format. For example, "18:30".
     */
    public OncallRotationActivePeriodInputTypeCgBuilder startTime() {
        return $_field("startTime");
    }

    /**
     * Start of the rotation active period in 24 hour format. For example, "18:30".
     */
    public OncallRotationActivePeriodInputTypeCgBuilder startTime(Consumer<CgInputFieldBuilder> options) {
        return $_field("startTime", options);
    }

    /**
     * End of the rotation active period in 24 hour format. For example, "18:30".
     */
    public OncallRotationActivePeriodInputTypeCgBuilder endTime() {
        return $_field("endTime");
    }

    /**
     * End of the rotation active period in 24 hour format. For example, "18:30".
     */
    public OncallRotationActivePeriodInputTypeCgBuilder endTime(Consumer<CgInputFieldBuilder> options) {
        return $_field("endTime", options);
    }
}
