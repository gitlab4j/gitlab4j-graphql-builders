package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RepositoryCgBuilder extends CgTypeBuilder<RepositoryCgBuilder> {

    public RepositoryCgBuilder() {
        super("Repository");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RepositoryCgBuilder $_addAllFields() {
        $_field("branchCount");
        $_field("codeOwnersPath");
        $_field("commitCount");
        $_field("diskPath");
        $_field("empty");
        $_field("exists");
        $_field("rootRef");
        $_field("tagCount");
        return this;
    }

    /**
     * Blobs contained within the repository
     */
    public RepositoryCgBuilder blobs(Consumer<RepositoryBlobConnectionCgBuilder> selection) {
        return $_field("blobs", new RepositoryBlobConnectionCgBuilder(), selection);
    }

    /**
     * Blobs contained within the repository
     */
    public RepositoryCgBuilder blobs(RepositoryBlobConnectionCgBuilder selection) {
        return $_field("blobs", selection);
    }

    /**
     * Blobs contained within the repository
     */
    public RepositoryCgBuilder blobs(Consumer<RepositoryBlobConnectionCgBuilder> selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", new RepositoryBlobConnectionCgBuilder(), selection, new BlobsArgs(), options);
    }

    /**
     * Blobs contained within the repository
     */
    public RepositoryCgBuilder blobs(RepositoryBlobConnectionCgBuilder selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", selection, new BlobsArgs(), options);
    }

    /**
     * Number of branches in the repository.
     */
    public RepositoryCgBuilder branchCount() {
        return $_field("branchCount");
    }

    /**
     * Number of branches in the repository.
     */
    public RepositoryCgBuilder branchCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branchCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Names of branches available in this repository that match the search pattern.
     */
    public RepositoryCgBuilder branchNames() {
        return $_field("branchNames");
    }

    /**
     * Names of branches available in this repository that match the search pattern.
     */
    public RepositoryCgBuilder branchNames(Consumer<BranchNamesArgs> options) {
        return $_field("branchNames", new BranchNamesArgs(), options);
    }

    /**
     * Path to CODEOWNERS file in a ref.
     */
    public RepositoryCgBuilder codeOwnersPath() {
        return $_field("codeOwnersPath");
    }

    /**
     * Path to CODEOWNERS file in a ref.
     */
    public RepositoryCgBuilder codeOwnersPath(Consumer<CodeOwnersPathArgs> options) {
        return $_field("codeOwnersPath", new CodeOwnersPathArgs(), options);
    }

    /**
     * Commit from the repository.
     */
    public RepositoryCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit from the repository.
     */
    public RepositoryCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit from the repository.
     */
    public RepositoryCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CommitArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CommitArgs(), options);
    }

    /**
     * Commit from the repository.
     */
    public RepositoryCgBuilder commit(CommitCgBuilder selection, Consumer<CommitArgs> options) {
        return $_field("commit", selection, new CommitArgs(), options);
    }

    /**
     * Number of commits in the default branch of the repository.
     */
    public RepositoryCgBuilder commitCount() {
        return $_field("commitCount");
    }

    /**
     * Number of commits in the default branch of the repository.
     */
    public RepositoryCgBuilder commitCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of commits from the repository. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RepositoryCgBuilder commits(Consumer<CommitConnectionCgBuilder> selection) {
        return $_field("commits", new CommitConnectionCgBuilder(), selection);
    }

    /**
     * List of commits from the repository. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RepositoryCgBuilder commits(CommitConnectionCgBuilder selection) {
        return $_field("commits", selection);
    }

    /**
     * List of commits from the repository. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RepositoryCgBuilder commits(Consumer<CommitConnectionCgBuilder> selection, Consumer<CommitsArgs> options) {
        return $_field("commits", new CommitConnectionCgBuilder(), selection, new CommitsArgs(), options);
    }

    /**
     * List of commits from the repository. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RepositoryCgBuilder commits(CommitConnectionCgBuilder selection, Consumer<CommitsArgs> options) {
        return $_field("commits", selection, new CommitsArgs(), options);
    }

    /**
     * Shows a disk path of the repository.
     */
    public RepositoryCgBuilder diskPath() {
        return $_field("diskPath");
    }

    /**
     * Shows a disk path of the repository.
     */
    public RepositoryCgBuilder diskPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diskPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates repository has no visible content.
     */
    public RepositoryCgBuilder empty() {
        return $_field("empty");
    }

    /**
     * Indicates repository has no visible content.
     */
    public RepositoryCgBuilder empty(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("empty", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates a corresponding Git repository exists on disk.
     */
    public RepositoryCgBuilder exists() {
        return $_field("exists");
    }

    /**
     * Indicates a corresponding Git repository exists on disk.
     */
    public RepositoryCgBuilder exists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("exists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The last commit made in the repository for the given path and ref.
     */
    public RepositoryCgBuilder lastCommit(Consumer<CommitCgBuilder> selection) {
        return $_field("lastCommit", new CommitCgBuilder(), selection);
    }

    /**
     * The last commit made in the repository for the given path and ref.
     */
    public RepositoryCgBuilder lastCommit(CommitCgBuilder selection) {
        return $_field("lastCommit", selection);
    }

    /**
     * The last commit made in the repository for the given path and ref.
     */
    public RepositoryCgBuilder lastCommit(Consumer<CommitCgBuilder> selection, Consumer<LastCommitArgs> options) {
        return $_field("lastCommit", new CommitCgBuilder(), selection, new LastCommitArgs(), options);
    }

    /**
     * The last commit made in the repository for the given path and ref.
     */
    public RepositoryCgBuilder lastCommit(CommitCgBuilder selection, Consumer<LastCommitArgs> options) {
        return $_field("lastCommit", selection, new LastCommitArgs(), options);
    }

    /**
     * Paginated tree of the repository.
     */
    public RepositoryCgBuilder paginatedTree(Consumer<TreeConnectionCgBuilder> selection) {
        return $_field("paginatedTree", new TreeConnectionCgBuilder(), selection);
    }

    /**
     * Paginated tree of the repository.
     */
    public RepositoryCgBuilder paginatedTree(TreeConnectionCgBuilder selection) {
        return $_field("paginatedTree", selection);
    }

    /**
     * Paginated tree of the repository.
     */
    public RepositoryCgBuilder paginatedTree(Consumer<TreeConnectionCgBuilder> selection, Consumer<PaginatedTreeArgs> options) {
        return $_field("paginatedTree", new TreeConnectionCgBuilder(), selection, new PaginatedTreeArgs(), options);
    }

    /**
     * Paginated tree of the repository.
     */
    public RepositoryCgBuilder paginatedTree(TreeConnectionCgBuilder selection, Consumer<PaginatedTreeArgs> options) {
        return $_field("paginatedTree", selection, new PaginatedTreeArgs(), options);
    }

    /**
     * Default branch of the repository.
     */
    public RepositoryCgBuilder rootRef() {
        return $_field("rootRef");
    }

    /**
     * Default branch of the repository.
     */
    public RepositoryCgBuilder rootRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags in the repository.
     */
    public RepositoryCgBuilder tagCount() {
        return $_field("tagCount");
    }

    /**
     * Number of tags in the repository.
     */
    public RepositoryCgBuilder tagCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags in the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public RepositoryCgBuilder tags(Consumer<TagConnectionCgBuilder> selection) {
        return $_field("tags", new TagConnectionCgBuilder(), selection);
    }

    /**
     * Tags in the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public RepositoryCgBuilder tags(TagConnectionCgBuilder selection) {
        return $_field("tags", selection);
    }

    /**
     * Tags in the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public RepositoryCgBuilder tags(Consumer<TagConnectionCgBuilder> selection, Consumer<TagsArgs> options) {
        return $_field("tags", new TagConnectionCgBuilder(), selection, new TagsArgs(), options);
    }

    /**
     * Tags in the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public RepositoryCgBuilder tags(TagConnectionCgBuilder selection, Consumer<TagsArgs> options) {
        return $_field("tags", selection, new TagsArgs(), options);
    }

    /**
     * Tree of the repository.
     */
    public RepositoryCgBuilder tree(Consumer<TreeCgBuilder> selection) {
        return $_field("tree", new TreeCgBuilder(), selection);
    }

    /**
     * Tree of the repository.
     */
    public RepositoryCgBuilder tree(TreeCgBuilder selection) {
        return $_field("tree", selection);
    }

    /**
     * Tree of the repository.
     */
    public RepositoryCgBuilder tree(Consumer<TreeCgBuilder> selection, Consumer<TreeArgs> options) {
        return $_field("tree", new TreeCgBuilder(), selection, new TreeArgs(), options);
    }

    /**
     * Tree of the repository.
     */
    public RepositoryCgBuilder tree(TreeCgBuilder selection, Consumer<TreeArgs> options) {
        return $_field("tree", selection, new TreeArgs(), options);
    }

    /**
     * Shows linting errors in the CODEOWNER file of the repository.
     */
    public RepositoryCgBuilder validateCodeownerFile(Consumer<RepositoryCodeownerValidationCgBuilder> selection) {
        return $_field("validateCodeownerFile", new RepositoryCodeownerValidationCgBuilder(), selection);
    }

    /**
     * Shows linting errors in the CODEOWNER file of the repository.
     */
    public RepositoryCgBuilder validateCodeownerFile(RepositoryCodeownerValidationCgBuilder selection) {
        return $_field("validateCodeownerFile", selection);
    }

    /**
     * Shows linting errors in the CODEOWNER file of the repository.
     */
    public RepositoryCgBuilder validateCodeownerFile(Consumer<RepositoryCodeownerValidationCgBuilder> selection, Consumer<ValidateCodeownerFileArgs> options) {
        return $_field("validateCodeownerFile", new RepositoryCodeownerValidationCgBuilder(), selection, new ValidateCodeownerFileArgs(), options);
    }

    /**
     * Shows linting errors in the CODEOWNER file of the repository.
     */
    public RepositoryCgBuilder validateCodeownerFile(RepositoryCodeownerValidationCgBuilder selection, Consumer<ValidateCodeownerFileArgs> options) {
        return $_field("validateCodeownerFile", selection, new ValidateCodeownerFileArgs(), options);
    }

    /**
     * Arguments of <code>blobs</code>. The required ones are always parameters of the method.
     */
    public static class BlobsArgs extends CgFieldBuilder<BlobsArgs> {

        public BlobsArgs $_addAllArgs() {
            $_arg("paths");
            $_arg("ref");
            $_arg("refType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of desired blob paths. When requesting multiple blobs the total size is limited to 20 MiB.
         */
        public BlobsArgs paths() {
            return $_arg("paths");
        }

        /**
         * Array of desired blob paths. When requesting multiple blobs the total size is limited to 20 MiB.
         */
        public BlobsArgs paths(Consumer<CgArgBuilder> options) {
            return $_arg("paths", options);
        }

        /**
         * Commit ref to get the blobs from. Default value is HEAD.
         */
        public BlobsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Commit ref to get the blobs from. Default value is HEAD.
         */
        public BlobsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public BlobsArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public BlobsArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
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
     * Arguments of <code>branchNames</code>. The required ones are always parameters of the method.
     */
    public static class BranchNamesArgs extends CgFieldBuilder<BranchNamesArgs> {

        public BranchNamesArgs $_addAllArgs() {
            $_arg("searchPattern");
            $_arg("offset");
            $_arg("limit");
            return this;
        }

        /**
         * Pattern to search for branch names by.
         */
        public BranchNamesArgs searchPattern() {
            return $_arg("searchPattern");
        }

        /**
         * Pattern to search for branch names by.
         */
        public BranchNamesArgs searchPattern(Consumer<CgArgBuilder> options) {
            return $_arg("searchPattern", options);
        }

        /**
         * Number of branch names to skip.
         */
        public BranchNamesArgs offset() {
            return $_arg("offset");
        }

        /**
         * Number of branch names to skip.
         */
        public BranchNamesArgs offset(Consumer<CgArgBuilder> options) {
            return $_arg("offset", options);
        }

        /**
         * Number of branch names to return.
         */
        public BranchNamesArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of branch names to return.
         */
        public BranchNamesArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>codeOwnersPath</code>. The required ones are always parameters of the method.
     */
    public static class CodeOwnersPathArgs extends CgFieldBuilder<CodeOwnersPathArgs> {

        public CodeOwnersPathArgs $_addAllArgs() {
            $_arg("ref");
            return this;
        }

        /**
         * Name of the ref.
         */
        public CodeOwnersPathArgs ref() {
            return $_arg("ref");
        }

        /**
         * Name of the ref.
         */
        public CodeOwnersPathArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }
    }

    /**
     * Arguments of <code>commit</code>. The required ones are always parameters of the method.
     */
    public static class CommitArgs extends CgFieldBuilder<CommitArgs> {

        public CommitArgs $_addAllArgs() {
            $_arg("ref");
            return this;
        }

        /**
         * Commit reference (SHA, branch name, or tag name).
         */
        public CommitArgs ref() {
            return $_arg("ref");
        }

        /**
         * Commit reference (SHA, branch name, or tag name).
         */
        public CommitArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }
    }

    /**
     * Arguments of <code>commits</code>. The required ones are always parameters of the method.
     */
    public static class CommitsArgs extends CgFieldBuilder<CommitsArgs> {

        public CommitsArgs $_addAllArgs() {
            $_arg("ref");
            $_arg("path");
            $_arg("query");
            $_arg("author");
            $_arg("committedBefore");
            $_arg("committedAfter");
            $_arg("firstParent");
            $_arg("order");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Branch or tag to search for commits.
         */
        public CommitsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Branch or tag to search for commits.
         */
        public CommitsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * File path to filter commits by.
         */
        public CommitsArgs path() {
            return $_arg("path");
        }

        /**
         * File path to filter commits by.
         */
        public CommitsArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }

        /**
         * Regular expression to filter the commits.
         */
        public CommitsArgs query() {
            return $_arg("query");
        }

        /**
         * Regular expression to filter the commits.
         */
        public CommitsArgs query(Consumer<CgArgBuilder> options) {
            return $_arg("query", options);
        }

        /**
         * Name or email of the author.
         */
        public CommitsArgs author() {
            return $_arg("author");
        }

        /**
         * Name or email of the author.
         */
        public CommitsArgs author(Consumer<CgArgBuilder> options) {
            return $_arg("author", options);
        }

        /**
         * Commits created before an ISO8601 formatted time or date.
         */
        public CommitsArgs committedBefore() {
            return $_arg("committedBefore");
        }

        /**
         * Commits created before an ISO8601 formatted time or date.
         */
        public CommitsArgs committedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("committedBefore", options);
        }

        /**
         * Commits created after an ISO8601 formatted time or date.
         */
        public CommitsArgs committedAfter() {
            return $_arg("committedAfter");
        }

        /**
         * Commits created after an ISO8601 formatted time or date.
         */
        public CommitsArgs committedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("committedAfter", options);
        }

        /**
         * Follow only the first parent of merge commits.
         */
        public CommitsArgs firstParent() {
            return $_arg("firstParent");
        }

        /**
         * Follow only the first parent of merge commits.
         */
        public CommitsArgs firstParent(Consumer<CgArgBuilder> options) {
            return $_arg("firstParent", options);
        }

        /**
         * Order the commits are returned in. Defaults to reverse chronological.
         */
        public CommitsArgs order() {
            return $_arg("order");
        }

        /**
         * Order the commits are returned in. Defaults to reverse chronological.
         */
        public CommitsArgs order(Consumer<CgArgBuilder> options) {
            return $_arg("order", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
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
     * Arguments of <code>paginatedTree</code>. The required ones are always parameters of the method.
     */
    public static class PaginatedTreeArgs extends CgFieldBuilder<PaginatedTreeArgs> {

        public PaginatedTreeArgs $_addAllArgs() {
            $_arg("path");
            $_arg("recursive");
            $_arg("ref");
            $_arg("refType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Path to get the tree for. Default value is the root of the repository.
         */
        public PaginatedTreeArgs path() {
            return $_arg("path");
        }

        /**
         * Path to get the tree for. Default value is the root of the repository.
         */
        public PaginatedTreeArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }

        /**
         * Used to get a recursive tree. Default is false.
         */
        public PaginatedTreeArgs recursive() {
            return $_arg("recursive");
        }

        /**
         * Used to get a recursive tree. Default is false.
         */
        public PaginatedTreeArgs recursive(Consumer<CgArgBuilder> options) {
            return $_arg("recursive", options);
        }

        /**
         * Commit ref to get the tree for. Default value is HEAD.
         */
        public PaginatedTreeArgs ref() {
            return $_arg("ref");
        }

        /**
         * Commit ref to get the tree for. Default value is HEAD.
         */
        public PaginatedTreeArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public PaginatedTreeArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public PaginatedTreeArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PaginatedTreeArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PaginatedTreeArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PaginatedTreeArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PaginatedTreeArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PaginatedTreeArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PaginatedTreeArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PaginatedTreeArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PaginatedTreeArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>tags</code>. The required ones are always parameters of the method.
     */
    public static class TagsArgs extends CgFieldBuilder<TagsArgs> {

        public TagsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Filter tags by name. Supports `^` for prefix, `$` for suffix, and `*` as a wildcard.
         */
        public TagsArgs search() {
            return $_arg("search");
        }

        /**
         * Filter tags by name. Supports `^` for prefix, `$` for suffix, and `*` as a wildcard.
         */
        public TagsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort tags by the criteria. Defaults to `UPDATED_DESC`.
         */
        public TagsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort tags by the criteria. Defaults to `UPDATED_DESC`.
         */
        public TagsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TagsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TagsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TagsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TagsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>tree</code>. The required ones are always parameters of the method.
     */
    public static class TreeArgs extends CgFieldBuilder<TreeArgs> {

        public TreeArgs $_addAllArgs() {
            $_arg("path");
            $_arg("recursive");
            $_arg("ref");
            $_arg("refType");
            return this;
        }

        /**
         * Path to get the tree for. Default value is the root of the repository.
         */
        public TreeArgs path() {
            return $_arg("path");
        }

        /**
         * Path to get the tree for. Default value is the root of the repository.
         */
        public TreeArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }

        /**
         * Used to get a recursive tree. Default is false.
         */
        public TreeArgs recursive() {
            return $_arg("recursive");
        }

        /**
         * Used to get a recursive tree. Default is false.
         */
        public TreeArgs recursive(Consumer<CgArgBuilder> options) {
            return $_arg("recursive", options);
        }

        /**
         * Commit ref to get the tree for. Default value is HEAD.
         */
        public TreeArgs ref() {
            return $_arg("ref");
        }

        /**
         * Commit ref to get the tree for. Default value is HEAD.
         */
        public TreeArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public TreeArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public TreeArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }
    }

    /**
     * Arguments of <code>validateCodeownerFile</code>. The required ones are always parameters of the method.
     */
    public static class ValidateCodeownerFileArgs extends CgFieldBuilder<ValidateCodeownerFileArgs> {

        public ValidateCodeownerFileArgs $_addAllArgs() {
            $_arg("ref");
            $_arg("path");
            return this;
        }

        /**
         * Ref where code owners file needs to be  checked. Defaults to the repository's default branch.
         */
        public ValidateCodeownerFileArgs ref() {
            return $_arg("ref");
        }

        /**
         * Ref where code owners file needs to be  checked. Defaults to the repository's default branch.
         */
        public ValidateCodeownerFileArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Path of a file called CODEOWNERS that should be validated. Default to file in use.
         */
        public ValidateCodeownerFileArgs path() {
            return $_arg("path");
        }

        /**
         * Path of a file called CODEOWNERS that should be validated. Default to file in use.
         */
        public ValidateCodeownerFileArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }
    }
}
