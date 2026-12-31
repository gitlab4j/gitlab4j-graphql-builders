package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A collection of designs
 */
public class DesignCollectionCgBuilder extends CgTypeBuilder<DesignCollectionCgBuilder> {

    public DesignCollectionCgBuilder() {
        super("DesignCollection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignCollectionCgBuilder $_addAllFields() {
        $_field("copyState");
        return this;
    }

    /**
     * Copy state of the design collection.
     */
    public DesignCollectionCgBuilder copyState() {
        return $_field("copyState");
    }

    /**
     * Copy state of the design collection.
     */
    public DesignCollectionCgBuilder copyState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("copyState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a specific design.
     */
    public DesignCollectionCgBuilder design(Consumer<DesignCgBuilder> selection) {
        return $_field("design", new DesignCgBuilder(), selection);
    }

    /**
     * Find a specific design.
     */
    public DesignCollectionCgBuilder design(DesignCgBuilder selection) {
        return $_field("design", selection);
    }

    /**
     * Find a specific design.
     */
    public DesignCollectionCgBuilder design(Consumer<DesignCgBuilder> selection, Consumer<DesignArgs> options) {
        return $_field("design", new DesignCgBuilder(), selection, new DesignArgs(), options);
    }

    /**
     * Find a specific design.
     */
    public DesignCollectionCgBuilder design(DesignCgBuilder selection, Consumer<DesignArgs> options) {
        return $_field("design", selection, new DesignArgs(), options);
    }

    /**
     * Find a design as of a version.
     */
    public DesignCollectionCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection);
    }

    /**
     * Find a design as of a version.
     */
    public DesignCollectionCgBuilder designAtVersion(DesignAtVersionCgBuilder selection) {
        return $_field("designAtVersion", selection);
    }

    /**
     * Find a design as of a version.
     */
    public DesignCollectionCgBuilder designAtVersion(Consumer<DesignAtVersionCgBuilder> selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", new DesignAtVersionCgBuilder(), selection, new DesignAtVersionArgs(), options);
    }

    /**
     * Find a design as of a version.
     */
    public DesignCollectionCgBuilder designAtVersion(DesignAtVersionCgBuilder selection, Consumer<DesignAtVersionArgs> options) {
        return $_field("designAtVersion", selection, new DesignAtVersionArgs(), options);
    }

    /**
     * All designs for the design collection.
     */
    public DesignCollectionCgBuilder designs(Consumer<DesignConnectionCgBuilder> selection) {
        return $_field("designs", new DesignConnectionCgBuilder(), selection);
    }

    /**
     * All designs for the design collection.
     */
    public DesignCollectionCgBuilder designs(DesignConnectionCgBuilder selection) {
        return $_field("designs", selection);
    }

    /**
     * All designs for the design collection.
     */
    public DesignCollectionCgBuilder designs(Consumer<DesignConnectionCgBuilder> selection, Consumer<DesignsArgs> options) {
        return $_field("designs", new DesignConnectionCgBuilder(), selection, new DesignsArgs(), options);
    }

    /**
     * All designs for the design collection.
     */
    public DesignCollectionCgBuilder designs(DesignConnectionCgBuilder selection, Consumer<DesignsArgs> options) {
        return $_field("designs", selection, new DesignsArgs(), options);
    }

    /**
     * Issue associated with the design collection.
     */
    public DesignCollectionCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue associated with the design collection.
     */
    public DesignCollectionCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue associated with the design collection.
     */
    public DesignCollectionCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue associated with the design collection.
     */
    public DesignCollectionCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the design collection.
     */
    public DesignCollectionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project associated with the design collection.
     */
    public DesignCollectionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project associated with the design collection.
     */
    public DesignCollectionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project associated with the design collection.
     */
    public DesignCollectionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A specific version.
     */
    public DesignCollectionCgBuilder version(Consumer<DesignVersionCgBuilder> selection) {
        return $_field("version", new DesignVersionCgBuilder(), selection);
    }

    /**
     * A specific version.
     */
    public DesignCollectionCgBuilder version(DesignVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * A specific version.
     */
    public DesignCollectionCgBuilder version(Consumer<DesignVersionCgBuilder> selection, Consumer<VersionArgs> options) {
        return $_field("version", new DesignVersionCgBuilder(), selection, new VersionArgs(), options);
    }

    /**
     * A specific version.
     */
    public DesignCollectionCgBuilder version(DesignVersionCgBuilder selection, Consumer<VersionArgs> options) {
        return $_field("version", selection, new VersionArgs(), options);
    }

    /**
     * All versions related to all designs, ordered newest first.
     */
    public DesignCollectionCgBuilder versions(Consumer<DesignVersionConnectionCgBuilder> selection) {
        return $_field("versions", new DesignVersionConnectionCgBuilder(), selection);
    }

    /**
     * All versions related to all designs, ordered newest first.
     */
    public DesignCollectionCgBuilder versions(DesignVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * All versions related to all designs, ordered newest first.
     */
    public DesignCollectionCgBuilder versions(Consumer<DesignVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new DesignVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * All versions related to all designs, ordered newest first.
     */
    public DesignCollectionCgBuilder versions(DesignVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Arguments of <code>design</code>. The required ones are always parameters of the method.
     */
    public static class DesignArgs extends CgFieldBuilder<DesignArgs> {

        public DesignArgs $_addAllArgs() {
            $_arg("id");
            $_arg("filename");
            return this;
        }

        /**
         * Find a design by its ID.
         */
        public DesignArgs id() {
            return $_arg("id");
        }

        /**
         * Find a design by its ID.
         */
        public DesignArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Find a design by its filename.
         */
        public DesignArgs filename() {
            return $_arg("filename");
        }

        /**
         * Find a design by its filename.
         */
        public DesignArgs filename(Consumer<CgArgBuilder> options) {
            return $_arg("filename", options);
        }
    }

    /**
     * Arguments of <code>designAtVersion</code>. The required ones are always parameters of the method.
     */
    public static class DesignAtVersionArgs extends CgFieldBuilder<DesignAtVersionArgs> {

        public DesignAtVersionArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the design at the version.
         */
        public DesignAtVersionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the design at the version.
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
            $_arg("atVersion");
            $_arg("filenames");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters designs to only those that existed at the version. If argument is omitted or nil then all designs will reflect the latest version
         */
        public DesignsArgs atVersion() {
            return $_arg("atVersion");
        }

        /**
         * Filters designs to only those that existed at the version. If argument is omitted or nil then all designs will reflect the latest version
         */
        public DesignsArgs atVersion(Consumer<CgArgBuilder> options) {
            return $_arg("atVersion", options);
        }

        /**
         * Filters designs by their filename.
         */
        public DesignsArgs filenames() {
            return $_arg("filenames");
        }

        /**
         * Filters designs by their filename.
         */
        public DesignsArgs filenames(Consumer<CgArgBuilder> options) {
            return $_arg("filenames", options);
        }

        /**
         * Filters designs by their ID.
         */
        public DesignsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filters designs by their ID.
         */
        public DesignsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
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
     * Arguments of <code>version</code>. The required ones are always parameters of the method.
     */
    public static class VersionArgs extends CgFieldBuilder<VersionArgs> {

        public VersionArgs $_addAllArgs() {
            $_arg("id");
            $_arg("sha");
            return this;
        }

        /**
         * Global ID of the version.
         */
        public VersionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the version.
         */
        public VersionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * SHA256 of a specific version.
         */
        public VersionArgs sha() {
            return $_arg("sha");
        }

        /**
         * SHA256 of a specific version.
         */
        public VersionArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("earlierOrEqualToSha");
            $_arg("earlierOrEqualToId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * SHA256 of the most recent acceptable version.
         */
        public VersionsArgs earlierOrEqualToSha() {
            return $_arg("earlierOrEqualToSha");
        }

        /**
         * SHA256 of the most recent acceptable version.
         */
        public VersionsArgs earlierOrEqualToSha(Consumer<CgArgBuilder> options) {
            return $_arg("earlierOrEqualToSha", options);
        }

        /**
         * Global ID of the most recent acceptable version.
         */
        public VersionsArgs earlierOrEqualToId() {
            return $_arg("earlierOrEqualToId");
        }

        /**
         * Global ID of the most recent acceptable version.
         */
        public VersionsArgs earlierOrEqualToId(Consumer<CgArgBuilder> options) {
            return $_arg("earlierOrEqualToId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
