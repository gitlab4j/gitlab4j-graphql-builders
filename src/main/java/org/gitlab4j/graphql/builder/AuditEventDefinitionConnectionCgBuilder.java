package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AuditEventDefinition.
 */
public class AuditEventDefinitionConnectionCgBuilder extends CgTypeBuilder<AuditEventDefinitionConnectionCgBuilder> {

    public AuditEventDefinitionConnectionCgBuilder() {
        super("AuditEventDefinitionConnection");
    }

    /**
     * A list of edges.
     */
    public AuditEventDefinitionConnectionCgBuilder edges(Consumer<AuditEventDefinitionEdgeCgBuilder> selection) {
        return $_field("edges", new AuditEventDefinitionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventDefinitionConnectionCgBuilder edges(AuditEventDefinitionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AuditEventDefinitionConnectionCgBuilder edges(Consumer<AuditEventDefinitionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AuditEventDefinitionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AuditEventDefinitionConnectionCgBuilder edges(AuditEventDefinitionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventDefinitionConnectionCgBuilder nodes(Consumer<AuditEventDefinitionCgBuilder> selection) {
        return $_field("nodes", new AuditEventDefinitionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventDefinitionConnectionCgBuilder nodes(AuditEventDefinitionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AuditEventDefinitionConnectionCgBuilder nodes(Consumer<AuditEventDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AuditEventDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AuditEventDefinitionConnectionCgBuilder nodes(AuditEventDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventDefinitionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventDefinitionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventDefinitionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AuditEventDefinitionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
