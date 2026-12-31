package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectWikiRepositoryRegistryEdgeCgBuilder extends CgTypeBuilder<ProjectWikiRepositoryRegistryEdgeCgBuilder> {

    public ProjectWikiRepositoryRegistryEdgeCgBuilder() {
        super("ProjectWikiRepositoryRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder node(Consumer<ProjectWikiRepositoryRegistryCgBuilder> selection) {
        return $_field("node", new ProjectWikiRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder node(ProjectWikiRepositoryRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder node(Consumer<ProjectWikiRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectWikiRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectWikiRepositoryRegistryEdgeCgBuilder node(ProjectWikiRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
