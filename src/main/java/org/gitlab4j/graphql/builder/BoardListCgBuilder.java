package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a list for an issue board
 */
public class BoardListCgBuilder extends CgTypeBuilder<BoardListCgBuilder> {

    public BoardListCgBuilder() {
        super("BoardList");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardListCgBuilder $_addAllFields() {
        $_field("collapsed");
        $_field("id", "ListID");
        $_field("issuesCount");
        $_field("limitMetric");
        $_field("listType");
        $_field("maxIssueCount");
        $_field("maxIssueWeight");
        $_field("position");
        $_field("title");
        $_field("totalIssueWeight");
        return this;
    }

    /**
     * Assignee in the list.
     */
    public BoardListCgBuilder assignee(Consumer<UserCoreCgBuilder> selection) {
        return $_field("assignee", new UserCoreCgBuilder(), selection);
    }

    /**
     * Assignee in the list.
     */
    public BoardListCgBuilder assignee(UserCoreCgBuilder selection) {
        return $_field("assignee", selection);
    }

    /**
     * Assignee in the list.
     */
    public BoardListCgBuilder assignee(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assignee in the list.
     */
    public BoardListCgBuilder assignee(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the list is collapsed for the user.
     */
    public BoardListCgBuilder collapsed() {
        return $_field("collapsed");
    }

    /**
     * Indicates if the list is collapsed for the user.
     */
    public BoardListCgBuilder collapsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collapsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (global ID) of the list.
     */
    public BoardListCgBuilder id() {
        return $_field("id", "ListID");
    }

    /**
     * ID (global ID) of the list.
     */
    public BoardListCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", "ListID", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board issues.
     */
    public BoardListCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Board issues.
     */
    public BoardListCgBuilder issues(IssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * Board issues.
     */
    public BoardListCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * Board issues.
     */
    public BoardListCgBuilder issues(IssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Count of issues in the list.
     */
    public BoardListCgBuilder issuesCount() {
        return $_field("issuesCount");
    }

    /**
     * Count of issues in the list.
     */
    public BoardListCgBuilder issuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration of the list.
     */
    public BoardListCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Iteration of the list.
     */
    public BoardListCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Iteration of the list.
     */
    public BoardListCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration of the list.
     */
    public BoardListCgBuilder iteration(IterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label of the list.
     */
    public BoardListCgBuilder label(Consumer<LabelCgBuilder> selection) {
        return $_field("label", new LabelCgBuilder(), selection);
    }

    /**
     * Label of the list.
     */
    public BoardListCgBuilder label(LabelCgBuilder selection) {
        return $_field("label", selection);
    }

    /**
     * Label of the list.
     */
    public BoardListCgBuilder label(Consumer<LabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new LabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label of the list.
     */
    public BoardListCgBuilder label(LabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current limit metric for the list.
     */
    public BoardListCgBuilder limitMetric() {
        return $_field("limitMetric");
    }

    /**
     * Current limit metric for the list.
     */
    public BoardListCgBuilder limitMetric(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limitMetric", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the list.
     */
    public BoardListCgBuilder listType() {
        return $_field("listType");
    }

    /**
     * Type of the list.
     */
    public BoardListCgBuilder listType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("listType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of issues in the list.
     */
    public BoardListCgBuilder maxIssueCount() {
        return $_field("maxIssueCount");
    }

    /**
     * Maximum number of issues in the list.
     */
    public BoardListCgBuilder maxIssueCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxIssueCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum weight of issues in the list.
     */
    public BoardListCgBuilder maxIssueWeight() {
        return $_field("maxIssueWeight");
    }

    /**
     * Maximum weight of issues in the list.
     */
    public BoardListCgBuilder maxIssueWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxIssueWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the list.
     */
    public BoardListCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Milestone of the list.
     */
    public BoardListCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone of the list.
     */
    public BoardListCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the list.
     */
    public BoardListCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of list within the board.
     */
    public BoardListCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of list within the board.
     */
    public BoardListCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the list. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardListCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Status of the list. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardListCgBuilder status(WorkItemStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status of the list. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardListCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the list. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardListCgBuilder status(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the list.
     */
    public BoardListCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the list.
     */
    public BoardListCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weight of all issues in the list, encoded as a string.
     */
    public BoardListCgBuilder totalIssueWeight() {
        return $_field("totalIssueWeight");
    }

    /**
     * Total weight of all issues in the list, encoded as a string.
     */
    public BoardListCgBuilder totalIssueWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalIssueWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>issues</code>. The required ones are always parameters of the method.
     */
    public static class IssuesArgs extends CgFieldBuilder<IssuesArgs> {

        public IssuesArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when selecting issues in the board list.
         */
        public IssuesArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when selecting issues in the board list.
         */
        public IssuesArgs filters(Consumer<BoardIssueInputCgBuilder> selection) {
            return $_arg("filters", new BoardIssueInputCgBuilder(), selection);
        }

        /**
         * Filters applied when selecting issues in the board list.
         */
        public IssuesArgs filters(Consumer<BoardIssueInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new BoardIssueInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
