package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * The rotation length of the on-call rotation
 */
public class OncallRotationLengthInputTypeCgBuilder extends CgInputBuilder<OncallRotationLengthInputTypeCgBuilder> {

    public OncallRotationLengthInputTypeCgBuilder() {
        super("OncallRotationLengthInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public OncallRotationLengthInputTypeCgBuilder $_addAllFields() {
        $_field("length");
        $_field("unit");
        return this;
    }

    /**
     * Rotation length of the on-call rotation. Must be at most one year: 8760 hours, 365 days, or 52 weeks.
     */
    public OncallRotationLengthInputTypeCgBuilder length() {
        return $_field("length");
    }

    /**
     * Rotation length of the on-call rotation. Must be at most one year: 8760 hours, 365 days, or 52 weeks.
     */
    public OncallRotationLengthInputTypeCgBuilder length(Consumer<CgInputFieldBuilder> options) {
        return $_field("length", options);
    }

    /**
     * Unit of the rotation length of the on-call rotation.
     */
    public OncallRotationLengthInputTypeCgBuilder unit() {
        return $_field("unit");
    }

    /**
     * Unit of the rotation length of the on-call rotation.
     */
    public OncallRotationLengthInputTypeCgBuilder unit(Consumer<CgInputFieldBuilder> options) {
        return $_field("unit", options);
    }
}
