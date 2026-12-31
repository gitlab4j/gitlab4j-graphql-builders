package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SecretPermissionEdgeCgBuilder extends CgTypeBuilder<SecretPermissionEdgeCgBuilder> {

    public SecretPermissionEdgeCgBuilder() {
        super("SecretPermissionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecretPermissionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SecretPermissionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SecretPermissionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecretPermissionEdgeCgBuilder node(Consumer<SecretPermissionCgBuilder> selection) {
        return $_field("node", new SecretPermissionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecretPermissionEdgeCgBuilder node(SecretPermissionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecretPermissionEdgeCgBuilder node(Consumer<SecretPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SecretPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecretPermissionEdgeCgBuilder node(SecretPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
