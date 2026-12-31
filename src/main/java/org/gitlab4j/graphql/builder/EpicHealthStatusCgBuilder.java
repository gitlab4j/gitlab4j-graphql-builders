package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Health status of child issues
 */
public class EpicHealthStatusCgBuilder extends CgTypeBuilder<EpicHealthStatusCgBuilder> {

    public EpicHealthStatusCgBuilder() {
        super("EpicHealthStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicHealthStatusCgBuilder $_addAllFields() {
        $_field("issuesAtRisk");
        $_field("issuesNeedingAttention");
        $_field("issuesOnTrack");
        return this;
    }

    /**
     * Number of issues at risk.
     */
    public EpicHealthStatusCgBuilder issuesAtRisk() {
        return $_field("issuesAtRisk");
    }

    /**
     * Number of issues at risk.
     */
    public EpicHealthStatusCgBuilder issuesAtRisk(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesAtRisk", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues that need attention.
     */
    public EpicHealthStatusCgBuilder issuesNeedingAttention() {
        return $_field("issuesNeedingAttention");
    }

    /**
     * Number of issues that need attention.
     */
    public EpicHealthStatusCgBuilder issuesNeedingAttention(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesNeedingAttention", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues on track.
     */
    public EpicHealthStatusCgBuilder issuesOnTrack() {
        return $_field("issuesOnTrack");
    }

    /**
     * Number of issues on track.
     */
    public EpicHealthStatusCgBuilder issuesOnTrack(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesOnTrack", new CgFieldBuilder.WithoutArgs(), options);
    }
}
