package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ReleaseAssetLinkEdgeCgBuilder extends CgTypeBuilder<ReleaseAssetLinkEdgeCgBuilder> {

    public ReleaseAssetLinkEdgeCgBuilder() {
        super("ReleaseAssetLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseAssetLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseAssetLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseAssetLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseAssetLinkEdgeCgBuilder node(Consumer<ReleaseAssetLinkCgBuilder> selection) {
        return $_field("node", new ReleaseAssetLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseAssetLinkEdgeCgBuilder node(ReleaseAssetLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseAssetLinkEdgeCgBuilder node(Consumer<ReleaseAssetLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ReleaseAssetLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseAssetLinkEdgeCgBuilder node(ReleaseAssetLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
