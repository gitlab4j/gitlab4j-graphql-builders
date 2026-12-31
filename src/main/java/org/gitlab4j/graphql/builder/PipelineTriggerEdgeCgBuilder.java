package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineTriggerEdgeCgBuilder extends CgTypeBuilder<PipelineTriggerEdgeCgBuilder> {

    public PipelineTriggerEdgeCgBuilder() {
        super("PipelineTriggerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineTriggerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineTriggerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineTriggerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineTriggerEdgeCgBuilder node(Consumer<PipelineTriggerCgBuilder> selection) {
        return $_field("node", new PipelineTriggerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineTriggerEdgeCgBuilder node(PipelineTriggerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineTriggerEdgeCgBuilder node(Consumer<PipelineTriggerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineTriggerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineTriggerEdgeCgBuilder node(PipelineTriggerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
