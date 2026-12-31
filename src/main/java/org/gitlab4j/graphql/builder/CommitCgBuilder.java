package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommitCgBuilder extends CgTypeBuilder<CommitCgBuilder> {

    public CommitCgBuilder() {
        super("Commit");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommitCgBuilder $_addAllFields() {
        $_field("authorEmail");
        $_field("authorGravatar");
        $_field("authorName");
        $_field("authoredDate");
        $_field("committedDate");
        $_field("committerEmail");
        $_field("committerName");
        $_field("description");
        $_field("descriptionHtml");
        $_field("fullTitle");
        $_field("fullTitleHtml");
        $_field("hasAgentSession");
        $_field("id");
        $_field("message");
        $_field("name");
        $_field("parentSha");
        $_field("sha");
        $_field("shortId");
        $_field("signatureHtml");
        $_field("tags");
        $_field("title");
        $_field("titleHtml");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Author of the commit.
     */
    public CommitCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the commit.
     */
    public CommitCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the commit.
     */
    public CommitCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the commit.
     */
    public CommitCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit author's email.
     */
    public CommitCgBuilder authorEmail() {
        return $_field("authorEmail");
    }

    /**
     * Commit author's email.
     */
    public CommitCgBuilder authorEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit authors gravatar.
     */
    public CommitCgBuilder authorGravatar() {
        return $_field("authorGravatar");
    }

    /**
     * Commit authors gravatar.
     */
    public CommitCgBuilder authorGravatar(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorGravatar", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit authors name.
     */
    public CommitCgBuilder authorName() {
        return $_field("authorName");
    }

    /**
     * Commit authors name.
     */
    public CommitCgBuilder authorName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the commit was authored.
     */
    public CommitCgBuilder authoredDate() {
        return $_field("authoredDate");
    }

    /**
     * Timestamp of when the commit was authored.
     */
    public CommitCgBuilder authoredDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authoredDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public CommitCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public CommitCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public CommitCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public CommitCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Timestamp of when the commit was committed.
     */
    public CommitCgBuilder committedDate() {
        return $_field("committedDate");
    }

    /**
     * Timestamp of when the commit was committed.
     */
    public CommitCgBuilder committedDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("committedDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email of the committer.
     */
    public CommitCgBuilder committerEmail() {
        return $_field("committerEmail");
    }

    /**
     * Email of the committer.
     */
    public CommitCgBuilder committerEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("committerEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the committer.
     */
    public CommitCgBuilder committerName() {
        return $_field("committerName");
    }

    /**
     * Name of the committer.
     */
    public CommitCgBuilder committerName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("committerName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the commit message.
     */
    public CommitCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the commit message.
     */
    public CommitCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public CommitCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public CommitCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStats(Consumer<DiffStatsCgBuilder> selection) {
        return $_field("diffStats", new DiffStatsCgBuilder(), selection);
    }

    /**
     * Details about which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStats(DiffStatsCgBuilder selection) {
        return $_field("diffStats", selection);
    }

    /**
     * Details about which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStats(Consumer<DiffStatsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStats", new DiffStatsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStats(DiffStatsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStats", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStatsSummary(Consumer<DiffStatsSummaryCgBuilder> selection) {
        return $_field("diffStatsSummary", new DiffStatsSummaryCgBuilder(), selection);
    }

    /**
     * Summary of which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStatsSummary(DiffStatsSummaryCgBuilder selection) {
        return $_field("diffStatsSummary", selection);
    }

    /**
     * Summary of which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStatsSummary(Consumer<DiffStatsSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStatsSummary", new DiffStatsSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of which files were changed in the commit. This field can only be resolved for 10 commits in any single request.
     */
    public CommitCgBuilder diffStatsSummary(DiffStatsSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStatsSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diffs contained within the commit. This field can only be resolved for 10 diffs in any single request.
     */
    public CommitCgBuilder diffs(Consumer<DiffCgBuilder> selection) {
        return $_field("diffs", new DiffCgBuilder(), selection);
    }

    /**
     * Diffs contained within the commit. This field can only be resolved for 10 diffs in any single request.
     */
    public CommitCgBuilder diffs(DiffCgBuilder selection) {
        return $_field("diffs", selection);
    }

    /**
     * Diffs contained within the commit. This field can only be resolved for 10 diffs in any single request.
     */
    public CommitCgBuilder diffs(Consumer<DiffCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffs", new DiffCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diffs contained within the commit. This field can only be resolved for 10 diffs in any single request.
     */
    public CommitCgBuilder diffs(DiffCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public CommitCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public CommitCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public CommitCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public CommitCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Full title of the commit message.
     */
    public CommitCgBuilder fullTitle() {
        return $_field("fullTitle");
    }

    /**
     * Full title of the commit message.
     */
    public CommitCgBuilder fullTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `full_title`
     */
    public CommitCgBuilder fullTitleHtml() {
        return $_field("fullTitleHtml");
    }

    /**
     * HTML rendering of `full_title`
     */
    public CommitCgBuilder fullTitleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullTitleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the commit was authored during a GitLab Duo Agent Platform flow.
     */
    public CommitCgBuilder hasAgentSession() {
        return $_field("hasAgentSession");
    }

    /**
     * Indicates the commit was authored during a GitLab Duo Agent Platform flow.
     */
    public CommitCgBuilder hasAgentSession(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasAgentSession", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (global ID) of the commit.
     */
    public CommitCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID (global ID) of the commit.
     */
    public CommitCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest pipeline that determines the commit CI status. Excludes dangling pipelines, such as security policy scans, that do not affect the commit CI status.
     */
    public CommitCgBuilder latestPipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("latestPipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Latest pipeline that determines the commit CI status. Excludes dangling pipelines, such as security policy scans, that do not affect the commit CI status.
     */
    public CommitCgBuilder latestPipeline(PipelineCgBuilder selection) {
        return $_field("latestPipeline", selection);
    }

    /**
     * Latest pipeline that determines the commit CI status. Excludes dangling pipelines, such as security policy scans, that do not affect the commit CI status.
     */
    public CommitCgBuilder latestPipeline(Consumer<PipelineCgBuilder> selection, Consumer<LatestPipelineArgs> options) {
        return $_field("latestPipeline", new PipelineCgBuilder(), selection, new LatestPipelineArgs(), options);
    }

    /**
     * Latest pipeline that determines the commit CI status. Excludes dangling pipelines, such as security policy scans, that do not affect the commit CI status.
     */
    public CommitCgBuilder latestPipeline(PipelineCgBuilder selection, Consumer<LatestPipelineArgs> options) {
        return $_field("latestPipeline", selection, new LatestPipelineArgs(), options);
    }

    /**
     * Raw commit message.
     */
    public CommitCgBuilder message() {
        return $_field("message");
    }

    /**
     * Raw commit message.
     */
    public CommitCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public CommitCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public CommitCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public CommitCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public CommitCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public CommitCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public CommitCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * SHA ID of the first parent.
     */
    public CommitCgBuilder parentSha() {
        return $_field("parentSha");
    }

    /**
     * SHA ID of the first parent.
     */
    public CommitCgBuilder parentSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipelines of the commit ordered latest first.
     */
    public CommitCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines of the commit ordered latest first.
     */
    public CommitCgBuilder pipelines(PipelineConnectionCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Pipelines of the commit ordered latest first.
     */
    public CommitCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Pipelines of the commit ordered latest first.
     */
    public CommitCgBuilder pipelines(PipelineConnectionCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * SHA1 ID of the commit.
     */
    public CommitCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA1 ID of the commit.
     */
    public CommitCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short SHA1 ID of the commit.
     */
    public CommitCgBuilder shortId() {
        return $_field("shortId");
    }

    /**
     * Short SHA1 ID of the commit.
     */
    public CommitCgBuilder shortId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shortId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Signature of the commit.
     */
    public CommitCgBuilder signature(Consumer<CommitSignatureCgBuilder> selection) {
        return $_field("signature", new CommitSignatureCgBuilder(), selection);
    }

    /**
     * Signature of the commit.
     */
    public CommitCgBuilder signature(CommitSignatureCgBuilder selection) {
        return $_field("signature", selection);
    }

    /**
     * Signature of the commit.
     */
    public CommitCgBuilder signature(Consumer<CommitSignatureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signature", new CommitSignatureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Signature of the commit.
     */
    public CommitCgBuilder signature(CommitSignatureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signature", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rendered HTML of the commit signature.
     */
    public CommitCgBuilder signatureHtml() {
        return $_field("signatureHtml");
    }

    /**
     * Rendered HTML of the commit signature.
     */
    public CommitCgBuilder signatureHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signatureHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tag names pointing to the commit.
     */
    public CommitCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tag names pointing to the commit.
     */
    public CommitCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the commit message.
     */
    public CommitCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the commit message.
     */
    public CommitCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public CommitCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public CommitCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the commit.
     */
    public CommitCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the commit.
     */
    public CommitCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the commit.
     */
    public CommitCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the commit.
     */
    public CommitCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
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
     * Arguments of <code>latestPipeline</code>. The required ones are always parameters of the method.
     */
    public static class LatestPipelineArgs extends CgFieldBuilder<LatestPipelineArgs> {

        public LatestPipelineArgs $_addAllArgs() {
            $_arg("ref");
            return this;
        }

        /**
         * Ref to scope the pipeline to. When provided, returns the latest pipeline for the commit on that ref; otherwise the latest pipeline for the commit across all refs.
         */
        public LatestPipelineArgs ref() {
            return $_arg("ref");
        }

        /**
         * Ref to scope the pipeline to. When provided, returns the latest pipeline for the commit on that ref; otherwise the latest pipeline for the commit across all refs.
         */
        public LatestPipelineArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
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
     * Arguments of <code>pipelines</code>. The required ones are always parameters of the method.
     */
    public static class PipelinesArgs extends CgFieldBuilder<PipelinesArgs> {

        public PipelinesArgs $_addAllArgs() {
            $_arg("status");
            $_arg("scope");
            $_arg("ref");
            $_arg("refType");
            $_arg("sha");
            $_arg("source");
            $_arg("ids");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("username");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope() {
            return $_arg("scope");
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope(Consumer<CgArgBuilder> options) {
            return $_arg("scope", options);
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha() {
            return $_arg("sha");
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source() {
            return $_arg("source");
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username() {
            return $_arg("username");
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
