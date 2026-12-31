package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance control coverage statistics across all requirements.
 */
public class RequirementControlCoverageCgBuilder extends CgTypeBuilder<RequirementControlCoverageCgBuilder> {

    public RequirementControlCoverageCgBuilder() {
        super("RequirementControlCoverage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RequirementControlCoverageCgBuilder $_addAllFields() {
        $_field("failed");
        $_field("passed");
        $_field("pending");
        return this;
    }

    /**
     * Number of controls that failed compliance checks.
     */
    public RequirementControlCoverageCgBuilder failed() {
        return $_field("failed");
    }

    /**
     * Number of controls that failed compliance checks.
     */
    public RequirementControlCoverageCgBuilder failed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of controls that passed compliance checks.
     */
    public RequirementControlCoverageCgBuilder passed() {
        return $_field("passed");
    }

    /**
     * Number of controls that passed compliance checks.
     */
    public RequirementControlCoverageCgBuilder passed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("passed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of controls pending evaluation.
     */
    public RequirementControlCoverageCgBuilder pending() {
        return $_field("pending");
    }

    /**
     * Number of controls pending evaluation.
     */
    public RequirementControlCoverageCgBuilder pending(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pending", new CgFieldBuilder.WithoutArgs(), options);
    }
}
