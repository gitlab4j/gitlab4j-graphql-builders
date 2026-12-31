package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SentryErrorEdgeCgBuilder extends CgTypeBuilder<SentryErrorEdgeCgBuilder> {

    public SentryErrorEdgeCgBuilder() {
        super("SentryErrorEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SentryErrorEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SentryErrorEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SentryErrorEdgeCgBuilder node(Consumer<SentryErrorCgBuilder> selection) {
        return $_field("node", new SentryErrorCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SentryErrorEdgeCgBuilder node(SentryErrorCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SentryErrorEdgeCgBuilder node(Consumer<SentryErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SentryErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SentryErrorEdgeCgBuilder node(SentryErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
