package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineMessageEdgeCgBuilder extends CgTypeBuilder<PipelineMessageEdgeCgBuilder> {

    public PipelineMessageEdgeCgBuilder() {
        super("PipelineMessageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineMessageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineMessageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineMessageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineMessageEdgeCgBuilder node(Consumer<PipelineMessageCgBuilder> selection) {
        return $_field("node", new PipelineMessageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineMessageEdgeCgBuilder node(PipelineMessageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineMessageEdgeCgBuilder node(Consumer<PipelineMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineMessageEdgeCgBuilder node(PipelineMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
