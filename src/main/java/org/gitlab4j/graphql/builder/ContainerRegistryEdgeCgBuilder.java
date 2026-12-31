package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ContainerRegistryEdgeCgBuilder extends CgTypeBuilder<ContainerRegistryEdgeCgBuilder> {

    public ContainerRegistryEdgeCgBuilder() {
        super("ContainerRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ContainerRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRegistryEdgeCgBuilder node(Consumer<ContainerRegistryCgBuilder> selection) {
        return $_field("node", new ContainerRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRegistryEdgeCgBuilder node(ContainerRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRegistryEdgeCgBuilder node(Consumer<ContainerRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ContainerRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ContainerRegistryEdgeCgBuilder node(ContainerRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
