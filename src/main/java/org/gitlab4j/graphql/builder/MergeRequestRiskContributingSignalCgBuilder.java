package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Contribution a single signal made to a merge request risk score.
 */
public class MergeRequestRiskContributingSignalCgBuilder extends CgTypeBuilder<MergeRequestRiskContributingSignalCgBuilder> {

    public MergeRequestRiskContributingSignalCgBuilder() {
        super("MergeRequestRiskContributingSignal");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestRiskContributingSignalCgBuilder $_addAllFields() {
        $_field("contribution");
        $_field("detail");
        $_field("label");
        $_field("signal");
        return this;
    }

    /**
     * Points the signal added to the overall score.
     */
    public MergeRequestRiskContributingSignalCgBuilder contribution() {
        return $_field("contribution");
    }

    /**
     * Points the signal added to the overall score.
     */
    public MergeRequestRiskContributingSignalCgBuilder contribution(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contribution", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable explanation of the contribution.
     */
    public MergeRequestRiskContributingSignalCgBuilder detail() {
        return $_field("detail");
    }

    /**
     * Human-readable explanation of the contribution.
     */
    public MergeRequestRiskContributingSignalCgBuilder detail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the signal or claim. Null when the key matches neither a registered signal nor a risk domain.
     */
    public MergeRequestRiskContributingSignalCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable name of the signal or claim. Null when the key matches neither a registered signal nor a risk domain.
     */
    public MergeRequestRiskContributingSignalCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the signal or claim.
     */
    public MergeRequestRiskContributingSignalCgBuilder signal() {
        return $_field("signal");
    }

    /**
     * Name of the signal or claim.
     */
    public MergeRequestRiskContributingSignalCgBuilder signal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signal", new CgFieldBuilder.WithoutArgs(), options);
    }
}
