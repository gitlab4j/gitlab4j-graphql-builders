package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MavenRegistryEdgeCgBuilder extends CgTypeBuilder<MavenRegistryEdgeCgBuilder> {

    public MavenRegistryEdgeCgBuilder() {
        super("MavenRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenRegistryEdgeCgBuilder node(Consumer<MavenRegistryCgBuilder> selection) {
        return $_field("node", new MavenRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenRegistryEdgeCgBuilder node(MavenRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenRegistryEdgeCgBuilder node(Consumer<MavenRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MavenRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenRegistryEdgeCgBuilder node(MavenRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
