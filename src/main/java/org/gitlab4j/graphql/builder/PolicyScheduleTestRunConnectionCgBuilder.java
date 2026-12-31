package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PolicyScheduleTestRun.
 */
public class PolicyScheduleTestRunConnectionCgBuilder extends CgTypeBuilder<PolicyScheduleTestRunConnectionCgBuilder> {

    public PolicyScheduleTestRunConnectionCgBuilder() {
        super("PolicyScheduleTestRunConnection");
    }

    /**
     * A list of edges.
     */
    public PolicyScheduleTestRunConnectionCgBuilder edges(Consumer<PolicyScheduleTestRunEdgeCgBuilder> selection) {
        return $_field("edges", new PolicyScheduleTestRunEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PolicyScheduleTestRunConnectionCgBuilder edges(PolicyScheduleTestRunEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PolicyScheduleTestRunConnectionCgBuilder edges(Consumer<PolicyScheduleTestRunEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PolicyScheduleTestRunEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PolicyScheduleTestRunConnectionCgBuilder edges(PolicyScheduleTestRunEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PolicyScheduleTestRunConnectionCgBuilder nodes(Consumer<PolicyScheduleTestRunCgBuilder> selection) {
        return $_field("nodes", new PolicyScheduleTestRunCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PolicyScheduleTestRunConnectionCgBuilder nodes(PolicyScheduleTestRunCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PolicyScheduleTestRunConnectionCgBuilder nodes(Consumer<PolicyScheduleTestRunCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PolicyScheduleTestRunCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PolicyScheduleTestRunConnectionCgBuilder nodes(PolicyScheduleTestRunCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicyScheduleTestRunConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicyScheduleTestRunConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicyScheduleTestRunConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicyScheduleTestRunConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
