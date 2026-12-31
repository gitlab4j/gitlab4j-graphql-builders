package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupDataTransferCgBuilder extends CgTypeBuilder<GroupDataTransferCgBuilder> {

    public GroupDataTransferCgBuilder() {
        super("GroupDataTransfer");
    }

    /**
     * Data nodes.
     */
    public GroupDataTransferCgBuilder egressNodes(Consumer<EgressNodeConnectionCgBuilder> selection) {
        return $_field("egressNodes", new EgressNodeConnectionCgBuilder(), selection);
    }

    /**
     * Data nodes.
     */
    public GroupDataTransferCgBuilder egressNodes(EgressNodeConnectionCgBuilder selection) {
        return $_field("egressNodes", selection);
    }

    /**
     * Data nodes.
     */
    public GroupDataTransferCgBuilder egressNodes(Consumer<EgressNodeConnectionCgBuilder> selection, Consumer<EgressNodesArgs> options) {
        return $_field("egressNodes", new EgressNodeConnectionCgBuilder(), selection, new EgressNodesArgs(), options);
    }

    /**
     * Data nodes.
     */
    public GroupDataTransferCgBuilder egressNodes(EgressNodeConnectionCgBuilder selection, Consumer<EgressNodesArgs> options) {
        return $_field("egressNodes", selection, new EgressNodesArgs(), options);
    }

    /**
     * Arguments of <code>egressNodes</code>. The required ones are always parameters of the method.
     */
    public static class EgressNodesArgs extends CgFieldBuilder<EgressNodesArgs> {

        public EgressNodesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EgressNodesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EgressNodesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EgressNodesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EgressNodesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EgressNodesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EgressNodesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EgressNodesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EgressNodesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
