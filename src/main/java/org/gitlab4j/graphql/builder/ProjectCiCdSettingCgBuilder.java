package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectCiCdSettingCgBuilder extends CgTypeBuilder<ProjectCiCdSettingCgBuilder> {

    public ProjectCiCdSettingCgBuilder() {
        super("ProjectCiCdSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectCiCdSettingCgBuilder $_addAllFields() {
        $_field("crossProjectPushForJobTokenAllowed");
        $_field("displayPipelineVariables");
        $_field("groupRunnersEnabled");
        $_field("inboundJobTokenScopeEnabled");
        $_field("jobTokenScopeEnabled");
        $_field("keepLatestArtifact");
        $_field("maxPipelinesPerMergeTrain");
        $_field("mergePipelinesEnabled");
        $_field("mergeTrainEnforcement");
        $_field("mergeTrainsEnabled");
        $_field("mergeTrainsSkipTrainAllowed");
        $_field("pipelineVariablesMinimumOverrideRole");
        $_field("pushRepositoryForJobTokenAllowed");
        $_field("resourceGroupDefaultProcessMode");
        $_field("skipBranchPipelinesForMrs");
        return this;
    }

    /**
     * Indicates the ability to push to this repository using a job token from an allowlisted project
     */
    public ProjectCiCdSettingCgBuilder crossProjectPushForJobTokenAllowed() {
        return $_field("crossProjectPushForJobTokenAllowed");
    }

    /**
     * Indicates the ability to push to this repository using a job token from an allowlisted project
     */
    public ProjectCiCdSettingCgBuilder crossProjectPushForJobTokenAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crossProjectPushForJobTokenAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether pipeline variables can be displayed in the UI.
     */
    public ProjectCiCdSettingCgBuilder displayPipelineVariables() {
        return $_field("displayPipelineVariables");
    }

    /**
     * Indicates whether pipeline variables can be displayed in the UI.
     */
    public ProjectCiCdSettingCgBuilder displayPipelineVariables(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displayPipelineVariables", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether group runners are enabled for the project.
     */
    public ProjectCiCdSettingCgBuilder groupRunnersEnabled() {
        return $_field("groupRunnersEnabled");
    }

    /**
     * Indicates whether group runners are enabled for the project.
     */
    public ProjectCiCdSettingCgBuilder groupRunnersEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupRunnersEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether CI/CD job tokens generated in other projects have restricted access to this project.
     */
    public ProjectCiCdSettingCgBuilder inboundJobTokenScopeEnabled() {
        return $_field("inboundJobTokenScopeEnabled");
    }

    /**
     * Indicates whether CI/CD job tokens generated in other projects have restricted access to this project.
     */
    public ProjectCiCdSettingCgBuilder inboundJobTokenScopeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inboundJobTokenScopeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether CI/CD job tokens generated in this project have restricted access to other projects.
     */
    public ProjectCiCdSettingCgBuilder jobTokenScopeEnabled() {
        return $_field("jobTokenScopeEnabled");
    }

    /**
     * Indicates whether CI/CD job tokens generated in this project have restricted access to other projects.
     */
    public ProjectCiCdSettingCgBuilder jobTokenScopeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobTokenScopeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the latest artifact should be kept for the project.
     */
    public ProjectCiCdSettingCgBuilder keepLatestArtifact() {
        return $_field("keepLatestArtifact");
    }

    /**
     * Indicates whether the latest artifact should be kept for the project.
     */
    public ProjectCiCdSettingCgBuilder keepLatestArtifact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepLatestArtifact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of parallel pipelines per merge train. When null, the plan limit applies.
     */
    public ProjectCiCdSettingCgBuilder maxPipelinesPerMergeTrain() {
        return $_field("maxPipelinesPerMergeTrain");
    }

    /**
     * Maximum number of parallel pipelines per merge train. When null, the plan limit applies.
     */
    public ProjectCiCdSettingCgBuilder maxPipelinesPerMergeTrain(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxPipelinesPerMergeTrain", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether merged results pipelines are enabled.
     */
    public ProjectCiCdSettingCgBuilder mergePipelinesEnabled() {
        return $_field("mergePipelinesEnabled");
    }

    /**
     * Indicates whether merged results pipelines are enabled.
     */
    public ProjectCiCdSettingCgBuilder mergePipelinesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergePipelinesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge train enforcement level for the project.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainEnforcement() {
        return $_field("mergeTrainEnforcement");
    }

    /**
     * Merge train enforcement level for the project.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainEnforcement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainEnforcement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether merge trains are enabled.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainsEnabled() {
        return $_field("mergeTrainsEnabled");
    }

    /**
     * Whether merge trains are enabled.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether merge immediately is allowed for merge trains.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainsSkipTrainAllowed() {
        return $_field("mergeTrainsSkipTrainAllowed");
    }

    /**
     * Whether merge immediately is allowed for merge trains.
     */
    public ProjectCiCdSettingCgBuilder mergeTrainsSkipTrainAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainsSkipTrainAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum role required to set variables when creating a pipeline or running a job.
     */
    public ProjectCiCdSettingCgBuilder pipelineVariablesMinimumOverrideRole() {
        return $_field("pipelineVariablesMinimumOverrideRole");
    }

    /**
     * Minimum role required to set variables when creating a pipeline or running a job.
     */
    public ProjectCiCdSettingCgBuilder pipelineVariablesMinimumOverrideRole(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineVariablesMinimumOverrideRole", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the CI/CD settings belong to.
     */
    public ProjectCiCdSettingCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the CI/CD settings belong to.
     */
    public ProjectCiCdSettingCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the CI/CD settings belong to.
     */
    public ProjectCiCdSettingCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the CI/CD settings belong to.
     */
    public ProjectCiCdSettingCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the ability to push to the original project repository using a job token
     */
    public ProjectCiCdSettingCgBuilder pushRepositoryForJobTokenAllowed() {
        return $_field("pushRepositoryForJobTokenAllowed");
    }

    /**
     * Indicates the ability to push to the original project repository using a job token
     */
    public ProjectCiCdSettingCgBuilder pushRepositoryForJobTokenAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushRepositoryForJobTokenAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default process mode for resource groups.
     */
    public ProjectCiCdSettingCgBuilder resourceGroupDefaultProcessMode() {
        return $_field("resourceGroupDefaultProcessMode");
    }

    /**
     * Default process mode for resource groups.
     */
    public ProjectCiCdSettingCgBuilder resourceGroupDefaultProcessMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceGroupDefaultProcessMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether branch pipelines are skipped if a merge request is open.
     */
    public ProjectCiCdSettingCgBuilder skipBranchPipelinesForMrs() {
        return $_field("skipBranchPipelinesForMrs");
    }

    /**
     * Indicates whether branch pipelines are skipped if a merge request is open.
     */
    public ProjectCiCdSettingCgBuilder skipBranchPipelinesForMrs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipBranchPipelinesForMrs", new CgFieldBuilder.WithoutArgs(), options);
    }
}
