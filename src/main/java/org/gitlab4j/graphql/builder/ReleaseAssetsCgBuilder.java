package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A container for all assets associated with a release
 */
public class ReleaseAssetsCgBuilder extends CgTypeBuilder<ReleaseAssetsCgBuilder> {

    public ReleaseAssetsCgBuilder() {
        super("ReleaseAssets");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseAssetsCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Number of assets of the release.
     */
    public ReleaseAssetsCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of assets of the release.
     */
    public ReleaseAssetsCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Asset links of the release.
     */
    public ReleaseAssetsCgBuilder links(Consumer<ReleaseAssetLinkConnectionCgBuilder> selection) {
        return $_field("links", new ReleaseAssetLinkConnectionCgBuilder(), selection);
    }

    /**
     * Asset links of the release.
     */
    public ReleaseAssetsCgBuilder links(ReleaseAssetLinkConnectionCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * Asset links of the release.
     */
    public ReleaseAssetsCgBuilder links(Consumer<ReleaseAssetLinkConnectionCgBuilder> selection, Consumer<LinksArgs> options) {
        return $_field("links", new ReleaseAssetLinkConnectionCgBuilder(), selection, new LinksArgs(), options);
    }

    /**
     * Asset links of the release.
     */
    public ReleaseAssetsCgBuilder links(ReleaseAssetLinkConnectionCgBuilder selection, Consumer<LinksArgs> options) {
        return $_field("links", selection, new LinksArgs(), options);
    }

    /**
     * Sources of the release.
     */
    public ReleaseAssetsCgBuilder sources(Consumer<ReleaseSourceConnectionCgBuilder> selection) {
        return $_field("sources", new ReleaseSourceConnectionCgBuilder(), selection);
    }

    /**
     * Sources of the release.
     */
    public ReleaseAssetsCgBuilder sources(ReleaseSourceConnectionCgBuilder selection) {
        return $_field("sources", selection);
    }

    /**
     * Sources of the release.
     */
    public ReleaseAssetsCgBuilder sources(Consumer<ReleaseSourceConnectionCgBuilder> selection, Consumer<SourcesArgs> options) {
        return $_field("sources", new ReleaseSourceConnectionCgBuilder(), selection, new SourcesArgs(), options);
    }

    /**
     * Sources of the release.
     */
    public ReleaseAssetsCgBuilder sources(ReleaseSourceConnectionCgBuilder selection, Consumer<SourcesArgs> options) {
        return $_field("sources", selection, new SourcesArgs(), options);
    }

    /**
     * Arguments of <code>links</code>. The required ones are always parameters of the method.
     */
    public static class LinksArgs extends CgFieldBuilder<LinksArgs> {

        public LinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>sources</code>. The required ones are always parameters of the method.
     */
    public static class SourcesArgs extends CgFieldBuilder<SourcesArgs> {

        public SourcesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
