package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Fields that are available when modifying a release asset link
 */
public class ReleaseAssetLinkInputCgBuilder extends CgInputBuilder<ReleaseAssetLinkInputCgBuilder> {

    public ReleaseAssetLinkInputCgBuilder() {
        super("ReleaseAssetLinkInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ReleaseAssetLinkInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("url");
        $_field("directAssetPath");
        $_field("linkType");
        return this;
    }

    /**
     * Name of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * URL of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder url(Consumer<CgInputFieldBuilder> options) {
        return $_field("url", options);
    }

    /**
     * Relative path for a direct asset link.
     */
    public ReleaseAssetLinkInputCgBuilder directAssetPath() {
        return $_field("directAssetPath");
    }

    /**
     * Relative path for a direct asset link.
     */
    public ReleaseAssetLinkInputCgBuilder directAssetPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("directAssetPath", options);
    }

    /**
     * Type of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of the asset link.
     */
    public ReleaseAssetLinkInputCgBuilder linkType(Consumer<CgInputFieldBuilder> options) {
        return $_field("linkType", options);
    }
}
