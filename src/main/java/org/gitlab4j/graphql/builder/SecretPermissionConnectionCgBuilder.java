package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SecretPermission.
 */
public class SecretPermissionConnectionCgBuilder extends CgTypeBuilder<SecretPermissionConnectionCgBuilder> {

    public SecretPermissionConnectionCgBuilder() {
        super("SecretPermissionConnection");
    }

    /**
     * A list of edges.
     */
    public SecretPermissionConnectionCgBuilder edges(Consumer<SecretPermissionEdgeCgBuilder> selection) {
        return $_field("edges", new SecretPermissionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SecretPermissionConnectionCgBuilder edges(SecretPermissionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SecretPermissionConnectionCgBuilder edges(Consumer<SecretPermissionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SecretPermissionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SecretPermissionConnectionCgBuilder edges(SecretPermissionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SecretPermissionConnectionCgBuilder nodes(Consumer<SecretPermissionCgBuilder> selection) {
        return $_field("nodes", new SecretPermissionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SecretPermissionConnectionCgBuilder nodes(SecretPermissionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SecretPermissionConnectionCgBuilder nodes(Consumer<SecretPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SecretPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SecretPermissionConnectionCgBuilder nodes(SecretPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SecretPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SecretPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SecretPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SecretPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
