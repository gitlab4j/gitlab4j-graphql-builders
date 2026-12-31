package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DependencyListExportUploadRegistryEdgeCgBuilder extends CgTypeBuilder<DependencyListExportUploadRegistryEdgeCgBuilder> {

    public DependencyListExportUploadRegistryEdgeCgBuilder() {
        super("DependencyListExportUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder node(Consumer<DependencyListExportUploadRegistryCgBuilder> selection) {
        return $_field("node", new DependencyListExportUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder node(DependencyListExportUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder node(Consumer<DependencyListExportUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyListExportUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyListExportUploadRegistryEdgeCgBuilder node(DependencyListExportUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
