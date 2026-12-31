package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectRepositoryRegistryEdgeCgBuilder extends CgTypeBuilder<ProjectRepositoryRegistryEdgeCgBuilder> {

    public ProjectRepositoryRegistryEdgeCgBuilder() {
        super("ProjectRepositoryRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder node(Consumer<ProjectRepositoryRegistryCgBuilder> selection) {
        return $_field("node", new ProjectRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder node(ProjectRepositoryRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder node(Consumer<ProjectRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectRepositoryRegistryEdgeCgBuilder node(ProjectRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
