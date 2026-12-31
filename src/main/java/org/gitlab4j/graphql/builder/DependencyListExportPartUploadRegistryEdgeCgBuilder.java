package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DependencyListExportPartUploadRegistryEdgeCgBuilder extends CgTypeBuilder<DependencyListExportPartUploadRegistryEdgeCgBuilder> {

    public DependencyListExportPartUploadRegistryEdgeCgBuilder() {
        super("DependencyListExportPartUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder node(Consumer<DependencyListExportPartUploadRegistryCgBuilder> selection) {
        return $_field("node", new DependencyListExportPartUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder node(DependencyListExportPartUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder node(Consumer<DependencyListExportPartUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyListExportPartUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportPartUploadRegistryEdgeCgBuilder node(DependencyListExportPartUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
