package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for EscalationPolicyType.
 */
public class EscalationPolicyTypeConnectionCgBuilder extends CgTypeBuilder<EscalationPolicyTypeConnectionCgBuilder> {

    public EscalationPolicyTypeConnectionCgBuilder() {
        super("EscalationPolicyTypeConnection");
    }

    /**
     * A list of edges.
     */
    public EscalationPolicyTypeConnectionCgBuilder edges(Consumer<EscalationPolicyTypeEdgeCgBuilder> selection) {
        return $_field("edges", new EscalationPolicyTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EscalationPolicyTypeConnectionCgBuilder edges(EscalationPolicyTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EscalationPolicyTypeConnectionCgBuilder edges(Consumer<EscalationPolicyTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EscalationPolicyTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EscalationPolicyTypeConnectionCgBuilder edges(EscalationPolicyTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EscalationPolicyTypeConnectionCgBuilder nodes(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("nodes", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EscalationPolicyTypeConnectionCgBuilder nodes(EscalationPolicyTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EscalationPolicyTypeConnectionCgBuilder nodes(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EscalationPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EscalationPolicyTypeConnectionCgBuilder nodes(EscalationPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EscalationPolicyTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EscalationPolicyTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EscalationPolicyTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EscalationPolicyTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
