package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an asset link associated with a release
 */
public class ReleaseAssetLinkCgBuilder extends CgTypeBuilder<ReleaseAssetLinkCgBuilder> {

    public ReleaseAssetLinkCgBuilder() {
        super("ReleaseAssetLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseAssetLinkCgBuilder $_addAllFields() {
        $_field("directAssetPath");
        $_field("directAssetUrl");
        $_field("id");
        $_field("linkType");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Relative path for the direct asset link.
     */
    public ReleaseAssetLinkCgBuilder directAssetPath() {
        return $_field("directAssetPath");
    }

    /**
     * Relative path for the direct asset link.
     */
    public ReleaseAssetLinkCgBuilder directAssetPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("directAssetPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Direct asset URL of the link.
     */
    public ReleaseAssetLinkCgBuilder directAssetUrl() {
        return $_field("directAssetUrl");
    }

    /**
     * Direct asset URL of the link.
     */
    public ReleaseAssetLinkCgBuilder directAssetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("directAssetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the link.
     */
    public ReleaseAssetLinkCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the link.
     */
    public ReleaseAssetLinkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the link: `other`, `runbook`, `image`, `package`; defaults to `other`.
     */
    public ReleaseAssetLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of the link: `other`, `runbook`, `image`, `package`; defaults to `other`.
     */
    public ReleaseAssetLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the link.
     */
    public ReleaseAssetLinkCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the link.
     */
    public ReleaseAssetLinkCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the link.
     */
    public ReleaseAssetLinkCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the link.
     */
    public ReleaseAssetLinkCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
