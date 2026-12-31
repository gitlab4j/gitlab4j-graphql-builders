package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Edge kind in the Orbit schema.
 */
public class OrbitSchemaEdgeCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeCgBuilder> {

    public OrbitSchemaEdgeCgBuilder() {
        super("OrbitSchemaEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaEdgeCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        return this;
    }

    /**
     * Description of the edge kind.
     */
    public OrbitSchemaEdgeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the edge kind.
     */
    public OrbitSchemaEdgeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pairs of node kinds that the edge kind connects.
     */
    public OrbitSchemaEdgeCgBuilder endpoints(Consumer<OrbitSchemaEdgeEndpointConnectionCgBuilder> selection) {
        return $_field("endpoints", new OrbitSchemaEdgeEndpointConnectionCgBuilder(), selection);
    }

    /**
     * Pairs of node kinds that the edge kind connects.
     */
    public OrbitSchemaEdgeCgBuilder endpoints(OrbitSchemaEdgeEndpointConnectionCgBuilder selection) {
        return $_field("endpoints", selection);
    }

    /**
     * Pairs of node kinds that the edge kind connects.
     */
    public OrbitSchemaEdgeCgBuilder endpoints(Consumer<OrbitSchemaEdgeEndpointConnectionCgBuilder> selection, Consumer<EndpointsArgs> options) {
        return $_field("endpoints", new OrbitSchemaEdgeEndpointConnectionCgBuilder(), selection, new EndpointsArgs(), options);
    }

    /**
     * Pairs of node kinds that the edge kind connects.
     */
    public OrbitSchemaEdgeCgBuilder endpoints(OrbitSchemaEdgeEndpointConnectionCgBuilder selection, Consumer<EndpointsArgs> options) {
        return $_field("endpoints", selection, new EndpointsArgs(), options);
    }

    /**
     * Name of the edge kind. Queries use it as the relationship type.
     */
    public OrbitSchemaEdgeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the edge kind. Queries use it as the relationship type.
     */
    public OrbitSchemaEdgeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>endpoints</code>. The required ones are always parameters of the method.
     */
    public static class EndpointsArgs extends CgFieldBuilder<EndpointsArgs> {

        public EndpointsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EndpointsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EndpointsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EndpointsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EndpointsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EndpointsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EndpointsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EndpointsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EndpointsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
