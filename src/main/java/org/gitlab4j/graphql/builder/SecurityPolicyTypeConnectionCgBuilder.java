package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SecurityPolicyType.
 */
public class SecurityPolicyTypeConnectionCgBuilder extends CgTypeBuilder<SecurityPolicyTypeConnectionCgBuilder> {

    public SecurityPolicyTypeConnectionCgBuilder() {
        super("SecurityPolicyTypeConnection");
    }

    /**
     * A list of edges.
     */
    public SecurityPolicyTypeConnectionCgBuilder edges(Consumer<SecurityPolicyTypeEdgeCgBuilder> selection) {
        return $_field("edges", new SecurityPolicyTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SecurityPolicyTypeConnectionCgBuilder edges(SecurityPolicyTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SecurityPolicyTypeConnectionCgBuilder edges(Consumer<SecurityPolicyTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SecurityPolicyTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SecurityPolicyTypeConnectionCgBuilder edges(SecurityPolicyTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SecurityPolicyTypeConnectionCgBuilder nodes(Consumer<SecurityPolicyTypeCgBuilder> selection) {
        return $_field("nodes", new SecurityPolicyTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SecurityPolicyTypeConnectionCgBuilder nodes(SecurityPolicyTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SecurityPolicyTypeConnectionCgBuilder nodes(Consumer<SecurityPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SecurityPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SecurityPolicyTypeConnectionCgBuilder nodes(SecurityPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SecurityPolicyTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SecurityPolicyTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SecurityPolicyTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SecurityPolicyTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
