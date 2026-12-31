package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Conditions for AI Catalog triggers.
 */
public class AiCatalogTriggerConditionsInputCgBuilder extends CgInputBuilder<AiCatalogTriggerConditionsInputCgBuilder> {

    public AiCatalogTriggerConditionsInputCgBuilder() {
        super("AiCatalogTriggerConditionsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiCatalogTriggerConditionsInputCgBuilder $_addAllFields() {
        $_field("mention");
        $_field("assign");
        $_field("assignReviewer");
        $_field("pipelineHooks");
        $_field("mergeRequestReady");
        $_field("mergeRequestCodeConflict");
        $_field("mergeRequest");
        $_field("workItem");
        $_field("commitToDefaultBranch");
        $_field("scheduled");
        return this;
    }

    /**
     * Trigger condition rules for the mention event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mention() {
        return $_field("mention");
    }

    /**
     * Trigger condition rules for the mention event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mention(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("mention", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the mention event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mention(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("mention", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the assign event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assign() {
        return $_field("assign");
    }

    /**
     * Trigger condition rules for the assign event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assign(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("assign", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the assign event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assign(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("assign", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the assign_reviewer event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assignReviewer() {
        return $_field("assignReviewer");
    }

    /**
     * Trigger condition rules for the assign_reviewer event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assignReviewer(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("assignReviewer", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the assign_reviewer event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder assignReviewer(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("assignReviewer", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the pipeline_hooks event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder pipelineHooks() {
        return $_field("pipelineHooks");
    }

    /**
     * Trigger condition rules for the pipeline_hooks event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder pipelineHooks(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("pipelineHooks", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the pipeline_hooks event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder pipelineHooks(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("pipelineHooks", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the merge_request_ready event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestReady() {
        return $_field("mergeRequestReady");
    }

    /**
     * Trigger condition rules for the merge_request_ready event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestReady(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("mergeRequestReady", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the merge_request_ready event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestReady(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("mergeRequestReady", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the merge_request_code_conflict event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestCodeConflict() {
        return $_field("mergeRequestCodeConflict");
    }

    /**
     * Trigger condition rules for the merge_request_code_conflict event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestCodeConflict(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("mergeRequestCodeConflict", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the merge_request_code_conflict event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequestCodeConflict(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("mergeRequestCodeConflict", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the merge_request event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequest() {
        return $_field("mergeRequest");
    }

    /**
     * Trigger condition rules for the merge_request event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequest(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("mergeRequest", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the merge_request event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder mergeRequest(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("mergeRequest", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the work_item event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder workItem() {
        return $_field("workItem");
    }

    /**
     * Trigger condition rules for the work_item event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder workItem(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("workItem", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the work_item event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder workItem(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("workItem", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the commit_to_default_branch event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder commitToDefaultBranch() {
        return $_field("commitToDefaultBranch");
    }

    /**
     * Trigger condition rules for the commit_to_default_branch event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder commitToDefaultBranch(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("commitToDefaultBranch", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the commit_to_default_branch event.
     */
    public AiCatalogTriggerConditionsInputCgBuilder commitToDefaultBranch(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("commitToDefaultBranch", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }

    /**
     * Trigger condition rules for the scheduled event. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogTriggerConditionsInputCgBuilder scheduled() {
        return $_field("scheduled");
    }

    /**
     * Trigger condition rules for the scheduled event. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogTriggerConditionsInputCgBuilder scheduled(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection) {
        return $_field("scheduled", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection);
    }

    /**
     * Trigger condition rules for the scheduled event. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogTriggerConditionsInputCgBuilder scheduled(Consumer<AiCatalogTriggerConditionsGroupInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("scheduled", new AiCatalogTriggerConditionsGroupInputCgBuilder(), selection, options);
    }
}
