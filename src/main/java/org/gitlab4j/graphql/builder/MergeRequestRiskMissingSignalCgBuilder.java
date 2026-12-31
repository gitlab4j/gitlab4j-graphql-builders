package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A signal that could not be measured for a merge request risk assessment.
 */
public class MergeRequestRiskMissingSignalCgBuilder extends CgTypeBuilder<MergeRequestRiskMissingSignalCgBuilder> {

    public MergeRequestRiskMissingSignalCgBuilder() {
        super("MergeRequestRiskMissingSignal");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestRiskMissingSignalCgBuilder $_addAllFields() {
        $_field("label");
        $_field("signal");
        return this;
    }

    /**
     * Human-readable name of the signal or claim. Null when the key matches neither a registered signal nor a risk domain.
     */
    public MergeRequestRiskMissingSignalCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable name of the signal or claim. Null when the key matches neither a registered signal nor a risk domain.
     */
    public MergeRequestRiskMissingSignalCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the signal or claim.
     */
    public MergeRequestRiskMissingSignalCgBuilder signal() {
        return $_field("signal");
    }

    /**
     * Name of the signal or claim.
     */
    public MergeRequestRiskMissingSignalCgBuilder signal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signal", new CgFieldBuilder.WithoutArgs(), options);
    }
}
