package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackagesNugetSymbolRegistryEdgeCgBuilder extends CgTypeBuilder<PackagesNugetSymbolRegistryEdgeCgBuilder> {

    public PackagesNugetSymbolRegistryEdgeCgBuilder() {
        super("PackagesNugetSymbolRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder node(Consumer<PackagesNugetSymbolRegistryCgBuilder> selection) {
        return $_field("node", new PackagesNugetSymbolRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder node(PackagesNugetSymbolRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder node(Consumer<PackagesNugetSymbolRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackagesNugetSymbolRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesNugetSymbolRegistryEdgeCgBuilder node(PackagesNugetSymbolRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
