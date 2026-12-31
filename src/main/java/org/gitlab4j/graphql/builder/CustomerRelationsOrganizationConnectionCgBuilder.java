package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomerRelationsOrganization.
 */
public class CustomerRelationsOrganizationConnectionCgBuilder extends CgTypeBuilder<CustomerRelationsOrganizationConnectionCgBuilder> {

    public CustomerRelationsOrganizationConnectionCgBuilder() {
        super("CustomerRelationsOrganizationConnection");
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder edges(Consumer<CustomerRelationsOrganizationEdgeCgBuilder> selection) {
        return $_field("edges", new CustomerRelationsOrganizationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder edges(CustomerRelationsOrganizationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder edges(Consumer<CustomerRelationsOrganizationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomerRelationsOrganizationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder edges(CustomerRelationsOrganizationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder nodes(Consumer<CustomerRelationsOrganizationCgBuilder> selection) {
        return $_field("nodes", new CustomerRelationsOrganizationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder nodes(CustomerRelationsOrganizationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder nodes(Consumer<CustomerRelationsOrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomerRelationsOrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder nodes(CustomerRelationsOrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomerRelationsOrganizationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
