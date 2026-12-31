package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContributionAnalyticsContributionEdgeCgBuilder extends CgTypeBuilder<ContributionAnalyticsContributionEdgeCgBuilder> {

    public ContributionAnalyticsContributionEdgeCgBuilder() {
        super("ContributionAnalyticsContributionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder node(Consumer<ContributionAnalyticsContributionCgBuilder> selection) {
        return $_field("node", new ContributionAnalyticsContributionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder node(ContributionAnalyticsContributionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder node(Consumer<ContributionAnalyticsContributionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContributionAnalyticsContributionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContributionAnalyticsContributionEdgeCgBuilder node(ContributionAnalyticsContributionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
