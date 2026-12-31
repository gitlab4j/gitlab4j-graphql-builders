package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GroupAuditEventStreamingDestinationEdgeCgBuilder extends CgTypeBuilder<GroupAuditEventStreamingDestinationEdgeCgBuilder> {

    public GroupAuditEventStreamingDestinationEdgeCgBuilder() {
        super("GroupAuditEventStreamingDestinationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder node(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("node", new GroupAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder node(GroupAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder node(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GroupAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupAuditEventStreamingDestinationEdgeCgBuilder node(GroupAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
