package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an epic board
 */
public class EpicBoardCgBuilder extends CgTypeBuilder<EpicBoardCgBuilder> {

    public EpicBoardCgBuilder() {
        super("EpicBoard");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicBoardCgBuilder $_addAllFields() {
        $_field("displayColors");
        $_field("hideBacklogList");
        $_field("hideClosedList");
        $_field("id");
        $_field("name");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Whether or not display epic colors.
     */
    public EpicBoardCgBuilder displayColors() {
        return $_field("displayColors");
    }

    /**
     * Whether or not display epic colors.
     */
    public EpicBoardCgBuilder displayColors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displayColors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not backlog list is hidden.
     */
    public EpicBoardCgBuilder hideBacklogList() {
        return $_field("hideBacklogList");
    }

    /**
     * Whether or not backlog list is hidden.
     */
    public EpicBoardCgBuilder hideBacklogList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hideBacklogList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not closed list is hidden.
     */
    public EpicBoardCgBuilder hideClosedList() {
        return $_field("hideClosedList");
    }

    /**
     * Whether or not closed list is hidden.
     */
    public EpicBoardCgBuilder hideClosedList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hideClosedList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the epic board.
     */
    public EpicBoardCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the epic board.
     */
    public EpicBoardCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels of the board.
     */
    public EpicBoardCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels of the board.
     */
    public EpicBoardCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels of the board.
     */
    public EpicBoardCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels of the board.
     */
    public EpicBoardCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Epic board lists.
     */
    public EpicBoardCgBuilder lists(Consumer<EpicListConnectionCgBuilder> selection) {
        return $_field("lists", new EpicListConnectionCgBuilder(), selection);
    }

    /**
     * Epic board lists.
     */
    public EpicBoardCgBuilder lists(EpicListConnectionCgBuilder selection) {
        return $_field("lists", selection);
    }

    /**
     * Epic board lists.
     */
    public EpicBoardCgBuilder lists(Consumer<EpicListConnectionCgBuilder> selection, Consumer<ListsArgs> options) {
        return $_field("lists", new EpicListConnectionCgBuilder(), selection, new ListsArgs(), options);
    }

    /**
     * Epic board lists.
     */
    public EpicBoardCgBuilder lists(EpicListConnectionCgBuilder selection, Consumer<ListsArgs> options) {
        return $_field("lists", selection, new ListsArgs(), options);
    }

    /**
     * Name of the epic board.
     */
    public EpicBoardCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the epic board.
     */
    public EpicBoardCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the epic board.
     */
    public EpicBoardCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the epic board.
     */
    public EpicBoardCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the epic board.
     */
    public EpicBoardCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the epic board.
     */
    public EpicBoardCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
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
            $_arg("epicFilters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Find an epic board list by ID.
         */
        public ListsArgs id() {
            return $_arg("id");
        }

        /**
         * Find an epic board list by ID.
         */
        public ListsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public ListsArgs epicFilters() {
            return $_arg("epicFilters");
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public ListsArgs epicFilters(Consumer<EpicFiltersCgBuilder> selection) {
            return $_arg("epicFilters", new EpicFiltersCgBuilder(), selection);
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public ListsArgs epicFilters(Consumer<EpicFiltersCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("epicFilters", new EpicFiltersCgBuilder(), selection, options);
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
