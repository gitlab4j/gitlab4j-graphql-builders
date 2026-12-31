package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AuditEventStreamingHeader.
 */
public class AuditEventStreamingHeaderConnectionCgBuilder extends CgTypeBuilder<AuditEventStreamingHeaderConnectionCgBuilder> {

    public AuditEventStreamingHeaderConnectionCgBuilder() {
        super("AuditEventStreamingHeaderConnection");
    }

    /**
     * A list of edges.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder edges(Consumer<AuditEventStreamingHeaderEdgeCgBuilder> selection) {
        return $_field("edges", new AuditEventStreamingHeaderEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder edges(AuditEventStreamingHeaderEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder edges(Consumer<AuditEventStreamingHeaderEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AuditEventStreamingHeaderEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder edges(AuditEventStreamingHeaderEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder nodes(Consumer<AuditEventStreamingHeaderCgBuilder> selection) {
        return $_field("nodes", new AuditEventStreamingHeaderCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder nodes(AuditEventStreamingHeaderCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder nodes(Consumer<AuditEventStreamingHeaderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AuditEventStreamingHeaderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder nodes(AuditEventStreamingHeaderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventStreamingHeaderConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
