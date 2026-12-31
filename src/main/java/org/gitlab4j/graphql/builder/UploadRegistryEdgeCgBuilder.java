package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UploadRegistryEdgeCgBuilder extends CgTypeBuilder<UploadRegistryEdgeCgBuilder> {

    public UploadRegistryEdgeCgBuilder() {
        super("UploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UploadRegistryEdgeCgBuilder node(Consumer<UploadRegistryCgBuilder> selection) {
        return $_field("node", new UploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UploadRegistryEdgeCgBuilder node(UploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UploadRegistryEdgeCgBuilder node(Consumer<UploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UploadRegistryEdgeCgBuilder node(UploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
