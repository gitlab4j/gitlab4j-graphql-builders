package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a project or group issue board
 */
public class BoardCgBuilder extends CgTypeBuilder<BoardCgBuilder> {

    public BoardCgBuilder() {
        super("Board");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("hideBacklogList");
        $_field("hideClosedList");
        $_field("id", "BoardID");
        $_field("name");
        $_field("updatedAt");
        $_field("webPath");
        $_field("webUrl");
        $_field("weight");
        return this;
    }

    /**
     * Board assignee.
     */
    public BoardCgBuilder assignee(Consumer<UserCoreCgBuilder> selection) {
        return $_field("assignee", new UserCoreCgBuilder(), selection);
    }

    /**
     * Board assignee.
     */
    public BoardCgBuilder assignee(UserCoreCgBuilder selection) {
        return $_field("assignee", selection);
    }

    /**
     * Board assignee.
     */
    public BoardCgBuilder assignee(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board assignee.
     */
    public BoardCgBuilder assignee(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignee", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the board was created.
     */
    public BoardCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the board was created.
     */
    public BoardCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epics associated with board issues.
     */
    public BoardCgBuilder epics(Consumer<BoardEpicConnectionCgBuilder> selection) {
        return $_field("epics", new BoardEpicConnectionCgBuilder(), selection);
    }

    /**
     * Epics associated with board issues.
     */
    public BoardCgBuilder epics(BoardEpicConnectionCgBuilder selection) {
        return $_field("epics", selection);
    }

    /**
     * Epics associated with board issues.
     */
    public BoardCgBuilder epics(Consumer<BoardEpicConnectionCgBuilder> selection, Consumer<EpicsArgs> options) {
        return $_field("epics", new BoardEpicConnectionCgBuilder(), selection, new EpicsArgs(), options);
    }

    /**
     * Epics associated with board issues.
     */
    public BoardCgBuilder epics(BoardEpicConnectionCgBuilder selection, Consumer<EpicsArgs> options) {
        return $_field("epics", selection, new EpicsArgs(), options);
    }

    /**
     * Whether or not backlog list is hidden.
     */
    public BoardCgBuilder hideBacklogList() {
        return $_field("hideBacklogList");
    }

    /**
     * Whether or not backlog list is hidden.
     */
    public BoardCgBuilder hideBacklogList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hideBacklogList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not closed list is hidden.
     */
    public BoardCgBuilder hideClosedList() {
        return $_field("hideClosedList");
    }

    /**
     * Whether or not closed list is hidden.
     */
    public BoardCgBuilder hideClosedList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hideClosedList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID (global ID) of the board.
     */
    public BoardCgBuilder id() {
        return $_field("id", "BoardID");
    }

    /**
     * ID (global ID) of the board.
     */
    public BoardCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", "BoardID", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board iteration.
     */
    public BoardCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Board iteration.
     */
    public BoardCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Board iteration.
     */
    public BoardCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board iteration.
     */
    public BoardCgBuilder iteration(IterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board iteration cadence.
     */
    public BoardCgBuilder iterationCadence(Consumer<IterationCadenceCgBuilder> selection) {
        return $_field("iterationCadence", new IterationCadenceCgBuilder(), selection);
    }

    /**
     * Board iteration cadence.
     */
    public BoardCgBuilder iterationCadence(IterationCadenceCgBuilder selection) {
        return $_field("iterationCadence", selection);
    }

    /**
     * Board iteration cadence.
     */
    public BoardCgBuilder iterationCadence(Consumer<IterationCadenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iterationCadence", new IterationCadenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board iteration cadence.
     */
    public BoardCgBuilder iterationCadence(IterationCadenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iterationCadence", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels of the board.
     */
    public BoardCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels of the board.
     */
    public BoardCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels of the board.
     */
    public BoardCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels of the board.
     */
    public BoardCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Lists of the board.
     */
    public BoardCgBuilder lists(Consumer<BoardListConnectionCgBuilder> selection) {
        return $_field("lists", new BoardListConnectionCgBuilder(), selection);
    }

    /**
     * Lists of the board.
     */
    public BoardCgBuilder lists(BoardListConnectionCgBuilder selection) {
        return $_field("lists", selection);
    }

    /**
     * Lists of the board.
     */
    public BoardCgBuilder lists(Consumer<BoardListConnectionCgBuilder> selection, Consumer<ListsArgs> options) {
        return $_field("lists", new BoardListConnectionCgBuilder(), selection, new ListsArgs(), options);
    }

    /**
     * Lists of the board.
     */
    public BoardCgBuilder lists(BoardListConnectionCgBuilder selection, Consumer<ListsArgs> options) {
        return $_field("lists", selection, new ListsArgs(), options);
    }

    /**
     * Board milestone.
     */
    public BoardCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Board milestone.
     */
    public BoardCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Board milestone.
     */
    public BoardCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Board milestone.
     */
    public BoardCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the board.
     */
    public BoardCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the board.
     */
    public BoardCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the board was last updated.
     */
    public BoardCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the board was last updated.
     */
    public BoardCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the board.
     */
    public BoardCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the board.
     */
    public BoardCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the board.
     */
    public BoardCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the board.
     */
    public BoardCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight of the board.
     */
    public BoardCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight of the board.
     */
    public BoardCgBuilder weight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>epics</code>. The required ones are always parameters of the method.
     */
    public static class EpicsArgs extends CgFieldBuilder<EpicsArgs> {

        public EpicsArgs $_addAllArgs() {
            $_arg("issueFilters");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when selecting issues on the board.
         */
        public EpicsArgs issueFilters() {
            return $_arg("issueFilters");
        }

        /**
         * Filters applied when selecting issues on the board.
         */
        public EpicsArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection);
        }

        /**
         * Filters applied when selecting issues on the board.
         */
        public EpicsArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection, options);
        }

        /**
         * List epics by sort order.
         */
        public EpicsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List epics by sort order.
         */
        public EpicsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>labels</code>. The required ones are always parameters of the method.
     */
    public static class LabelsArgs extends CgFieldBuilder<LabelsArgs> {

        public LabelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>lists</code>. The required ones are always parameters of the method.
     */
    public static class ListsArgs extends CgFieldBuilder<ListsArgs> {

        public ListsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("issueFilters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Find a list by its global ID.
         */
        public ListsArgs id() {
            return $_arg("id");
        }

        /**
         * Find a list by its global ID.
         */
        public ListsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public ListsArgs issueFilters() {
            return $_arg("issueFilters");
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public ListsArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection);
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public ListsArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ListsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ListsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ListsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ListsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ListsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ListsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ListsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ListsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
