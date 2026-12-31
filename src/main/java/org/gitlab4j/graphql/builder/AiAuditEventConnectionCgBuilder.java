package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiAuditEvent.
 */
public class AiAuditEventConnectionCgBuilder extends CgTypeBuilder<AiAuditEventConnectionCgBuilder> {

    public AiAuditEventConnectionCgBuilder() {
        super("AiAuditEventConnection");
    }

    /**
     * A list of edges.
     */
    public AiAuditEventConnectionCgBuilder edges(Consumer<AiAuditEventEdgeCgBuilder> selection) {
        return $_field("edges", new AiAuditEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiAuditEventConnectionCgBuilder edges(AiAuditEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiAuditEventConnectionCgBuilder edges(Consumer<AiAuditEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiAuditEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiAuditEventConnectionCgBuilder edges(AiAuditEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiAuditEventConnectionCgBuilder nodes(Consumer<AiAuditEventCgBuilder> selection) {
        return $_field("nodes", new AiAuditEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiAuditEventConnectionCgBuilder nodes(AiAuditEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiAuditEventConnectionCgBuilder nodes(Consumer<AiAuditEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiAuditEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiAuditEventConnectionCgBuilder nodes(AiAuditEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiAuditEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiAuditEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiAuditEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiAuditEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
