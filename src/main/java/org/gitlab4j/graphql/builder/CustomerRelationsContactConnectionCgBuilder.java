package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomerRelationsContact.
 */
public class CustomerRelationsContactConnectionCgBuilder extends CgTypeBuilder<CustomerRelationsContactConnectionCgBuilder> {

    public CustomerRelationsContactConnectionCgBuilder() {
        super("CustomerRelationsContactConnection");
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsContactConnectionCgBuilder edges(Consumer<CustomerRelationsContactEdgeCgBuilder> selection) {
        return $_field("edges", new CustomerRelationsContactEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsContactConnectionCgBuilder edges(CustomerRelationsContactEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsContactConnectionCgBuilder edges(Consumer<CustomerRelationsContactEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomerRelationsContactEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsContactConnectionCgBuilder edges(CustomerRelationsContactEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsContactConnectionCgBuilder nodes(Consumer<CustomerRelationsContactCgBuilder> selection) {
        return $_field("nodes", new CustomerRelationsContactCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsContactConnectionCgBuilder nodes(CustomerRelationsContactCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsContactConnectionCgBuilder nodes(Consumer<CustomerRelationsContactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomerRelationsContactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsContactConnectionCgBuilder nodes(CustomerRelationsContactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsContactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsContactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsContactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsContactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
