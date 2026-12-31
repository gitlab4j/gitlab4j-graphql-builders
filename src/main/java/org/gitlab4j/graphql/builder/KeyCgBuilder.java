package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an SSH key.
 */
public class KeyCgBuilder extends CgTypeBuilder<KeyCgBuilder> {

    public KeyCgBuilder() {
        super("Key");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public KeyCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expiresAt");
        $_field("id");
        $_field("key");
        $_field("name");
        $_field("title");
        $_field("webUrl");
        return this;
    }

    /**
     * Timestamp of when the key was created.
     */
    public KeyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the key was created.
     */
    public KeyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the key expires. It's null if it never expires.
     */
    public KeyCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Timestamp of when the key expires. It's null if it never expires.
     */
    public KeyCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the key.
     */
    public KeyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the key.
     */
    public KeyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Public key of the key pair.
     */
    public KeyCgBuilder key() {
        return $_field("key");
    }

    /**
     * Public key of the key pair.
     */
    public KeyCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public KeyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public KeyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the key.
     */
    public KeyCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the key.
     */
    public KeyCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the object.
     */
    public KeyCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the object.
     */
    public KeyCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
