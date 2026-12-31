package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AdminMemberRoleEdgeCgBuilder extends CgTypeBuilder<AdminMemberRoleEdgeCgBuilder> {

    public AdminMemberRoleEdgeCgBuilder() {
        super("AdminMemberRoleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AdminMemberRoleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AdminMemberRoleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AdminMemberRoleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminMemberRoleEdgeCgBuilder node(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_field("node", new AdminMemberRoleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminMemberRoleEdgeCgBuilder node(AdminMemberRoleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminMemberRoleEdgeCgBuilder node(Consumer<AdminMemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AdminMemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminMemberRoleEdgeCgBuilder node(AdminMemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
