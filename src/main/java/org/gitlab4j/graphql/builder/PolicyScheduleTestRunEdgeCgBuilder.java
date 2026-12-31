package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PolicyScheduleTestRunEdgeCgBuilder extends CgTypeBuilder<PolicyScheduleTestRunEdgeCgBuilder> {

    public PolicyScheduleTestRunEdgeCgBuilder() {
        super("PolicyScheduleTestRunEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyScheduleTestRunEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PolicyScheduleTestRunEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PolicyScheduleTestRunEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicyScheduleTestRunEdgeCgBuilder node(Consumer<PolicyScheduleTestRunCgBuilder> selection) {
        return $_field("node", new PolicyScheduleTestRunCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicyScheduleTestRunEdgeCgBuilder node(PolicyScheduleTestRunCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicyScheduleTestRunEdgeCgBuilder node(Consumer<PolicyScheduleTestRunCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PolicyScheduleTestRunCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PolicyScheduleTestRunEdgeCgBuilder node(PolicyScheduleTestRunCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
