package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class BulkImportExportUploadUploadRegistryEdgeCgBuilder extends CgTypeBuilder<BulkImportExportUploadUploadRegistryEdgeCgBuilder> {

    public BulkImportExportUploadUploadRegistryEdgeCgBuilder() {
        super("BulkImportExportUploadUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder node(Consumer<BulkImportExportUploadUploadRegistryCgBuilder> selection) {
        return $_field("node", new BulkImportExportUploadUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder node(BulkImportExportUploadUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder node(Consumer<BulkImportExportUploadUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new BulkImportExportUploadUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BulkImportExportUploadUploadRegistryEdgeCgBuilder node(BulkImportExportUploadUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
