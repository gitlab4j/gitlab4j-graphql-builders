package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder extends CgTypeBuilder<ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder> {

    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder() {
        super("ProjectImportExportRelationExportUploadUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder node(Consumer<ProjectImportExportRelationExportUploadUploadRegistryCgBuilder> selection) {
        return $_field("node", new ProjectImportExportRelationExportUploadUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder node(ProjectImportExportRelationExportUploadUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder node(Consumer<ProjectImportExportRelationExportUploadUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectImportExportRelationExportUploadUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectImportExportRelationExportUploadUploadRegistryEdgeCgBuilder node(ProjectImportExportRelationExportUploadUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
