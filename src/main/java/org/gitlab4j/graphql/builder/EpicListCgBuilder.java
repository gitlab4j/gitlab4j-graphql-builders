package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an epic board list
 */
public class EpicListCgBuilder extends CgTypeBuilder<EpicListCgBuilder> {

    public EpicListCgBuilder() {
        super("EpicList");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicListCgBuilder $_addAllFields() {
        $_field("collapsed");
        $_field("id");
        $_field("listType");
        $_field("position");
        $_field("title");
        return this;
    }

    /**
     * Indicates if the list is collapsed for the user.
     */
    public EpicListCgBuilder collapsed() {
        return $_field("collapsed");
    }

    /**
     * Indicates if the list is collapsed for the user.
     */
    public EpicListCgBuilder collapsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collapsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List epics.
     */
    public EpicListCgBuilder epics(Consumer<EpicConnectionCgBuilder> selection) {
        return $_field("epics", new EpicConnectionCgBuilder(), selection);
    }

    /**
     * List epics.
     */
    public EpicListCgBuilder epics(EpicConnectionCgBuilder selection) {
        return $_field("epics", selection);
    }

    /**
     * List epics.
     */
    public EpicListCgBuilder epics(Consumer<EpicConnectionCgBuilder> selection, Consumer<EpicsArgs> options) {
        return $_field("epics", new EpicConnectionCgBuilder(), selection, new EpicsArgs(), options);
    }

    /**
     * List epics.
     */
    public EpicListCgBuilder epics(EpicConnectionCgBuilder selection, Consumer<EpicsArgs> options) {
        return $_field("epics", selection, new EpicsArgs(), options);
    }

    /**
     * Global ID of the board list.
     */
    public EpicListCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the board list.
     */
    public EpicListCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label of the list.
     */
    public EpicListCgBuilder label(Consumer<LabelCgBuilder> selection) {
        return $_field("label", new LabelCgBuilder(), selection);
    }

    /**
     * Label of the list.
     */
    public EpicListCgBuilder label(LabelCgBuilder selection) {
        return $_field("label", selection);
    }

    /**
     * Label of the list.
     */
    public EpicListCgBuilder label(Consumer<LabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new LabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label of the list.
     */
    public EpicListCgBuilder label(LabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the list.
     */
    public EpicListCgBuilder listType() {
        return $_field("listType");
    }

    /**
     * Type of the list.
     */
    public EpicListCgBuilder listType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("listType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic list metatada.
     */
    public EpicListCgBuilder metadata(Consumer<EpicListMetadataCgBuilder> selection) {
        return $_field("metadata", new EpicListMetadataCgBuilder(), selection);
    }

    /**
     * Epic list metatada.
     */
    public EpicListCgBuilder metadata(EpicListMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Epic list metatada.
     */
    public EpicListCgBuilder metadata(Consumer<EpicListMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new EpicListMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic list metatada.
     */
    public EpicListCgBuilder metadata(EpicListMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the list within the board.
     */
    public EpicListCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the list within the board.
     */
    public EpicListCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the list.
     */
    public EpicListCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the list.
     */
    public EpicListCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>epics</code>. The required ones are always parameters of the method.
     */
    public static class EpicsArgs extends CgFieldBuilder<EpicsArgs> {

        public EpicsArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when selecting epics in the board list.
         */
        public EpicsArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when selecting epics in the board list.
         */
        public EpicsArgs filters(Consumer<EpicFiltersCgBuilder> selection) {
            return $_arg("filters", new EpicFiltersCgBuilder(), selection);
        }

        /**
         * Filters applied when selecting epics in the board list.
         */
        public EpicsArgs filters(Consumer<EpicFiltersCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new EpicFiltersCgBuilder(), selection, options);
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
}
