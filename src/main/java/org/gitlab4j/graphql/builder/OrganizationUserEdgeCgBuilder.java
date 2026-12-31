package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class OrganizationUserEdgeCgBuilder extends CgTypeBuilder<OrganizationUserEdgeCgBuilder> {

    public OrganizationUserEdgeCgBuilder() {
        super("OrganizationUserEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationUserEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public OrganizationUserEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public OrganizationUserEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrganizationUserEdgeCgBuilder node(Consumer<OrganizationUserCgBuilder> selection) {
        return $_field("node", new OrganizationUserCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrganizationUserEdgeCgBuilder node(OrganizationUserCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrganizationUserEdgeCgBuilder node(Consumer<OrganizationUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new OrganizationUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrganizationUserEdgeCgBuilder node(OrganizationUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
