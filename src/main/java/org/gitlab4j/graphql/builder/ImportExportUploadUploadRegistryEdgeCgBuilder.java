package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ImportExportUploadUploadRegistryEdgeCgBuilder extends CgTypeBuilder<ImportExportUploadUploadRegistryEdgeCgBuilder> {

    public ImportExportUploadUploadRegistryEdgeCgBuilder() {
        super("ImportExportUploadUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder node(Consumer<ImportExportUploadUploadRegistryCgBuilder> selection) {
        return $_field("node", new ImportExportUploadUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder node(ImportExportUploadUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder node(Consumer<ImportExportUploadUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ImportExportUploadUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ImportExportUploadUploadRegistryEdgeCgBuilder node(ImportExportUploadUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
