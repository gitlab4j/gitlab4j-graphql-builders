package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobAnalyticsEdgeCgBuilder extends CgTypeBuilder<CiJobAnalyticsEdgeCgBuilder> {

    public CiJobAnalyticsEdgeCgBuilder() {
        super("CiJobAnalyticsEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobAnalyticsEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobAnalyticsEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobAnalyticsEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobAnalyticsEdgeCgBuilder node(Consumer<CiJobAnalyticsCgBuilder> selection) {
        return $_field("node", new CiJobAnalyticsCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobAnalyticsEdgeCgBuilder node(CiJobAnalyticsCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobAnalyticsEdgeCgBuilder node(Consumer<CiJobAnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobAnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobAnalyticsEdgeCgBuilder node(CiJobAnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
