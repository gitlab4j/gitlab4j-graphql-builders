package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomizableStandardPermissionEdgeCgBuilder extends CgTypeBuilder<CustomizableStandardPermissionEdgeCgBuilder> {

    public CustomizableStandardPermissionEdgeCgBuilder() {
        super("CustomizableStandardPermissionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableStandardPermissionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableStandardPermissionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableStandardPermissionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableStandardPermissionEdgeCgBuilder node(Consumer<CustomizableStandardPermissionCgBuilder> selection) {
        return $_field("node", new CustomizableStandardPermissionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableStandardPermissionEdgeCgBuilder node(CustomizableStandardPermissionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableStandardPermissionEdgeCgBuilder node(Consumer<CustomizableStandardPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomizableStandardPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableStandardPermissionEdgeCgBuilder node(CustomizableStandardPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
