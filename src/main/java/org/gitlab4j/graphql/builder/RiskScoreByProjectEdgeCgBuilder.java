package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class RiskScoreByProjectEdgeCgBuilder extends CgTypeBuilder<RiskScoreByProjectEdgeCgBuilder> {

    public RiskScoreByProjectEdgeCgBuilder() {
        super("RiskScoreByProjectEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RiskScoreByProjectEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public RiskScoreByProjectEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public RiskScoreByProjectEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RiskScoreByProjectEdgeCgBuilder node(Consumer<RiskScoreByProjectCgBuilder> selection) {
        return $_field("node", new RiskScoreByProjectCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RiskScoreByProjectEdgeCgBuilder node(RiskScoreByProjectCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RiskScoreByProjectEdgeCgBuilder node(Consumer<RiskScoreByProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new RiskScoreByProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RiskScoreByProjectEdgeCgBuilder node(RiskScoreByProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
