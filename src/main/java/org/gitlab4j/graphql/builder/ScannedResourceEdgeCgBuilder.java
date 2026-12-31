package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ScannedResourceEdgeCgBuilder extends CgTypeBuilder<ScannedResourceEdgeCgBuilder> {

    public ScannedResourceEdgeCgBuilder() {
        super("ScannedResourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScannedResourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ScannedResourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ScannedResourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScannedResourceEdgeCgBuilder node(Consumer<ScannedResourceCgBuilder> selection) {
        return $_field("node", new ScannedResourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScannedResourceEdgeCgBuilder node(ScannedResourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ScannedResourceEdgeCgBuilder node(Consumer<ScannedResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ScannedResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ScannedResourceEdgeCgBuilder node(ScannedResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
