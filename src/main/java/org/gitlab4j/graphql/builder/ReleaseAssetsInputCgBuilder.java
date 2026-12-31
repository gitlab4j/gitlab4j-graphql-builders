package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Fields that are available when modifying release assets
 */
public class ReleaseAssetsInputCgBuilder extends CgInputBuilder<ReleaseAssetsInputCgBuilder> {

    public ReleaseAssetsInputCgBuilder() {
        super("ReleaseAssetsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ReleaseAssetsInputCgBuilder $_addAllFields() {
        $_field("links");
        return this;
    }

    /**
     * List of asset links to associate to the release.
     */
    public ReleaseAssetsInputCgBuilder links() {
        return $_field("links");
    }

    /**
     * List of asset links to associate to the release.
     */
    public ReleaseAssetsInputCgBuilder links(Consumer<ReleaseAssetLinkInputCgBuilder> selection) {
        return $_field("links", new ReleaseAssetLinkInputCgBuilder(), selection);
    }

    /**
     * List of asset links to associate to the release.
     */
    public ReleaseAssetsInputCgBuilder links(Consumer<ReleaseAssetLinkInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("links", new ReleaseAssetLinkInputCgBuilder(), selection, options);
    }
}
