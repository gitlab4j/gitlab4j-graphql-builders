package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContainerRepositoryTagEdgeCgBuilder extends CgTypeBuilder<ContainerRepositoryTagEdgeCgBuilder> {

    public ContainerRepositoryTagEdgeCgBuilder() {
        super("ContainerRepositoryTagEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryTagEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRepositoryTagEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRepositoryTagEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryTagEdgeCgBuilder node(Consumer<ContainerRepositoryTagCgBuilder> selection) {
        return $_field("node", new ContainerRepositoryTagCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryTagEdgeCgBuilder node(ContainerRepositoryTagCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryTagEdgeCgBuilder node(Consumer<ContainerRepositoryTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContainerRepositoryTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRepositoryTagEdgeCgBuilder node(ContainerRepositoryTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
