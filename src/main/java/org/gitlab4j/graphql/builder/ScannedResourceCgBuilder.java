package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a resource scanned by a security scan
 */
public class ScannedResourceCgBuilder extends CgTypeBuilder<ScannedResourceCgBuilder> {

    public ScannedResourceCgBuilder() {
        super("ScannedResource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScannedResourceCgBuilder $_addAllFields() {
        $_field("requestMethod");
        $_field("url");
        return this;
    }

    /**
     * HTTP request method used to access the URL.
     */
    public ScannedResourceCgBuilder requestMethod() {
        return $_field("requestMethod");
    }

    /**
     * HTTP request method used to access the URL.
     */
    public ScannedResourceCgBuilder requestMethod(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestMethod", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL scanned by the scanner.
     */
    public ScannedResourceCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL scanned by the scanner.
     */
    public ScannedResourceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
