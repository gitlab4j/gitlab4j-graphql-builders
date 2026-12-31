package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackageFileRegistryEdgeCgBuilder extends CgTypeBuilder<PackageFileRegistryEdgeCgBuilder> {

    public PackageFileRegistryEdgeCgBuilder() {
        super("PackageFileRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageFileRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackageFileRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackageFileRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageFileRegistryEdgeCgBuilder node(Consumer<PackageFileRegistryCgBuilder> selection) {
        return $_field("node", new PackageFileRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageFileRegistryEdgeCgBuilder node(PackageFileRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageFileRegistryEdgeCgBuilder node(Consumer<PackageFileRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackageFileRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackageFileRegistryEdgeCgBuilder node(PackageFileRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
