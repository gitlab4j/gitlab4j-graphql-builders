package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AuditEventsStreamingInstanceHeader.
 */
public class AuditEventsStreamingInstanceHeaderConnectionCgBuilder extends CgTypeBuilder<AuditEventsStreamingInstanceHeaderConnectionCgBuilder> {

    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder() {
        super("AuditEventsStreamingInstanceHeaderConnection");
    }

    /**
     * A list of edges.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder edges(Consumer<AuditEventsStreamingInstanceHeaderEdgeCgBuilder> selection) {
        return $_field("edges", new AuditEventsStreamingInstanceHeaderEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder edges(AuditEventsStreamingInstanceHeaderEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder edges(Consumer<AuditEventsStreamingInstanceHeaderEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AuditEventsStreamingInstanceHeaderEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder edges(AuditEventsStreamingInstanceHeaderEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder nodes(Consumer<AuditEventsStreamingInstanceHeaderCgBuilder> selection) {
        return $_field("nodes", new AuditEventsStreamingInstanceHeaderCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder nodes(AuditEventsStreamingInstanceHeaderCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder nodes(Consumer<AuditEventsStreamingInstanceHeaderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AuditEventsStreamingInstanceHeaderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder nodes(AuditEventsStreamingInstanceHeaderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventsStreamingInstanceHeaderConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
