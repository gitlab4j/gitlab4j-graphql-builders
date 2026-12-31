package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Coverage statistics requirements.
 */
public class RequirementCoverageCgBuilder extends CgTypeBuilder<RequirementCoverageCgBuilder> {

    public RequirementCoverageCgBuilder() {
        super("RequirementCoverage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RequirementCoverageCgBuilder $_addAllFields() {
        $_field("failed");
        $_field("passed");
        $_field("pending");
        return this;
    }

    /**
     * Count of failed requirements.
     */
    public RequirementCoverageCgBuilder failed() {
        return $_field("failed");
    }

    /**
     * Count of failed requirements.
     */
    public RequirementCoverageCgBuilder failed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of passed requirements.
     */
    public RequirementCoverageCgBuilder passed() {
        return $_field("passed");
    }

    /**
     * Count of passed requirements.
     */
    public RequirementCoverageCgBuilder passed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("passed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of pending requirements.
     */
    public RequirementCoverageCgBuilder pending() {
        return $_field("pending");
    }

    /**
     * Count of pending requirements.
     */
    public RequirementCoverageCgBuilder pending(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pending", new CgFieldBuilder.WithoutArgs(), options);
    }
}
