package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for InstanceAuditEventStreamingDestination.
 */
public class InstanceAuditEventStreamingDestinationConnectionCgBuilder extends CgTypeBuilder<InstanceAuditEventStreamingDestinationConnectionCgBuilder> {

    public InstanceAuditEventStreamingDestinationConnectionCgBuilder() {
        super("InstanceAuditEventStreamingDestinationConnection");
    }

    /**
     * A list of edges.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder edges(Consumer<InstanceAuditEventStreamingDestinationEdgeCgBuilder> selection) {
        return $_field("edges", new InstanceAuditEventStreamingDestinationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder edges(InstanceAuditEventStreamingDestinationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder edges(Consumer<InstanceAuditEventStreamingDestinationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new InstanceAuditEventStreamingDestinationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder edges(InstanceAuditEventStreamingDestinationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder nodes(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection) {
        return $_field("nodes", new InstanceAuditEventStreamingDestinationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder nodes(InstanceAuditEventStreamingDestinationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder nodes(Consumer<InstanceAuditEventStreamingDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new InstanceAuditEventStreamingDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder nodes(InstanceAuditEventStreamingDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAuditEventStreamingDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
