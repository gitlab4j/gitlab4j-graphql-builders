package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NoteableInterfaceCgBuilder extends CgTypeBuilder<NoteableInterfaceCgBuilder> {

    public NoteableInterfaceCgBuilder() {
        super("NoteableInterface");
    }

    /**
     * All commenters on the noteable.
     */
    public NoteableInterfaceCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public NoteableInterfaceCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public NoteableInterfaceCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public NoteableInterfaceCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public NoteableInterfaceCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public NoteableInterfaceCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public NoteableInterfaceCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public NoteableInterfaceCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public NoteableInterfaceCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public NoteableInterfaceCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public NoteableInterfaceCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public NoteableInterfaceCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    public NoteableInterfaceCgBuilder $_onAlertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_on(new AlertManagementAlertCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onAlertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onBoardEpic(Consumer<BoardEpicCgBuilder> selection) {
        return $_on(new BoardEpicCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onBoardEpic(BoardEpicCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onCommit(Consumer<CommitCgBuilder> selection) {
        return $_on(new CommitCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onCommit(CommitCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onCountableVulnerability(Consumer<CountableVulnerabilityCgBuilder> selection) {
        return $_on(new CountableVulnerabilityCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onCountableVulnerability(CountableVulnerabilityCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onEpicIssue(Consumer<EpicIssueCgBuilder> selection) {
        return $_on(new EpicIssueCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onEpicIssue(EpicIssueCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onProjectComplianceViolation(Consumer<ProjectComplianceViolationCgBuilder> selection) {
        return $_on(new ProjectComplianceViolationCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onProjectComplianceViolation(ProjectComplianceViolationCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onSnippet(Consumer<SnippetCgBuilder> selection) {
        return $_on(new SnippetCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onSnippet(SnippetCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onVulnerability(Consumer<VulnerabilityCgBuilder> selection) {
        return $_on(new VulnerabilityCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onVulnerability(VulnerabilityCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableInterfaceCgBuilder $_onWikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_on(new WikiPageCgBuilder(), selection);
    }

    public NoteableInterfaceCgBuilder $_onWikiPage(WikiPageCgBuilder selection) {
        return $_on(selection);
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
