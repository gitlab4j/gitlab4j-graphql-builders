package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ExternalAuditEventDestination.
 */
public class ExternalAuditEventDestinationConnectionCgBuilder extends CgTypeBuilder<ExternalAuditEventDestinationConnectionCgBuilder> {

    public ExternalAuditEventDestinationConnectionCgBuilder() {
        super("ExternalAuditEventDestinationConnection");
    }

    /**
     * A list of edges.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder edges(Consumer<ExternalAuditEventDestinationEdgeCgBuilder> selection) {
        return $_field("edges", new ExternalAuditEventDestinationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder edges(ExternalAuditEventDestinationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder edges(Consumer<ExternalAuditEventDestinationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ExternalAuditEventDestinationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder edges(ExternalAuditEventDestinationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder nodes(Consumer<ExternalAuditEventDestinationCgBuilder> selection) {
        return $_field("nodes", new ExternalAuditEventDestinationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder nodes(ExternalAuditEventDestinationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder nodes(Consumer<ExternalAuditEventDestinationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ExternalAuditEventDestinationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder nodes(ExternalAuditEventDestinationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ExternalAuditEventDestinationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
