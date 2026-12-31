package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UserPermissionExportUploadUploadRegistryEdgeCgBuilder extends CgTypeBuilder<UserPermissionExportUploadUploadRegistryEdgeCgBuilder> {

    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder() {
        super("UserPermissionExportUploadUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder node(Consumer<UserPermissionExportUploadUploadRegistryCgBuilder> selection) {
        return $_field("node", new UserPermissionExportUploadUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder node(UserPermissionExportUploadUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder node(Consumer<UserPermissionExportUploadUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UserPermissionExportUploadUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserPermissionExportUploadUploadRegistryEdgeCgBuilder node(UserPermissionExportUploadUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
