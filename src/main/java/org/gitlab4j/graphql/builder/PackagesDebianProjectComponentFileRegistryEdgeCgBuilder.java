package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackagesDebianProjectComponentFileRegistryEdgeCgBuilder extends CgTypeBuilder<PackagesDebianProjectComponentFileRegistryEdgeCgBuilder> {

    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder() {
        super("PackagesDebianProjectComponentFileRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder node(Consumer<PackagesDebianProjectComponentFileRegistryCgBuilder> selection) {
        return $_field("node", new PackagesDebianProjectComponentFileRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder node(PackagesDebianProjectComponentFileRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder node(Consumer<PackagesDebianProjectComponentFileRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackagesDebianProjectComponentFileRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesDebianProjectComponentFileRegistryEdgeCgBuilder node(PackagesDebianProjectComponentFileRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
