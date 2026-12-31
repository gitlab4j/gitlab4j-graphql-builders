package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiUsageEventEdgeCgBuilder extends CgTypeBuilder<AiUsageEventEdgeCgBuilder> {

    public AiUsageEventEdgeCgBuilder() {
        super("AiUsageEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiUsageEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiUsageEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiUsageEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUsageEventEdgeCgBuilder node(Consumer<AiUsageEventCgBuilder> selection) {
        return $_field("node", new AiUsageEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUsageEventEdgeCgBuilder node(AiUsageEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUsageEventEdgeCgBuilder node(Consumer<AiUsageEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiUsageEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiUsageEventEdgeCgBuilder node(AiUsageEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
