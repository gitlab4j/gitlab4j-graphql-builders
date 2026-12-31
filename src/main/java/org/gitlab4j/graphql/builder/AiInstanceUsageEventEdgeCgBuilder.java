package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiInstanceUsageEventEdgeCgBuilder extends CgTypeBuilder<AiInstanceUsageEventEdgeCgBuilder> {

    public AiInstanceUsageEventEdgeCgBuilder() {
        super("AiInstanceUsageEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiInstanceUsageEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiInstanceUsageEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiInstanceUsageEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiInstanceUsageEventEdgeCgBuilder node(Consumer<AiInstanceUsageEventCgBuilder> selection) {
        return $_field("node", new AiInstanceUsageEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiInstanceUsageEventEdgeCgBuilder node(AiInstanceUsageEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiInstanceUsageEventEdgeCgBuilder node(Consumer<AiInstanceUsageEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiInstanceUsageEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiInstanceUsageEventEdgeCgBuilder node(AiInstanceUsageEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
