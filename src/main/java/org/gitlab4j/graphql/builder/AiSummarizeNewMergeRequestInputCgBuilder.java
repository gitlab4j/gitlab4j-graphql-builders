package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Summarize a new merge request based on two branches. Returns `null` if the `add_ai_summary_for_new_mr` feature flag is disabled.
 */
public class AiSummarizeNewMergeRequestInputCgBuilder extends CgInputBuilder<AiSummarizeNewMergeRequestInputCgBuilder> {

    public AiSummarizeNewMergeRequestInputCgBuilder() {
        super("AiSummarizeNewMergeRequestInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        $_field("sourceProjectId");
        $_field("sourceBranch");
        $_field("targetBranch");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * ID of the project where the changes are from.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder sourceProjectId() {
        return $_field("sourceProjectId");
    }

    /**
     * ID of the project where the changes are from.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder sourceProjectId(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceProjectId", options);
    }

    /**
     * Source branch of the changes.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder sourceBranch() {
        return $_field("sourceBranch");
    }

    /**
     * Source branch of the changes.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder sourceBranch(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceBranch", options);
    }

    /**
     * Target branch of where the changes will be merged into.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch of where the changes will be merged into.
     */
    public AiSummarizeNewMergeRequestInputCgBuilder targetBranch(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranch", options);
    }
}
