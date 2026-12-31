package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents DAST Profile Cadence.
 */
public class DastProfileCadenceInputCgBuilder extends CgInputBuilder<DastProfileCadenceInputCgBuilder> {

    public DastProfileCadenceInputCgBuilder() {
        super("DastProfileCadenceInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DastProfileCadenceInputCgBuilder $_addAllFields() {
        $_field("unit");
        $_field("duration");
        return this;
    }

    /**
     * Unit for the duration of DAST Profile Cadence.
     */
    public DastProfileCadenceInputCgBuilder unit() {
        return $_field("unit");
    }

    /**
     * Unit for the duration of DAST Profile Cadence.
     */
    public DastProfileCadenceInputCgBuilder unit(Consumer<CgInputFieldBuilder> options) {
        return $_field("unit", options);
    }

    /**
     * Duration of the DAST Profile Cadence.
     */
    public DastProfileCadenceInputCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the DAST Profile Cadence.
     */
    public DastProfileCadenceInputCgBuilder duration(Consumer<CgInputFieldBuilder> options) {
        return $_field("duration", options);
    }
}
