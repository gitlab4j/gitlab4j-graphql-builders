package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MlCandidateMetricEdgeCgBuilder extends CgTypeBuilder<MlCandidateMetricEdgeCgBuilder> {

    public MlCandidateMetricEdgeCgBuilder() {
        super("MlCandidateMetricEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateMetricEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MlCandidateMetricEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MlCandidateMetricEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetricEdgeCgBuilder node(Consumer<MlCandidateMetricCgBuilder> selection) {
        return $_field("node", new MlCandidateMetricCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetricEdgeCgBuilder node(MlCandidateMetricCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetricEdgeCgBuilder node(Consumer<MlCandidateMetricCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MlCandidateMetricCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetricEdgeCgBuilder node(MlCandidateMetricCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
