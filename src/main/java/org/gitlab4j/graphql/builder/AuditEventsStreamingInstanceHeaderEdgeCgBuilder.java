package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AuditEventsStreamingInstanceHeaderEdgeCgBuilder extends CgTypeBuilder<AuditEventsStreamingInstanceHeaderEdgeCgBuilder> {

    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder() {
        super("AuditEventsStreamingInstanceHeaderEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder node(Consumer<AuditEventsStreamingInstanceHeaderCgBuilder> selection) {
        return $_field("node", new AuditEventsStreamingInstanceHeaderCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder node(AuditEventsStreamingInstanceHeaderCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder node(Consumer<AuditEventsStreamingInstanceHeaderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AuditEventsStreamingInstanceHeaderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventsStreamingInstanceHeaderEdgeCgBuilder node(AuditEventsStreamingInstanceHeaderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
