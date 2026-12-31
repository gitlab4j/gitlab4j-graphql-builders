package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContainerRepositoryEdgeCgBuilder extends CgTypeBuilder<ContainerRepositoryEdgeCgBuilder> {

    public ContainerRepositoryEdgeCgBuilder() {
        super("ContainerRepositoryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRepositoryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRepositoryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryEdgeCgBuilder node(Consumer<ContainerRepositoryCgBuilder> selection) {
        return $_field("node", new ContainerRepositoryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryEdgeCgBuilder node(ContainerRepositoryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryEdgeCgBuilder node(Consumer<ContainerRepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContainerRepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryEdgeCgBuilder node(ContainerRepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
