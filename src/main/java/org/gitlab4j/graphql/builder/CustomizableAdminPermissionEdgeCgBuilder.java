package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomizableAdminPermissionEdgeCgBuilder extends CgTypeBuilder<CustomizableAdminPermissionEdgeCgBuilder> {

    public CustomizableAdminPermissionEdgeCgBuilder() {
        super("CustomizableAdminPermissionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableAdminPermissionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableAdminPermissionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableAdminPermissionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableAdminPermissionEdgeCgBuilder node(Consumer<CustomizableAdminPermissionCgBuilder> selection) {
        return $_field("node", new CustomizableAdminPermissionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableAdminPermissionEdgeCgBuilder node(CustomizableAdminPermissionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableAdminPermissionEdgeCgBuilder node(Consumer<CustomizableAdminPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomizableAdminPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableAdminPermissionEdgeCgBuilder node(CustomizableAdminPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
