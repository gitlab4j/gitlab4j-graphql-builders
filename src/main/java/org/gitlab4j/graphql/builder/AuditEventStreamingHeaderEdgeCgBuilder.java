package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AuditEventStreamingHeaderEdgeCgBuilder extends CgTypeBuilder<AuditEventStreamingHeaderEdgeCgBuilder> {

    public AuditEventStreamingHeaderEdgeCgBuilder() {
        super("AuditEventStreamingHeaderEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder node(Consumer<AuditEventStreamingHeaderCgBuilder> selection) {
        return $_field("node", new AuditEventStreamingHeaderCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder node(AuditEventStreamingHeaderCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder node(Consumer<AuditEventStreamingHeaderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AuditEventStreamingHeaderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AuditEventStreamingHeaderEdgeCgBuilder node(AuditEventStreamingHeaderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
