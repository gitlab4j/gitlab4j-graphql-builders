package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AppearanceUploadRegistryEdgeCgBuilder extends CgTypeBuilder<AppearanceUploadRegistryEdgeCgBuilder> {

    public AppearanceUploadRegistryEdgeCgBuilder() {
        super("AppearanceUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AppearanceUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AppearanceUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AppearanceUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AppearanceUploadRegistryEdgeCgBuilder node(Consumer<AppearanceUploadRegistryCgBuilder> selection) {
        return $_field("node", new AppearanceUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AppearanceUploadRegistryEdgeCgBuilder node(AppearanceUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AppearanceUploadRegistryEdgeCgBuilder node(Consumer<AppearanceUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AppearanceUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AppearanceUploadRegistryEdgeCgBuilder node(AppearanceUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
