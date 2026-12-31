package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackageDependencyLinkEdgeCgBuilder extends CgTypeBuilder<PackageDependencyLinkEdgeCgBuilder> {

    public PackageDependencyLinkEdgeCgBuilder() {
        super("PackageDependencyLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageDependencyLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackageDependencyLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackageDependencyLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageDependencyLinkEdgeCgBuilder node(Consumer<PackageDependencyLinkCgBuilder> selection) {
        return $_field("node", new PackageDependencyLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageDependencyLinkEdgeCgBuilder node(PackageDependencyLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageDependencyLinkEdgeCgBuilder node(Consumer<PackageDependencyLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackageDependencyLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageDependencyLinkEdgeCgBuilder node(PackageDependencyLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
