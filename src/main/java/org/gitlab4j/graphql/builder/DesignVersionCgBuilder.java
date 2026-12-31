package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A specific version in which designs were added, modified, or deleted
 */
public class DesignVersionCgBuilder extends CgTypeBuilder<DesignVersionCgBuilder> {

    public DesignVersionCgBuilder() {
        super("DesignVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("sha");
        return this;
    }

    /**
     * Author of the version.
     */
    public DesignVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the version.
     */
    public DesignVersionCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the version.
     */
    public DesignVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the version.
     */
    public DesignVersionCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version was created.
     */
    public DesignVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the version was created.
     */
    public DesignVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A particular design as of this version, provided it is visible at this version.
     */
    public DesignVersionCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection);
    }

    /**
     * A particular design as of this version, provided it is visible at this version.
     */
    public DesignVersionCgBuilder designAtVersion(DesignAtVersionCgBuilder selection) {
        return $_field("designAtVersion", selection);
    }

    /**
     * A particular design as of this version, provided it is visible at this version.
     */
    public DesignVersionCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection, new DesignAtVersionArgs(), options);
    }

    /**
     * A particular design as of this version, provided it is visible at this version.
     */
    public DesignVersionCgBuilder designAtVersion(DesignAtVersionCgBuilder selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", selection, new DesignAtVersionArgs(), options);
    }

    /**
     * All designs that were changed in the version.
     */
    public DesignVersionCgBuilder designs(Consumer<DesignConnectionCgBuilder> selection) {
        return $_field("designs", new DesignConnectionCgBuilder(), selection);
    }

    /**
     * All designs that were changed in the version.
     */
    public DesignVersionCgBuilder designs(DesignConnectionCgBuilder selection) {
        return $_field("designs", selection);
    }

    /**
     * All designs that were changed in the version.
     */
    public DesignVersionCgBuilder designs(Consumer<DesignConnectionCgBuilder> selection, Consumer<DesignsArgs> options) {
        return $_field("designs", new DesignConnectionCgBuilder(), selection, new DesignsArgs(), options);
    }

    /**
     * All designs that were changed in the version.
     */
    public DesignVersionCgBuilder designs(DesignConnectionCgBuilder selection, Consumer<DesignsArgs> options) {
        return $_field("designs", selection, new DesignsArgs(), options);
    }

    /**
     * All designs that are visible at this version, as of this version.
     */
    public DesignVersionCgBuilder designsAtVersion(Consumer<DesignAtVersionConnectionCgBuilder> selection) {
        return $_field("designsAtVersion", new DesignAtVersionConnectionCgBuilder(), selection);
    }

    /**
     * All designs that are visible at this version, as of this version.
     */
    public DesignVersionCgBuilder designsAtVersion(DesignAtVersionConnectionCgBuilder selection) {
        return $_field("designsAtVersion", selection);
    }

    /**
     * All designs that are visible at this version, as of this version.
     */
    public DesignVersionCgBuilder designsAtVersion(Consumer<DesignAtVersionConnectionCgBuilder> selection, Consumer<DesignsAtVersionArgs> options) {
        return $_field("designsAtVersion", new DesignAtVersionConnectionCgBuilder(), selection, new DesignsAtVersionArgs(), options);
    }

    /**
     * All designs that are visible at this version, as of this version.
     */
    public DesignVersionCgBuilder designsAtVersion(DesignAtVersionConnectionCgBuilder selection, Consumer<DesignsAtVersionArgs> options) {
        return $_field("designsAtVersion", selection, new DesignsAtVersionArgs(), options);
    }

    /**
     * ID of the design version.
     */
    public DesignVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the design version.
     */
    public DesignVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the design version.
     */
    public DesignVersionCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the design version.
     */
    public DesignVersionCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>designAtVersion</code>. The required ones are always parameters of the method.
     */
    public static class DesignAtVersionArgs extends CgFieldBuilder<DesignAtVersionArgs> {

        public DesignAtVersionArgs $_addAllArgs() {
            $_arg("designId");
            $_arg("filename");
            $_arg("id");
            return this;
        }

        /**
         * ID of a specific design.
         */
        public DesignAtVersionArgs designId() {
            return $_arg("designId");
        }

        /**
         * ID of a specific design.
         */
        public DesignAtVersionArgs designId(Consumer<CgArgBuilder> options) {
            return $_arg("designId", options);
        }

        /**
         * Filename of a specific design.
         */
        public DesignAtVersionArgs filename() {
            return $_arg("filename");
        }

        /**
         * Filename of a specific design.
         */
        public DesignAtVersionArgs filename(Consumer<CgArgBuilder> options) {
            return $_arg("filename", options);
        }

        /**
         * ID of the DesignAtVersion.
         */
        public DesignAtVersionArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the DesignAtVersion.
         */
        public DesignAtVersionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>designs</code>. The required ones are always parameters of the method.
     */
    public static class DesignsArgs extends CgFieldBuilder<DesignsArgs> {

        public DesignsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>designsAtVersion</code>. The required ones are always parameters of the method.
     */
    public static class DesignsAtVersionArgs extends CgFieldBuilder<DesignsAtVersionArgs> {

        public DesignsAtVersionArgs $_addAllArgs() {
            $_arg("filenames");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters designs by their filename.
         */
        public DesignsAtVersionArgs filenames() {
            return $_arg("filenames");
        }

        /**
         * Filters designs by their filename.
         */
        public DesignsAtVersionArgs filenames(Consumer<CgArgBuilder> options) {
            return $_arg("filenames", options);
        }

        /**
         * Filters designs by their ID.
         */
        public DesignsAtVersionArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters designs by their ID.
         */
        public DesignsAtVersionArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignsAtVersionArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DesignsAtVersionArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignsAtVersionArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DesignsAtVersionArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignsAtVersionArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DesignsAtVersionArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignsAtVersionArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DesignsAtVersionArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
