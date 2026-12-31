package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GroupAuditEventStreamingDestination.
 */
public class GroupAuditEventStreamingDestinationConnectionCgBuilder extends CgTypeBuilder<GroupAuditEventStreamingDestinationConnectionCgBuilder> {

    public GroupAuditEventStreamingDestinationConnectionCgBuilder() {
        super("GroupAuditEventStreamingDestinationConnection");
    }

    /**
     * A list of edges.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder edges(Consumer<GroupAuditEventStreamingDestinationEdgeCgBuilder> selection) {
        return $_field("edges", new GroupAuditEventStreamingDestinationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder edges(GroupAuditEventStreamingDestinationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder edges(Consumer<GroupAuditEventStreamingDestinationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GroupAuditEventStreamingDestinationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder edges(GroupAuditEventStreamingDestinationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder nodes(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("nodes", new GroupAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder nodes(GroupAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder nodes(Consumer<GroupAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GroupAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder nodes(GroupAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupAuditEventStreamingDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
