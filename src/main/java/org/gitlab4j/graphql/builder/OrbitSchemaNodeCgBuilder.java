package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Node kind in the Orbit schema.
 */
public class OrbitSchemaNodeCgBuilder extends CgTypeBuilder<OrbitSchemaNodeCgBuilder> {

    public OrbitSchemaNodeCgBuilder() {
        super("OrbitSchemaNode");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaNodeCgBuilder $_addAllFields() {
        $_field("description");
        $_field("labelProperty");
        $_field("name");
        $_field("primaryKey");
        return this;
    }

    /**
     * Description of the node kind.
     */
    public OrbitSchemaNodeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the node kind.
     */
    public OrbitSchemaNodeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How to draw nodes of the kind.
     */
    public OrbitSchemaNodeCgBuilder display(Consumer<OrbitSchemaDisplayCgBuilder> selection) {
        return $_field("display", new OrbitSchemaDisplayCgBuilder(), selection);
    }

    /**
     * How to draw nodes of the kind.
     */
    public OrbitSchemaNodeCgBuilder display(OrbitSchemaDisplayCgBuilder selection) {
        return $_field("display", selection);
    }

    /**
     * How to draw nodes of the kind.
     */
    public OrbitSchemaNodeCgBuilder display(Consumer<OrbitSchemaDisplayCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("display", new OrbitSchemaDisplayCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How to draw nodes of the kind.
     */
    public OrbitSchemaNodeCgBuilder display(OrbitSchemaDisplayCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("display", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Domain of the node kind.
     */
    public OrbitSchemaNodeCgBuilder domain(Consumer<OrbitSchemaDomainCgBuilder> selection) {
        return $_field("domain", new OrbitSchemaDomainCgBuilder(), selection);
    }

    /**
     * Domain of the node kind.
     */
    public OrbitSchemaNodeCgBuilder domain(OrbitSchemaDomainCgBuilder selection) {
        return $_field("domain", selection);
    }

    /**
     * Domain of the node kind.
     */
    public OrbitSchemaNodeCgBuilder domain(Consumer<OrbitSchemaDomainCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domain", new OrbitSchemaDomainCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Domain of the node kind.
     */
    public OrbitSchemaNodeCgBuilder domain(OrbitSchemaDomainCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("domain", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Property to show as the label of a node.
     */
    public OrbitSchemaNodeCgBuilder labelProperty() {
        return $_field("labelProperty");
    }

    /**
     * Property to show as the label of a node.
     */
    public OrbitSchemaNodeCgBuilder labelProperty(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labelProperty", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the node kind. Queries use it as the node label.
     */
    public OrbitSchemaNodeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the node kind. Queries use it as the node label.
     */
    public OrbitSchemaNodeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Property that identifies a node.
     */
    public OrbitSchemaNodeCgBuilder primaryKey() {
        return $_field("primaryKey");
    }

    /**
     * Property that identifies a node.
     */
    public OrbitSchemaNodeCgBuilder primaryKey(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("primaryKey", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Properties of the node kind.
     */
    public OrbitSchemaNodeCgBuilder properties(Consumer<OrbitSchemaPropertyConnectionCgBuilder> selection) {
        return $_field("properties", new OrbitSchemaPropertyConnectionCgBuilder(), selection);
    }

    /**
     * Properties of the node kind.
     */
    public OrbitSchemaNodeCgBuilder properties(OrbitSchemaPropertyConnectionCgBuilder selection) {
        return $_field("properties", selection);
    }

    /**
     * Properties of the node kind.
     */
    public OrbitSchemaNodeCgBuilder properties(Consumer<OrbitSchemaPropertyConnectionCgBuilder> selection, Consumer<PropertiesArgs> options) {
        return $_field("properties", new OrbitSchemaPropertyConnectionCgBuilder(), selection, new PropertiesArgs(), options);
    }

    /**
     * Properties of the node kind.
     */
    public OrbitSchemaNodeCgBuilder properties(OrbitSchemaPropertyConnectionCgBuilder selection, Consumer<PropertiesArgs> options) {
        return $_field("properties", selection, new PropertiesArgs(), options);
    }

    /**
     * Arguments of <code>properties</code>. The required ones are always parameters of the method.
     */
    public static class PropertiesArgs extends CgFieldBuilder<PropertiesArgs> {

        public PropertiesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PropertiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PropertiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PropertiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PropertiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PropertiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PropertiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PropertiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PropertiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
