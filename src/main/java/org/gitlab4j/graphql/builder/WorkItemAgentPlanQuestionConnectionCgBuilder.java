package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemAgentPlanQuestion.
 */
public class WorkItemAgentPlanQuestionConnectionCgBuilder extends CgTypeBuilder<WorkItemAgentPlanQuestionConnectionCgBuilder> {

    public WorkItemAgentPlanQuestionConnectionCgBuilder() {
        super("WorkItemAgentPlanQuestionConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder edges(Consumer<WorkItemAgentPlanQuestionEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemAgentPlanQuestionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder edges(WorkItemAgentPlanQuestionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder edges(Consumer<WorkItemAgentPlanQuestionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemAgentPlanQuestionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder edges(WorkItemAgentPlanQuestionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder nodes(Consumer<WorkItemAgentPlanQuestionCgBuilder> selection) {
        return $_field("nodes", new WorkItemAgentPlanQuestionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder nodes(WorkItemAgentPlanQuestionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder nodes(Consumer<WorkItemAgentPlanQuestionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemAgentPlanQuestionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder nodes(WorkItemAgentPlanQuestionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemAgentPlanQuestionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
