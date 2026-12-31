package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class LfsObjectRegistryEdgeCgBuilder extends CgTypeBuilder<LfsObjectRegistryEdgeCgBuilder> {

    public LfsObjectRegistryEdgeCgBuilder() {
        super("LfsObjectRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LfsObjectRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public LfsObjectRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public LfsObjectRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LfsObjectRegistryEdgeCgBuilder node(Consumer<LfsObjectRegistryCgBuilder> selection) {
        return $_field("node", new LfsObjectRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LfsObjectRegistryEdgeCgBuilder node(LfsObjectRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public LfsObjectRegistryEdgeCgBuilder node(Consumer<LfsObjectRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new LfsObjectRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public LfsObjectRegistryEdgeCgBuilder node(LfsObjectRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
