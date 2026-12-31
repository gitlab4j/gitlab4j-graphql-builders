package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DesignManagementActionUploadRegistryEdgeCgBuilder extends CgTypeBuilder<DesignManagementActionUploadRegistryEdgeCgBuilder> {

    public DesignManagementActionUploadRegistryEdgeCgBuilder() {
        super("DesignManagementActionUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder node(Consumer<DesignManagementActionUploadRegistryCgBuilder> selection) {
        return $_field("node", new DesignManagementActionUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder node(DesignManagementActionUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder node(Consumer<DesignManagementActionUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DesignManagementActionUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignManagementActionUploadRegistryEdgeCgBuilder node(DesignManagementActionUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
