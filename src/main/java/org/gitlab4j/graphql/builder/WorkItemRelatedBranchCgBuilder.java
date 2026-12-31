package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemRelatedBranchCgBuilder extends CgTypeBuilder<WorkItemRelatedBranchCgBuilder> {

    public WorkItemRelatedBranchCgBuilder() {
        super("WorkItemRelatedBranch");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemRelatedBranchCgBuilder $_addAllFields() {
        $_field("comparePath");
        $_field("name");
        return this;
    }

    /**
     * Path to comparison of branch to default branch.
     */
    public WorkItemRelatedBranchCgBuilder comparePath() {
        return $_field("comparePath");
    }

    /**
     * Path to comparison of branch to default branch.
     */
    public WorkItemRelatedBranchCgBuilder comparePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("comparePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the branch.
     */
    public WorkItemRelatedBranchCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the branch.
     */
    public WorkItemRelatedBranchCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of pipeline for the branch.
     */
    public WorkItemRelatedBranchCgBuilder pipelineStatus(Consumer<DetailedStatusCgBuilder> selection) {
        return $_field("pipelineStatus", new DetailedStatusCgBuilder(), selection);
    }

    /**
     * Status of pipeline for the branch.
     */
    public WorkItemRelatedBranchCgBuilder pipelineStatus(DetailedStatusCgBuilder selection) {
        return $_field("pipelineStatus", selection);
    }

    /**
     * Status of pipeline for the branch.
     */
    public WorkItemRelatedBranchCgBuilder pipelineStatus(Consumer<DetailedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineStatus", new DetailedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of pipeline for the branch.
     */
    public WorkItemRelatedBranchCgBuilder pipelineStatus(DetailedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
