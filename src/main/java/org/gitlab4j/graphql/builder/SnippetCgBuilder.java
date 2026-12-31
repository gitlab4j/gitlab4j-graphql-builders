package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a snippet entry
 */
public class SnippetCgBuilder extends CgTypeBuilder<SnippetCgBuilder> {

    public SnippetCgBuilder() {
        super("Snippet");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("fileName");
        $_field("hidden");
        $_field("httpUrlToRepo");
        $_field("id");
        $_field("imported");
        $_field("importedFrom");
        $_field("rawUrl");
        $_field("sshUrlToRepo");
        $_field("title");
        $_field("titleHtml");
        $_field("updatedAt");
        $_field("visibilityLevel");
        $_field("webUrl");
        return this;
    }

    /**
     * Owner of the snippet.
     */
    public SnippetCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Owner of the snippet.
     */
    public SnippetCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Owner of the snippet.
     */
    public SnippetCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the snippet.
     */
    public SnippetCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippet blobs.
     */
    public SnippetCgBuilder blobs(Consumer<SnippetBlobConnectionCgBuilder> selection) {
        return $_field("blobs", new SnippetBlobConnectionCgBuilder(), selection);
    }

    /**
     * Snippet blobs.
     */
    public SnippetCgBuilder blobs(SnippetBlobConnectionCgBuilder selection) {
        return $_field("blobs", selection);
    }

    /**
     * Snippet blobs.
     */
    public SnippetCgBuilder blobs(Consumer<SnippetBlobConnectionCgBuilder> selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", new SnippetBlobConnectionCgBuilder(), selection, new BlobsArgs(), options);
    }

    /**
     * Snippet blobs.
     */
    public SnippetCgBuilder blobs(SnippetBlobConnectionCgBuilder selection, Consumer<BlobsArgs> options) {
        return $_field("blobs", selection, new BlobsArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public SnippetCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public SnippetCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public SnippetCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public SnippetCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Timestamp the snippet was created.
     */
    public SnippetCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the snippet was created.
     */
    public SnippetCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the snippet.
     */
    public SnippetCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the snippet.
     */
    public SnippetCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public SnippetCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public SnippetCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public SnippetCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public SnippetCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public SnippetCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public SnippetCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * File Name of the snippet.
     */
    public SnippetCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * File Name of the snippet.
     */
    public SnippetCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the snippet is hidden because the author has been banned.
     */
    public SnippetCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates the snippet is hidden because the author has been banned.
     */
    public SnippetCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP URL to the snippet repository.
     */
    public SnippetCgBuilder httpUrlToRepo() {
        return $_field("httpUrlToRepo");
    }

    /**
     * HTTP URL to the snippet repository.
     */
    public SnippetCgBuilder httpUrlToRepo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("httpUrlToRepo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the snippet.
     */
    public SnippetCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the snippet.
     */
    public SnippetCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the snippet was imported.
     */
    public SnippetCgBuilder imported() {
        return $_field("imported");
    }

    /**
     * Indicates whether the snippet was imported.
     */
    public SnippetCgBuilder imported(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imported", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import source of the snippet.
     */
    public SnippetCgBuilder importedFrom() {
        return $_field("importedFrom");
    }

    /**
     * Import source of the snippet.
     */
    public SnippetCgBuilder importedFrom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importedFrom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public SnippetCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public SnippetCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public SnippetCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public SnippetCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Project the snippet is associated with.
     */
    public SnippetCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the snippet is associated with.
     */
    public SnippetCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the snippet is associated with.
     */
    public SnippetCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the snippet is associated with.
     */
    public SnippetCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw URL of the snippet.
     */
    public SnippetCgBuilder rawUrl() {
        return $_field("rawUrl");
    }

    /**
     * Raw URL of the snippet.
     */
    public SnippetCgBuilder rawUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SSH URL to the snippet repository.
     */
    public SnippetCgBuilder sshUrlToRepo() {
        return $_field("sshUrlToRepo");
    }

    /**
     * SSH URL to the snippet repository.
     */
    public SnippetCgBuilder sshUrlToRepo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sshUrlToRepo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the snippet.
     */
    public SnippetCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the snippet.
     */
    public SnippetCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`.
     */
    public SnippetCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`.
     */
    public SnippetCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the snippet was updated.
     */
    public SnippetCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the snippet was updated.
     */
    public SnippetCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public SnippetCgBuilder userPermissions(Consumer<SnippetPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new SnippetPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public SnippetCgBuilder userPermissions(SnippetPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public SnippetCgBuilder userPermissions(Consumer<SnippetPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new SnippetPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public SnippetCgBuilder userPermissions(SnippetPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility Level of the snippet.
     */
    public SnippetCgBuilder visibilityLevel() {
        return $_field("visibilityLevel");
    }

    /**
     * Visibility Level of the snippet.
     */
    public SnippetCgBuilder visibilityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibilityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the snippet.
     */
    public SnippetCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the snippet.
     */
    public SnippetCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>blobs</code>. The required ones are always parameters of the method.
     */
    public static class BlobsArgs extends CgFieldBuilder<BlobsArgs> {

        public BlobsArgs $_addAllArgs() {
            $_arg("paths");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Paths of the blobs.
         */
        public BlobsArgs paths() {
            return $_arg("paths");
        }

        /**
         * Paths of the blobs.
         */
        public BlobsArgs paths(Consumer<CgArgBuilder> options) {
            return $_arg("paths", options);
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
     * Arguments of <code>commenters</code>. The required ones are always parameters of the method.
     */
    public static class CommentersArgs extends CgFieldBuilder<CommentersArgs> {

        public CommentersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>discussions</code>. The required ones are always parameters of the method.
     */
    public static class DiscussionsArgs extends CgFieldBuilder<DiscussionsArgs> {

        public DiscussionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>notes</code>. The required ones are always parameters of the method.
     */
    public static class NotesArgs extends CgFieldBuilder<NotesArgs> {

        public NotesArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter() {
            return $_arg("filter");
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
