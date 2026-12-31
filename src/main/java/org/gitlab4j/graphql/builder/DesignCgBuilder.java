package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A single design
 */
public class DesignCgBuilder extends CgTypeBuilder<DesignCgBuilder> {

    public DesignCgBuilder() {
        super("Design");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignCgBuilder $_addAllFields() {
        $_field("description");
        $_field("descriptionHtml");
        $_field("event");
        $_field("filename");
        $_field("fullPath");
        $_field("id");
        $_field("image");
        $_field("imageV432x230");
        $_field("imported");
        $_field("importedFrom");
        $_field("name");
        $_field("notesCount");
        $_field("webUrl");
        return this;
    }

    /**
     * All commenters on the noteable.
     */
    public DesignCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public DesignCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public DesignCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public DesignCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public DesignCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public DesignCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public DesignCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public DesignCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Description of the design.
     */
    public DesignCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the design.
     */
    public DesignCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public DesignCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public DesignCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff refs for the design.
     */
    public DesignCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignCgBuilder diffRefs(DiffRefsCgBuilder selection) {
        return $_field("diffRefs", selection);
    }

    /**
     * Diff refs for the design.
     */
    public DesignCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff refs for the design.
     */
    public DesignCgBuilder diffRefs(DiffRefsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public DesignCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public DesignCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public DesignCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public DesignCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignCgBuilder event() {
        return $_field("event");
    }

    /**
     * How the design was changed in the current version.
     */
    public DesignCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filename of the design.
     */
    public DesignCgBuilder filename() {
        return $_field("filename");
    }

    /**
     * Filename of the design.
     */
    public DesignCgBuilder filename(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filename", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path to the design file.
     */
    public DesignCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path to the design file.
     */
    public DesignCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the design.
     */
    public DesignCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the design.
     */
    public DesignCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the full-sized image.
     */
    public DesignCgBuilder image() {
        return $_field("image");
    }

    /**
     * URL of the full-sized image.
     */
    public DesignCgBuilder image(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("image", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignCgBuilder imageV432x230() {
        return $_field("imageV432x230");
    }

    /**
     * The URL of the design resized to fit within the bounds of 432x230. This will be `null` if the image has not been generated
     */
    public DesignCgBuilder imageV432x230(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageV432x230", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the design was imported.
     */
    public DesignCgBuilder imported() {
        return $_field("imported");
    }

    /**
     * Indicates whether the design was imported.
     */
    public DesignCgBuilder imported(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imported", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import source of the design.
     */
    public DesignCgBuilder importedFrom() {
        return $_field("importedFrom");
    }

    /**
     * Import source of the design.
     */
    public DesignCgBuilder importedFrom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importedFrom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the design belongs to.
     */
    public DesignCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public DesignCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public DesignCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public DesignCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public DesignCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public DesignCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public DesignCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignCgBuilder notesCount() {
        return $_field("notesCount");
    }

    /**
     * Total count of user-created notes for the design.
     */
    public DesignCgBuilder notesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the design belongs to.
     */
    public DesignCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the design belongs to.
     */
    public DesignCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All versions related to this design ordered newest first.
     */
    public DesignCgBuilder versions(Consumer<DesignVersionConnectionCgBuilder> selection) {
        return $_field("versions", new DesignVersionConnectionCgBuilder(), selection);
    }

    /**
     * All versions related to this design ordered newest first.
     */
    public DesignCgBuilder versions(DesignVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * All versions related to this design ordered newest first.
     */
    public DesignCgBuilder versions(Consumer<DesignVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new DesignVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * All versions related to this design ordered newest first.
     */
    public DesignCgBuilder versions(DesignVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * URL of the design.
     */
    public DesignCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the design.
     */
    public DesignCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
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
     * Arguments of <code>currentUserTodos</code>. The required ones are always parameters of the method.
     */
    public static class CurrentUserTodosArgs extends CgFieldBuilder<CurrentUserTodosArgs> {

        public CurrentUserTodosArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("state");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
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
