package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectSecretsPermissionEdgeCgBuilder extends CgTypeBuilder<ProjectSecretsPermissionEdgeCgBuilder> {

    public ProjectSecretsPermissionEdgeCgBuilder() {
        super("ProjectSecretsPermissionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecretsPermissionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectSecretsPermissionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectSecretsPermissionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSecretsPermissionEdgeCgBuilder node(Consumer<ProjectSecretsPermissionCgBuilder> selection) {
        return $_field("node", new ProjectSecretsPermissionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSecretsPermissionEdgeCgBuilder node(ProjectSecretsPermissionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSecretsPermissionEdgeCgBuilder node(Consumer<ProjectSecretsPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectSecretsPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectSecretsPermissionEdgeCgBuilder node(ProjectSecretsPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
