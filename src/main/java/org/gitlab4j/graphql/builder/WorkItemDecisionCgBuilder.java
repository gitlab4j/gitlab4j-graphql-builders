package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a decision recorded in the decision log of a work item.
 */
public class WorkItemDecisionCgBuilder extends CgTypeBuilder<WorkItemDecisionCgBuilder> {

    public WorkItemDecisionCgBuilder() {
        super("WorkItemDecision");
    }

    /**
     * Timestamp when the decision was archived. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder archivedAt() {
        return $_field("archivedAt");
    }

    /**
     * Timestamp when the decision was archived. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder archivedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archivedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who raised the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who raised the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who raised the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who raised the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Context of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Context of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the originating discussion thread. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder discussionId() {
        return $_field("discussionId");
    }

    /**
     * Global ID of the originating discussion thread. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder discussionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the comment that resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder noteUrl() {
        return $_field("noteUrl");
    }

    /**
     * URL of the comment that resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder noteUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Candidate options of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder options(Consumer<WorkItemDecisionOptionConnectionCgBuilder> selection) {
        return $_field("options", new WorkItemDecisionOptionConnectionCgBuilder(), selection);
    }

    /**
     * Candidate options of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder options(WorkItemDecisionOptionConnectionCgBuilder selection) {
        return $_field("options", selection);
    }

    /**
     * Candidate options of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder options(Consumer<WorkItemDecisionOptionConnectionCgBuilder> selection, Consumer<OptionsArgs> options) {
        return $_field("options", new WorkItemDecisionOptionConnectionCgBuilder(), selection, new OptionsArgs(), options);
    }

    /**
     * Candidate options of the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder options(WorkItemDecisionOptionConnectionCgBuilder selection, Consumer<OptionsArgs> options) {
        return $_field("options", selection, new OptionsArgs(), options);
    }

    /**
     * Reasoning given when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolutionRationale() {
        return $_field("resolutionRationale");
    }

    /**
     * Reasoning given when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolutionRationale(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolutionRationale", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp when the decision was resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the comment that resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvingNoteId() {
        return $_field("resolvingNoteId");
    }

    /**
     * Global ID of the comment that resolved the decision. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder resolvingNoteId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvingNoteId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the comment, discussion, or external resource that prompted the decision. Present only on manually created decisions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder sourceLink() {
        return $_field("sourceLink");
    }

    /**
     * URL of the comment, discussion, or external resource that prompted the decision. Present only on manually created decisions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder sourceLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the decision. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the decision. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Question being decided. May be absent for decisions recorded as already resolved at creation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder title() {
        return $_field("title");
    }

    /**
     * Question being decided. May be absent for decisions recorded as already resolved at creation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemDecisionCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>options</code>. The required ones are always parameters of the method.
     */
    public static class OptionsArgs extends CgFieldBuilder<OptionsArgs> {

        public OptionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OptionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OptionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OptionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OptionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OptionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OptionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OptionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OptionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
