package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the source code attached to a release in a particular format
 */
public class ReleaseSourceCgBuilder extends CgTypeBuilder<ReleaseSourceCgBuilder> {

    public ReleaseSourceCgBuilder() {
        super("ReleaseSource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseSourceCgBuilder $_addAllFields() {
        $_field("format");
        $_field("url");
        return this;
    }

    /**
     * Format of the source.
     */
    public ReleaseSourceCgBuilder format() {
        return $_field("format");
    }

    /**
     * Format of the source.
     */
    public ReleaseSourceCgBuilder format(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("format", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Download URL of the source.
     */
    public ReleaseSourceCgBuilder url() {
        return $_field("url");
    }

    /**
     * Download URL of the source.
     */
    public ReleaseSourceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
