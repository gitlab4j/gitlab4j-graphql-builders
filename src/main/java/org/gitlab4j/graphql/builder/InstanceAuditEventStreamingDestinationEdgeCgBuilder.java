package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class InstanceAuditEventStreamingDestinationEdgeCgBuilder extends CgTypeBuilder<InstanceAuditEventStreamingDestinationEdgeCgBuilder> {

    public InstanceAuditEventStreamingDestinationEdgeCgBuilder() {
        super("InstanceAuditEventStreamingDestinationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder node(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("node", new InstanceAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder node(InstanceAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder node(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new InstanceAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceAuditEventStreamingDestinationEdgeCgBuilder node(InstanceAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
