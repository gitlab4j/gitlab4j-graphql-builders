package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment application link.
 */
public class CdApplicationLinkCgBuilder extends CgTypeBuilder<CdApplicationLinkCgBuilder> {

    public CdApplicationLinkCgBuilder() {
        super("CdApplicationLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("linkType");
        $_field("name");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * Application the link belongs to.
     */
    public CdApplicationLinkCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application the link belongs to.
     */
    public CdApplicationLinkCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application the link belongs to.
     */
    public CdApplicationLinkCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application the link belongs to.
     */
    public CdApplicationLinkCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the link was created.
     */
    public CdApplicationLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public CdApplicationLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the link.
     */
    public CdApplicationLinkCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the link.
     */
    public CdApplicationLinkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the link.
     */
    public CdApplicationLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of the link.
     */
    public CdApplicationLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the link.
     */
    public CdApplicationLinkCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the link.
     */
    public CdApplicationLinkCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the link was last updated.
     */
    public CdApplicationLinkCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the link was last updated.
     */
    public CdApplicationLinkCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the link.
     */
    public CdApplicationLinkCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the link.
     */
    public CdApplicationLinkCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
