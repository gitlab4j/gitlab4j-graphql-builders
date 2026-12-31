package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectTopicUploadRegistryEdgeCgBuilder extends CgTypeBuilder<ProjectTopicUploadRegistryEdgeCgBuilder> {

    public ProjectTopicUploadRegistryEdgeCgBuilder() {
        super("ProjectTopicUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder node(Consumer<ProjectTopicUploadRegistryCgBuilder> selection) {
        return $_field("node", new ProjectTopicUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder node(ProjectTopicUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder node(Consumer<ProjectTopicUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectTopicUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectTopicUploadRegistryEdgeCgBuilder node(ProjectTopicUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
