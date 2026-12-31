package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Node kinds and edge kinds that the current user can query in Orbit.
 */
public class OrbitSchemaCgBuilder extends CgTypeBuilder<OrbitSchemaCgBuilder> {

    public OrbitSchemaCgBuilder() {
        super("OrbitSchema");
    }

    /**
     * Edge kinds.
     */
    public OrbitSchemaCgBuilder edges(Consumer<OrbitSchemaEdgeConnectionCgBuilder> selection) {
        return $_field("edges", new OrbitSchemaEdgeConnectionCgBuilder(), selection);
    }

    /**
     * Edge kinds.
     */
    public OrbitSchemaCgBuilder edges(OrbitSchemaEdgeConnectionCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * Edge kinds.
     */
    public OrbitSchemaCgBuilder edges(Consumer<OrbitSchemaEdgeConnectionCgBuilder> selection, Consumer<EdgesArgs> options) {
        return $_field("edges", new OrbitSchemaEdgeConnectionCgBuilder(), selection, new EdgesArgs(), options);
    }

    /**
     * Edge kinds.
     */
    public OrbitSchemaCgBuilder edges(OrbitSchemaEdgeConnectionCgBuilder selection, Consumer<EdgesArgs> options) {
        return $_field("edges", selection, new EdgesArgs(), options);
    }

    /**
     * Node kinds.
     */
    public OrbitSchemaCgBuilder nodes(Consumer<OrbitSchemaNodeConnectionCgBuilder> selection) {
        return $_field("nodes", new OrbitSchemaNodeConnectionCgBuilder(), selection);
    }

    /**
     * Node kinds.
     */
    public OrbitSchemaCgBuilder nodes(OrbitSchemaNodeConnectionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * Node kinds.
     */
    public OrbitSchemaCgBuilder nodes(Consumer<OrbitSchemaNodeConnectionCgBuilder> selection, Consumer<NodesArgs> options) {
        return $_field("nodes", new OrbitSchemaNodeConnectionCgBuilder(), selection, new NodesArgs(), options);
    }

    /**
     * Node kinds.
     */
    public OrbitSchemaCgBuilder nodes(OrbitSchemaNodeConnectionCgBuilder selection, Consumer<NodesArgs> options) {
        return $_field("nodes", selection, new NodesArgs(), options);
    }

    /**
     * Arguments of <code>edges</code>. The required ones are always parameters of the method.
     */
    public static class EdgesArgs extends CgFieldBuilder<EdgesArgs> {

        public EdgesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EdgesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EdgesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EdgesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EdgesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EdgesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EdgesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EdgesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EdgesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>nodes</code>. The required ones are always parameters of the method.
     */
    public static class NodesArgs extends CgFieldBuilder<NodesArgs> {

        public NodesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NodesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NodesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NodesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NodesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NodesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NodesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NodesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NodesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
