package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TreeCgBuilder extends CgTypeBuilder<TreeCgBuilder> {

    public TreeCgBuilder() {
        super("Tree");
    }

    /**
     * Blobs of the tree.
     */
    public TreeCgBuilder blobs(Consumer<BlobConnectionCgBuilder> selection) {
        return $_field("blobs", new BlobConnectionCgBuilder(), selection);
    }

    /**
     * Blobs of the tree.
     */
    public TreeCgBuilder blobs(BlobConnectionCgBuilder selection) {
        return $_field("blobs", selection);
    }

    /**
     * Blobs of the tree.
     */
    public TreeCgBuilder blobs(Consumer<BlobConnectionCgBuilder> selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", new BlobConnectionCgBuilder(), selection, new BlobsArgs(), options);
    }

    /**
     * Blobs of the tree.
     */
    public TreeCgBuilder blobs(BlobConnectionCgBuilder selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", selection, new BlobsArgs(), options);
    }

    /**
     * Last commit for the tree.
     */
    public TreeCgBuilder lastCommit(Consumer<CommitCgBuilder> selection) {
        return $_field("lastCommit", new CommitCgBuilder(), selection);
    }

    /**
     * Last commit for the tree.
     */
    public TreeCgBuilder lastCommit(CommitCgBuilder selection) {
        return $_field("lastCommit", selection);
    }

    /**
     * Last commit for the tree.
     */
    public TreeCgBuilder lastCommit(Consumer<CommitCgBuilder> selection, Consumer<LastCommitArgs> options) {
        return $_field("lastCommit", new CommitCgBuilder(), selection, new LastCommitArgs(), options);
    }

    /**
     * Last commit for the tree.
     */
    public TreeCgBuilder lastCommit(CommitCgBuilder selection, Consumer<LastCommitArgs> options) {
        return $_field("lastCommit", selection, new LastCommitArgs(), options);
    }

    /**
     * Web path to tree permalink. The `permalinkPath` field returns a string that represents the web path to a specific version of a directory, identified by its commit SHA. Use this path to create permanent links to directories at specific points in your repository's history. Introduced in GitLab 17.11: Status: Experiment.
     */
    public TreeCgBuilder permalinkPath() {
        return $_field("permalinkPath");
    }

    /**
     * Web path to tree permalink. The `permalinkPath` field returns a string that represents the web path to a specific version of a directory, identified by its commit SHA. Use this path to create permanent links to directories at specific points in your repository's history. Introduced in GitLab 17.11: Status: Experiment.
     */
    public TreeCgBuilder permalinkPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permalinkPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sub-modules of the tree.
     */
    public TreeCgBuilder submodules(Consumer<SubmoduleConnectionCgBuilder> selection) {
        return $_field("submodules", new SubmoduleConnectionCgBuilder(), selection);
    }

    /**
     * Sub-modules of the tree.
     */
    public TreeCgBuilder submodules(SubmoduleConnectionCgBuilder selection) {
        return $_field("submodules", selection);
    }

    /**
     * Sub-modules of the tree.
     */
    public TreeCgBuilder submodules(Consumer<SubmoduleConnectionCgBuilder> selection, Consumer<SubmodulesArgs> options) {
        return $_field("submodules", new SubmoduleConnectionCgBuilder(), selection, new SubmodulesArgs(), options);
    }

    /**
     * Sub-modules of the tree.
     */
    public TreeCgBuilder submodules(SubmoduleConnectionCgBuilder selection, Consumer<SubmodulesArgs> options) {
        return $_field("submodules", selection, new SubmodulesArgs(), options);
    }

    /**
     * Trees of the tree.
     */
    public TreeCgBuilder trees(Consumer<TreeEntryConnectionCgBuilder> selection) {
        return $_field("trees", new TreeEntryConnectionCgBuilder(), selection);
    }

    /**
     * Trees of the tree.
     */
    public TreeCgBuilder trees(TreeEntryConnectionCgBuilder selection) {
        return $_field("trees", selection);
    }

    /**
     * Trees of the tree.
     */
    public TreeCgBuilder trees(Consumer<TreeEntryConnectionCgBuilder> selection, Consumer<TreesArgs> options) {
        return $_field("trees", new TreeEntryConnectionCgBuilder(), selection, new TreesArgs(), options);
    }

    /**
     * Trees of the tree.
     */
    public TreeCgBuilder trees(TreeEntryConnectionCgBuilder selection, Consumer<TreesArgs> options) {
        return $_field("trees", selection, new TreesArgs(), options);
    }

    /**
     * Arguments of <code>blobs</code>. The required ones are always parameters of the method.
     */
    public static class BlobsArgs extends CgFieldBuilder<BlobsArgs> {

        public BlobsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlobsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlobsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlobsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlobsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlobsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlobsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlobsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlobsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>lastCommit</code>. The required ones are always parameters of the method.
     */
    public static class LastCommitArgs extends CgFieldBuilder<LastCommitArgs> {

        public LastCommitArgs $_addAllArgs() {
            $_arg("path");
            $_arg("ref");
            $_arg("refType");
            return this;
        }

        /**
         * Path to get the last commit for. Default value is the root of the repository.
         */
        public LastCommitArgs path() {
            return $_arg("path");
        }

        /**
         * Path to get the last commit for. Default value is the root of the repository.
         */
        public LastCommitArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }

        /**
         * Commit ref to get the last commit for. Default value is HEAD.
         */
        public LastCommitArgs ref() {
            return $_arg("ref");
        }

        /**
         * Commit ref to get the last commit for. Default value is HEAD.
         */
        public LastCommitArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public LastCommitArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public LastCommitArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }
    }

    /**
     * Arguments of <code>submodules</code>. The required ones are always parameters of the method.
     */
    public static class SubmodulesArgs extends CgFieldBuilder<SubmodulesArgs> {

        public SubmodulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubmodulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubmodulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubmodulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubmodulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubmodulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubmodulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubmodulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubmodulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>trees</code>. The required ones are always parameters of the method.
     */
    public static class TreesArgs extends CgFieldBuilder<TreesArgs> {

        public TreesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TreesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TreesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TreesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TreesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TreesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TreesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TreesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TreesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
