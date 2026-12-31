package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Progress of standards adherence checks
 */
public class StandardsAdherenceChecksStatusCgBuilder extends CgTypeBuilder<StandardsAdherenceChecksStatusCgBuilder> {

    public StandardsAdherenceChecksStatusCgBuilder() {
        super("StandardsAdherenceChecksStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StandardsAdherenceChecksStatusCgBuilder $_addAllFields() {
        $_field("checksCompleted");
        $_field("startedAt");
        $_field("totalChecks");
        return this;
    }

    /**
     * Number of adherence checks successfully completed.
     */
    public StandardsAdherenceChecksStatusCgBuilder checksCompleted() {
        return $_field("checksCompleted");
    }

    /**
     * Number of adherence checks successfully completed.
     */
    public StandardsAdherenceChecksStatusCgBuilder checksCompleted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checksCompleted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UTC timestamp when the adherence checks scan was started.
     */
    public StandardsAdherenceChecksStatusCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * UTC timestamp when the adherence checks scan was started.
     */
    public StandardsAdherenceChecksStatusCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of adherence checks multiplied by the number of projects in the group.
     */
    public StandardsAdherenceChecksStatusCgBuilder totalChecks() {
        return $_field("totalChecks");
    }

    /**
     * Number of adherence checks multiplied by the number of projects in the group.
     */
    public StandardsAdherenceChecksStatusCgBuilder totalChecks(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalChecks", new CgFieldBuilder.WithoutArgs(), options);
    }
}
