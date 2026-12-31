package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SubscriptionCgBuilder extends CgTypeBuilder<SubscriptionCgBuilder> {

    public SubscriptionCgBuilder() {
        super("Subscription");
    }

    /**
     * Triggered when a response from AI integration is received. Introduced in GitLab 15.11: Status: Experiment.
     */
    public SubscriptionCgBuilder aiCompletionResponse(Consumer<AiMessageCgBuilder> selection) {
        return $_field("aiCompletionResponse", new AiMessageCgBuilder(), selection);
    }

    /**
     * Triggered when a response from AI integration is received. Introduced in GitLab 15.11: Status: Experiment.
     */
    public SubscriptionCgBuilder aiCompletionResponse(AiMessageCgBuilder selection) {
        return $_field("aiCompletionResponse", selection);
    }

    /**
     * Triggered when a response from AI integration is received. Introduced in GitLab 15.11: Status: Experiment.
     */
    public SubscriptionCgBuilder aiCompletionResponse(Consumer<AiMessageCgBuilder> selection, Consumer<AiCompletionResponseArgs> options) {
        return $_field("aiCompletionResponse", new AiMessageCgBuilder(), selection, new AiCompletionResponseArgs(), options);
    }

    /**
     * Triggered when a response from AI integration is received. Introduced in GitLab 15.11: Status: Experiment.
     */
    public SubscriptionCgBuilder aiCompletionResponse(AiMessageCgBuilder selection, Consumer<AiCompletionResponseArgs> options) {
        return $_field("aiCompletionResponse", selection, new AiCompletionResponseArgs(), options);
    }

    /**
     * Triggered when the health of an application in an organization changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdApplicationHealthUpdated(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("cdApplicationHealthUpdated", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Triggered when the health of an application in an organization changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdApplicationHealthUpdated(CdApplicationCgBuilder selection) {
        return $_field("cdApplicationHealthUpdated", selection);
    }

    /**
     * Triggered when the health of an application in an organization changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdApplicationHealthUpdated(Consumer<CdApplicationCgBuilder> selection, Consumer<CdApplicationHealthUpdatedArgs> options) {
        return $_field("cdApplicationHealthUpdated", new CdApplicationCgBuilder(), selection, new CdApplicationHealthUpdatedArgs(), options);
    }

    /**
     * Triggered when the health of an application in an organization changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdApplicationHealthUpdated(CdApplicationCgBuilder selection, Consumer<CdApplicationHealthUpdatedArgs> options) {
        return $_field("cdApplicationHealthUpdated", selection, new CdApplicationHealthUpdatedArgs(), options);
    }

    /**
     * Triggered when the state of a deployment in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdDeploymentUpdated(Consumer<CdDeploymentCgBuilder> selection) {
        return $_field("cdDeploymentUpdated", new CdDeploymentCgBuilder(), selection);
    }

    /**
     * Triggered when the state of a deployment in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdDeploymentUpdated(CdDeploymentCgBuilder selection) {
        return $_field("cdDeploymentUpdated", selection);
    }

    /**
     * Triggered when the state of a deployment in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdDeploymentUpdated(Consumer<CdDeploymentCgBuilder> selection, Consumer<CdDeploymentUpdatedArgs> options) {
        return $_field("cdDeploymentUpdated", new CdDeploymentCgBuilder(), selection, new CdDeploymentUpdatedArgs(), options);
    }

    /**
     * Triggered when the state of a deployment in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdDeploymentUpdated(CdDeploymentCgBuilder selection, Consumer<CdDeploymentUpdatedArgs> options) {
        return $_field("cdDeploymentUpdated", selection, new CdDeploymentUpdatedArgs(), options);
    }

    /**
     * Triggered when a service finishes deploying to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdEnvironmentServiceUpdated(Consumer<CdServiceCgBuilder> selection) {
        return $_field("cdEnvironmentServiceUpdated", new CdServiceCgBuilder(), selection);
    }

    /**
     * Triggered when a service finishes deploying to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdEnvironmentServiceUpdated(CdServiceCgBuilder selection) {
        return $_field("cdEnvironmentServiceUpdated", selection);
    }

    /**
     * Triggered when a service finishes deploying to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdEnvironmentServiceUpdated(Consumer<CdServiceCgBuilder> selection, Consumer<CdEnvironmentServiceUpdatedArgs> options) {
        return $_field("cdEnvironmentServiceUpdated", new CdServiceCgBuilder(), selection, new CdEnvironmentServiceUpdatedArgs(), options);
    }

    /**
     * Triggered when a service finishes deploying to an environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdEnvironmentServiceUpdated(CdServiceCgBuilder selection, Consumer<CdEnvironmentServiceUpdatedArgs> options) {
        return $_field("cdEnvironmentServiceUpdated", selection, new CdEnvironmentServiceUpdatedArgs(), options);
    }

    /**
     * Triggered when a rollout approval gate opens or is resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutGateUpdated(Consumer<CdRolloutCgBuilder> selection) {
        return $_field("cdRolloutGateUpdated", new CdRolloutCgBuilder(), selection);
    }

    /**
     * Triggered when a rollout approval gate opens or is resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutGateUpdated(CdRolloutCgBuilder selection) {
        return $_field("cdRolloutGateUpdated", selection);
    }

    /**
     * Triggered when a rollout approval gate opens or is resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutGateUpdated(Consumer<CdRolloutCgBuilder> selection, Consumer<CdRolloutGateUpdatedArgs> options) {
        return $_field("cdRolloutGateUpdated", new CdRolloutCgBuilder(), selection, new CdRolloutGateUpdatedArgs(), options);
    }

    /**
     * Triggered when a rollout approval gate opens or is resolved. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutGateUpdated(CdRolloutCgBuilder selection, Consumer<CdRolloutGateUpdatedArgs> options) {
        return $_field("cdRolloutGateUpdated", selection, new CdRolloutGateUpdatedArgs(), options);
    }

    /**
     * Triggered when the state or error of a rollout step changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutStepUpdated(Consumer<CdRolloutStepCgBuilder> selection) {
        return $_field("cdRolloutStepUpdated", new CdRolloutStepCgBuilder(), selection);
    }

    /**
     * Triggered when the state or error of a rollout step changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutStepUpdated(CdRolloutStepCgBuilder selection) {
        return $_field("cdRolloutStepUpdated", selection);
    }

    /**
     * Triggered when the state or error of a rollout step changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutStepUpdated(Consumer<CdRolloutStepCgBuilder> selection, Consumer<CdRolloutStepUpdatedArgs> options) {
        return $_field("cdRolloutStepUpdated", new CdRolloutStepCgBuilder(), selection, new CdRolloutStepUpdatedArgs(), options);
    }

    /**
     * Triggered when the state or error of a rollout step changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutStepUpdated(CdRolloutStepCgBuilder selection, Consumer<CdRolloutStepUpdatedArgs> options) {
        return $_field("cdRolloutStepUpdated", selection, new CdRolloutStepUpdatedArgs(), options);
    }

    /**
     * Triggered when a rollout status changes in an application, carrying the new deployment status and, when one applies, a Duo session to open. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutUpdated(Consumer<CdRolloutUpdateCgBuilder> selection) {
        return $_field("cdRolloutUpdated", new CdRolloutUpdateCgBuilder(), selection);
    }

    /**
     * Triggered when a rollout status changes in an application, carrying the new deployment status and, when one applies, a Duo session to open. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutUpdated(CdRolloutUpdateCgBuilder selection) {
        return $_field("cdRolloutUpdated", selection);
    }

    /**
     * Triggered when a rollout status changes in an application, carrying the new deployment status and, when one applies, a Duo session to open. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutUpdated(Consumer<CdRolloutUpdateCgBuilder> selection, Consumer<CdRolloutUpdatedArgs> options) {
        return $_field("cdRolloutUpdated", new CdRolloutUpdateCgBuilder(), selection, new CdRolloutUpdatedArgs(), options);
    }

    /**
     * Triggered when a rollout status changes in an application, carrying the new deployment status and, when one applies, a Duo session to open. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdRolloutUpdated(CdRolloutUpdateCgBuilder selection, Consumer<CdRolloutUpdatedArgs> options) {
        return $_field("cdRolloutUpdated", selection, new CdRolloutUpdatedArgs(), options);
    }

    /**
     * Triggered when the state of a service in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdServiceUpdated(Consumer<CdServiceCgBuilder> selection) {
        return $_field("cdServiceUpdated", new CdServiceCgBuilder(), selection);
    }

    /**
     * Triggered when the state of a service in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdServiceUpdated(CdServiceCgBuilder selection) {
        return $_field("cdServiceUpdated", selection);
    }

    /**
     * Triggered when the state of a service in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdServiceUpdated(Consumer<CdServiceCgBuilder> selection, Consumer<CdServiceUpdatedArgs> options) {
        return $_field("cdServiceUpdated", new CdServiceCgBuilder(), selection, new CdServiceUpdatedArgs(), options);
    }

    /**
     * Triggered when the state of a service in an application changes. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder cdServiceUpdated(CdServiceCgBuilder selection, Consumer<CdServiceUpdatedArgs> options) {
        return $_field("cdServiceUpdated", selection, new CdServiceUpdatedArgs(), options);
    }

    /**
     * Triggered when the derived status of a release (version set) in an application changes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdVersionSetUpdated(Consumer<CdVersionSetCgBuilder> selection) {
        return $_field("cdVersionSetUpdated", new CdVersionSetCgBuilder(), selection);
    }

    /**
     * Triggered when the derived status of a release (version set) in an application changes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdVersionSetUpdated(CdVersionSetCgBuilder selection) {
        return $_field("cdVersionSetUpdated", selection);
    }

    /**
     * Triggered when the derived status of a release (version set) in an application changes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdVersionSetUpdated(Consumer<CdVersionSetCgBuilder> selection, Consumer<CdVersionSetUpdatedArgs> options) {
        return $_field("cdVersionSetUpdated", new CdVersionSetCgBuilder(), selection, new CdVersionSetUpdatedArgs(), options);
    }

    /**
     * Triggered when the derived status of a release (version set) in an application changes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder cdVersionSetUpdated(CdVersionSetCgBuilder selection, Consumer<CdVersionSetUpdatedArgs> options) {
        return $_field("cdVersionSetUpdated", selection, new CdVersionSetUpdatedArgs(), options);
    }

    /**
     * Triggered when a job changes state.
     */
    public SubscriptionCgBuilder ciJobProcessed(Consumer<CiJobCgBuilder> selection) {
        return $_field("ciJobProcessed", new CiJobCgBuilder(), selection);
    }

    /**
     * Triggered when a job changes state.
     */
    public SubscriptionCgBuilder ciJobProcessed(CiJobCgBuilder selection) {
        return $_field("ciJobProcessed", selection);
    }

    /**
     * Triggered when a job changes state.
     */
    public SubscriptionCgBuilder ciJobProcessed(Consumer<CiJobCgBuilder> selection, Consumer<CiJobProcessedArgs> options) {
        return $_field("ciJobProcessed", new CiJobCgBuilder(), selection, new CiJobProcessedArgs(), options);
    }

    /**
     * Triggered when a job changes state.
     */
    public SubscriptionCgBuilder ciJobProcessed(CiJobCgBuilder selection, Consumer<CiJobProcessedArgs> options) {
        return $_field("ciJobProcessed", selection, new CiJobProcessedArgs(), options);
    }

    /**
     * Triggered when a job status is updated.
     */
    public SubscriptionCgBuilder ciJobStatusUpdated(Consumer<CiJobCgBuilder> selection) {
        return $_field("ciJobStatusUpdated", new CiJobCgBuilder(), selection);
    }

    /**
     * Triggered when a job status is updated.
     */
    public SubscriptionCgBuilder ciJobStatusUpdated(CiJobCgBuilder selection) {
        return $_field("ciJobStatusUpdated", selection);
    }

    /**
     * Triggered when a job status is updated.
     */
    public SubscriptionCgBuilder ciJobStatusUpdated(Consumer<CiJobCgBuilder> selection, Consumer<CiJobStatusUpdatedArgs> options) {
        return $_field("ciJobStatusUpdated", new CiJobCgBuilder(), selection, new CiJobStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when a job status is updated.
     */
    public SubscriptionCgBuilder ciJobStatusUpdated(CiJobCgBuilder selection, Consumer<CiJobStatusUpdatedArgs> options) {
        return $_field("ciJobStatusUpdated", selection, new CiJobStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when pipeline creation requests are updated for a merge request.
     */
    public SubscriptionCgBuilder ciPipelineCreationRequestsUpdated(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("ciPipelineCreationRequestsUpdated", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Triggered when pipeline creation requests are updated for a merge request.
     */
    public SubscriptionCgBuilder ciPipelineCreationRequestsUpdated(MergeRequestCgBuilder selection) {
        return $_field("ciPipelineCreationRequestsUpdated", selection);
    }

    /**
     * Triggered when pipeline creation requests are updated for a merge request.
     */
    public SubscriptionCgBuilder ciPipelineCreationRequestsUpdated(Consumer<MergeRequestCgBuilder> selection, Consumer<CiPipelineCreationRequestsUpdatedArgs> options) {
        return $_field("ciPipelineCreationRequestsUpdated", new MergeRequestCgBuilder(), selection, new CiPipelineCreationRequestsUpdatedArgs(), options);
    }

    /**
     * Triggered when pipeline creation requests are updated for a merge request.
     */
    public SubscriptionCgBuilder ciPipelineCreationRequestsUpdated(MergeRequestCgBuilder selection, Consumer<CiPipelineCreationRequestsUpdatedArgs> options) {
        return $_field("ciPipelineCreationRequestsUpdated", selection, new CiPipelineCreationRequestsUpdatedArgs(), options);
    }

    /**
     * Triggered when a pipeline schedule is updated. Introduced in GitLab 18.4: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineScheduleStatusUpdated(Consumer<PipelineScheduleCgBuilder> selection) {
        return $_field("ciPipelineScheduleStatusUpdated", new PipelineScheduleCgBuilder(), selection);
    }

    /**
     * Triggered when a pipeline schedule is updated. Introduced in GitLab 18.4: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineScheduleStatusUpdated(PipelineScheduleCgBuilder selection) {
        return $_field("ciPipelineScheduleStatusUpdated", selection);
    }

    /**
     * Triggered when a pipeline schedule is updated. Introduced in GitLab 18.4: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineScheduleStatusUpdated(Consumer<PipelineScheduleCgBuilder> selection, Consumer<CiPipelineScheduleStatusUpdatedArgs> options) {
        return $_field("ciPipelineScheduleStatusUpdated", new PipelineScheduleCgBuilder(), selection, new CiPipelineScheduleStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when a pipeline schedule is updated. Introduced in GitLab 18.4: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineScheduleStatusUpdated(PipelineScheduleCgBuilder selection, Consumer<CiPipelineScheduleStatusUpdatedArgs> options) {
        return $_field("ciPipelineScheduleStatusUpdated", selection, new CiPipelineScheduleStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when a pipeline status is updated. Introduced in GitLab 17.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusUpdated(Consumer<PipelineCgBuilder> selection) {
        return $_field("ciPipelineStatusUpdated", new PipelineCgBuilder(), selection);
    }

    /**
     * Triggered when a pipeline status is updated. Introduced in GitLab 17.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusUpdated(PipelineCgBuilder selection) {
        return $_field("ciPipelineStatusUpdated", selection);
    }

    /**
     * Triggered when a pipeline status is updated. Introduced in GitLab 17.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusUpdated(Consumer<PipelineCgBuilder> selection, Consumer<CiPipelineStatusUpdatedArgs> options) {
        return $_field("ciPipelineStatusUpdated", new PipelineCgBuilder(), selection, new CiPipelineStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when a pipeline status is updated. Introduced in GitLab 17.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusUpdated(PipelineCgBuilder selection, Consumer<CiPipelineStatusUpdatedArgs> options) {
        return $_field("ciPipelineStatusUpdated", selection, new CiPipelineStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when any pipeline status is updated. Introduced in GitLab 18.6: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusesUpdated(Consumer<PipelineCgBuilder> selection) {
        return $_field("ciPipelineStatusesUpdated", new PipelineCgBuilder(), selection);
    }

    /**
     * Triggered when any pipeline status is updated. Introduced in GitLab 18.6: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusesUpdated(PipelineCgBuilder selection) {
        return $_field("ciPipelineStatusesUpdated", selection);
    }

    /**
     * Triggered when any pipeline status is updated. Introduced in GitLab 18.6: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusesUpdated(Consumer<PipelineCgBuilder> selection, Consumer<CiPipelineStatusesUpdatedArgs> options) {
        return $_field("ciPipelineStatusesUpdated", new PipelineCgBuilder(), selection, new CiPipelineStatusesUpdatedArgs(), options);
    }

    /**
     * Triggered when any pipeline status is updated. Introduced in GitLab 18.6: Status: Experiment.
     */
    public SubscriptionCgBuilder ciPipelineStatusesUpdated(PipelineCgBuilder selection, Consumer<CiPipelineStatusesUpdatedArgs> options) {
        return $_field("ciPipelineStatusesUpdated", selection, new CiPipelineStatusesUpdatedArgs(), options);
    }

    /**
     * Triggered when a stage status is updated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageStatusUpdated(Consumer<CiStageCgBuilder> selection) {
        return $_field("ciStageStatusUpdated", new CiStageCgBuilder(), selection);
    }

    /**
     * Triggered when a stage status is updated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageStatusUpdated(CiStageCgBuilder selection) {
        return $_field("ciStageStatusUpdated", selection);
    }

    /**
     * Triggered when a stage status is updated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageStatusUpdated(Consumer<CiStageCgBuilder> selection, Consumer<CiStageStatusUpdatedArgs> options) {
        return $_field("ciStageStatusUpdated", new CiStageCgBuilder(), selection, new CiStageStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when a stage status is updated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageStatusUpdated(CiStageCgBuilder selection, Consumer<CiStageStatusUpdatedArgs> options) {
        return $_field("ciStageStatusUpdated", selection, new CiStageStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when jobs in a stage are updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageUpdated(Consumer<CiJobCgBuilder> selection) {
        return $_field("ciStageUpdated", new CiJobCgBuilder(), selection);
    }

    /**
     * Triggered when jobs in a stage are updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageUpdated(CiJobCgBuilder selection) {
        return $_field("ciStageUpdated", selection);
    }

    /**
     * Triggered when jobs in a stage are updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageUpdated(Consumer<CiJobCgBuilder> selection, Consumer<CiStageUpdatedArgs> options) {
        return $_field("ciStageUpdated", new CiJobCgBuilder(), selection, new CiStageUpdatedArgs(), options);
    }

    /**
     * Triggered when jobs in a stage are updated. Introduced in GitLab 18.7: Status: Experiment.
     */
    public SubscriptionCgBuilder ciStageUpdated(CiJobCgBuilder selection, Consumer<CiStageUpdatedArgs> options) {
        return $_field("ciStageUpdated", selection, new CiStageUpdatedArgs(), options);
    }

    /**
     * Triggered when the assignees of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableAssigneesUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableAssigneesUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the assignees of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableAssigneesUpdated(IssuableCgBuilder selection) {
        return $_field("issuableAssigneesUpdated", selection);
    }

    /**
     * Triggered when the assignees of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableAssigneesUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableAssigneesUpdatedArgs> options) {
        return $_field("issuableAssigneesUpdated", new IssuableCgBuilder(), selection, new IssuableAssigneesUpdatedArgs(), options);
    }

    /**
     * Triggered when the assignees of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableAssigneesUpdated(IssuableCgBuilder selection, Consumer<IssuableAssigneesUpdatedArgs> options) {
        return $_field("issuableAssigneesUpdated", selection, new IssuableAssigneesUpdatedArgs(), options);
    }

    /**
     * Triggered when the due date or start date of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDatesUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableDatesUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the due date or start date of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDatesUpdated(IssuableCgBuilder selection) {
        return $_field("issuableDatesUpdated", selection);
    }

    /**
     * Triggered when the due date or start date of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDatesUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableDatesUpdatedArgs> options) {
        return $_field("issuableDatesUpdated", new IssuableCgBuilder(), selection, new IssuableDatesUpdatedArgs(), options);
    }

    /**
     * Triggered when the due date or start date of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDatesUpdated(IssuableCgBuilder selection, Consumer<IssuableDatesUpdatedArgs> options) {
        return $_field("issuableDatesUpdated", selection, new IssuableDatesUpdatedArgs(), options);
    }

    /**
     * Triggered when the description of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDescriptionUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableDescriptionUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the description of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDescriptionUpdated(IssuableCgBuilder selection) {
        return $_field("issuableDescriptionUpdated", selection);
    }

    /**
     * Triggered when the description of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDescriptionUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableDescriptionUpdatedArgs> options) {
        return $_field("issuableDescriptionUpdated", new IssuableCgBuilder(), selection, new IssuableDescriptionUpdatedArgs(), options);
    }

    /**
     * Triggered when the description of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableDescriptionUpdated(IssuableCgBuilder selection, Consumer<IssuableDescriptionUpdatedArgs> options) {
        return $_field("issuableDescriptionUpdated", selection, new IssuableDescriptionUpdatedArgs(), options);
    }

    /**
     * Triggered when the epic of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableEpicUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableEpicUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the epic of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableEpicUpdated(IssuableCgBuilder selection) {
        return $_field("issuableEpicUpdated", selection);
    }

    /**
     * Triggered when the epic of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableEpicUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableEpicUpdatedArgs> options) {
        return $_field("issuableEpicUpdated", new IssuableCgBuilder(), selection, new IssuableEpicUpdatedArgs(), options);
    }

    /**
     * Triggered when the epic of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableEpicUpdated(IssuableCgBuilder selection, Consumer<IssuableEpicUpdatedArgs> options) {
        return $_field("issuableEpicUpdated", selection, new IssuableEpicUpdatedArgs(), options);
    }

    /**
     * Triggered when the health status of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableHealthStatusUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableHealthStatusUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the health status of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableHealthStatusUpdated(IssuableCgBuilder selection) {
        return $_field("issuableHealthStatusUpdated", selection);
    }

    /**
     * Triggered when the health status of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableHealthStatusUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableHealthStatusUpdatedArgs> options) {
        return $_field("issuableHealthStatusUpdated", new IssuableCgBuilder(), selection, new IssuableHealthStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when the health status of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableHealthStatusUpdated(IssuableCgBuilder selection, Consumer<IssuableHealthStatusUpdatedArgs> options) {
        return $_field("issuableHealthStatusUpdated", selection, new IssuableHealthStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when the iteration of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableIterationUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableIterationUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the iteration of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableIterationUpdated(IssuableCgBuilder selection) {
        return $_field("issuableIterationUpdated", selection);
    }

    /**
     * Triggered when the iteration of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableIterationUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableIterationUpdatedArgs> options) {
        return $_field("issuableIterationUpdated", new IssuableCgBuilder(), selection, new IssuableIterationUpdatedArgs(), options);
    }

    /**
     * Triggered when the iteration of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableIterationUpdated(IssuableCgBuilder selection, Consumer<IssuableIterationUpdatedArgs> options) {
        return $_field("issuableIterationUpdated", selection, new IssuableIterationUpdatedArgs(), options);
    }

    /**
     * Triggered when the labels of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableLabelsUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableLabelsUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the labels of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableLabelsUpdated(IssuableCgBuilder selection) {
        return $_field("issuableLabelsUpdated", selection);
    }

    /**
     * Triggered when the labels of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableLabelsUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableLabelsUpdatedArgs> options) {
        return $_field("issuableLabelsUpdated", new IssuableCgBuilder(), selection, new IssuableLabelsUpdatedArgs(), options);
    }

    /**
     * Triggered when the labels of an issuable are updated.
     */
    public SubscriptionCgBuilder issuableLabelsUpdated(IssuableCgBuilder selection, Consumer<IssuableLabelsUpdatedArgs> options) {
        return $_field("issuableLabelsUpdated", selection, new IssuableLabelsUpdatedArgs(), options);
    }

    /**
     * Triggered when the milestone of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableMilestoneUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableMilestoneUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the milestone of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableMilestoneUpdated(IssuableCgBuilder selection) {
        return $_field("issuableMilestoneUpdated", selection);
    }

    /**
     * Triggered when the milestone of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableMilestoneUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableMilestoneUpdatedArgs> options) {
        return $_field("issuableMilestoneUpdated", new IssuableCgBuilder(), selection, new IssuableMilestoneUpdatedArgs(), options);
    }

    /**
     * Triggered when the milestone of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableMilestoneUpdated(IssuableCgBuilder selection, Consumer<IssuableMilestoneUpdatedArgs> options) {
        return $_field("issuableMilestoneUpdated", selection, new IssuableMilestoneUpdatedArgs(), options);
    }

    /**
     * Triggered when the title of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableTitleUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableTitleUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the title of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableTitleUpdated(IssuableCgBuilder selection) {
        return $_field("issuableTitleUpdated", selection);
    }

    /**
     * Triggered when the title of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableTitleUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableTitleUpdatedArgs> options) {
        return $_field("issuableTitleUpdated", new IssuableCgBuilder(), selection, new IssuableTitleUpdatedArgs(), options);
    }

    /**
     * Triggered when the title of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableTitleUpdated(IssuableCgBuilder selection, Consumer<IssuableTitleUpdatedArgs> options) {
        return $_field("issuableTitleUpdated", selection, new IssuableTitleUpdatedArgs(), options);
    }

    /**
     * Triggered when a todo on an issuable is updated. Introduced in GitLab 17.5: Status: Experiment.
     */
    public SubscriptionCgBuilder issuableTodoUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableTodoUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when a todo on an issuable is updated. Introduced in GitLab 17.5: Status: Experiment.
     */
    public SubscriptionCgBuilder issuableTodoUpdated(IssuableCgBuilder selection) {
        return $_field("issuableTodoUpdated", selection);
    }

    /**
     * Triggered when a todo on an issuable is updated. Introduced in GitLab 17.5: Status: Experiment.
     */
    public SubscriptionCgBuilder issuableTodoUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableTodoUpdatedArgs> options) {
        return $_field("issuableTodoUpdated", new IssuableCgBuilder(), selection, new IssuableTodoUpdatedArgs(), options);
    }

    /**
     * Triggered when a todo on an issuable is updated. Introduced in GitLab 17.5: Status: Experiment.
     */
    public SubscriptionCgBuilder issuableTodoUpdated(IssuableCgBuilder selection, Consumer<IssuableTodoUpdatedArgs> options) {
        return $_field("issuableTodoUpdated", selection, new IssuableTodoUpdatedArgs(), options);
    }

    /**
     * Triggered when the weight of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableWeightUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issuableWeightUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the weight of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableWeightUpdated(IssuableCgBuilder selection) {
        return $_field("issuableWeightUpdated", selection);
    }

    /**
     * Triggered when the weight of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableWeightUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssuableWeightUpdatedArgs> options) {
        return $_field("issuableWeightUpdated", new IssuableCgBuilder(), selection, new IssuableWeightUpdatedArgs(), options);
    }

    /**
     * Triggered when the weight of an issuable is updated.
     */
    public SubscriptionCgBuilder issuableWeightUpdated(IssuableCgBuilder selection, Consumer<IssuableWeightUpdatedArgs> options) {
        return $_field("issuableWeightUpdated", selection, new IssuableWeightUpdatedArgs(), options);
    }

    /**
     * Triggered when the crm contacts of an issuable are updated.
     */
    public SubscriptionCgBuilder issueCrmContactsUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("issueCrmContactsUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the crm contacts of an issuable are updated.
     */
    public SubscriptionCgBuilder issueCrmContactsUpdated(IssuableCgBuilder selection) {
        return $_field("issueCrmContactsUpdated", selection);
    }

    /**
     * Triggered when the crm contacts of an issuable are updated.
     */
    public SubscriptionCgBuilder issueCrmContactsUpdated(Consumer<IssuableCgBuilder> selection, Consumer<IssueCrmContactsUpdatedArgs> options) {
        return $_field("issueCrmContactsUpdated", new IssuableCgBuilder(), selection, new IssueCrmContactsUpdatedArgs(), options);
    }

    /**
     * Triggered when the crm contacts of an issuable are updated.
     */
    public SubscriptionCgBuilder issueCrmContactsUpdated(IssuableCgBuilder selection, Consumer<IssueCrmContactsUpdatedArgs> options) {
        return $_field("issueCrmContactsUpdated", selection, new IssueCrmContactsUpdatedArgs(), options);
    }

    /**
     * Triggered when the AI-recommended reviewers of a merge request are updated. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SubscriptionCgBuilder mergeRequestAiSuggestedReviewersUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("mergeRequestAiSuggestedReviewersUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the AI-recommended reviewers of a merge request are updated. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SubscriptionCgBuilder mergeRequestAiSuggestedReviewersUpdated(IssuableCgBuilder selection) {
        return $_field("mergeRequestAiSuggestedReviewersUpdated", selection);
    }

    /**
     * Triggered when the AI-recommended reviewers of a merge request are updated. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SubscriptionCgBuilder mergeRequestAiSuggestedReviewersUpdated(Consumer<IssuableCgBuilder> selection, Consumer<MergeRequestAiSuggestedReviewersUpdatedArgs> options) {
        return $_field("mergeRequestAiSuggestedReviewersUpdated", new IssuableCgBuilder(), selection, new MergeRequestAiSuggestedReviewersUpdatedArgs(), options);
    }

    /**
     * Triggered when the AI-recommended reviewers of a merge request are updated. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SubscriptionCgBuilder mergeRequestAiSuggestedReviewersUpdated(IssuableCgBuilder selection, Consumer<MergeRequestAiSuggestedReviewersUpdatedArgs> options) {
        return $_field("mergeRequestAiSuggestedReviewersUpdated", selection, new MergeRequestAiSuggestedReviewersUpdatedArgs(), options);
    }

    /**
     * Triggered when approval state of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestApprovalStateUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("mergeRequestApprovalStateUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when approval state of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestApprovalStateUpdated(IssuableCgBuilder selection) {
        return $_field("mergeRequestApprovalStateUpdated", selection);
    }

    /**
     * Triggered when approval state of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestApprovalStateUpdated(Consumer<IssuableCgBuilder> selection, Consumer<MergeRequestApprovalStateUpdatedArgs> options) {
        return $_field("mergeRequestApprovalStateUpdated", new IssuableCgBuilder(), selection, new MergeRequestApprovalStateUpdatedArgs(), options);
    }

    /**
     * Triggered when approval state of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestApprovalStateUpdated(IssuableCgBuilder selection, Consumer<MergeRequestApprovalStateUpdatedArgs> options) {
        return $_field("mergeRequestApprovalStateUpdated", selection, new MergeRequestApprovalStateUpdatedArgs(), options);
    }

    /**
     * Triggered when a merge request diff is generated.
     */
    public SubscriptionCgBuilder mergeRequestDiffGenerated(Consumer<IssuableCgBuilder> selection) {
        return $_field("mergeRequestDiffGenerated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when a merge request diff is generated.
     */
    public SubscriptionCgBuilder mergeRequestDiffGenerated(IssuableCgBuilder selection) {
        return $_field("mergeRequestDiffGenerated", selection);
    }

    /**
     * Triggered when a merge request diff is generated.
     */
    public SubscriptionCgBuilder mergeRequestDiffGenerated(Consumer<IssuableCgBuilder> selection, Consumer<MergeRequestDiffGeneratedArgs> options) {
        return $_field("mergeRequestDiffGenerated", new IssuableCgBuilder(), selection, new MergeRequestDiffGeneratedArgs(), options);
    }

    /**
     * Triggered when a merge request diff is generated.
     */
    public SubscriptionCgBuilder mergeRequestDiffGenerated(IssuableCgBuilder selection, Consumer<MergeRequestDiffGeneratedArgs> options) {
        return $_field("mergeRequestDiffGenerated", selection, new MergeRequestDiffGeneratedArgs(), options);
    }

    /**
     * Triggered when the merge status of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestMergeStatusUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("mergeRequestMergeStatusUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the merge status of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestMergeStatusUpdated(IssuableCgBuilder selection) {
        return $_field("mergeRequestMergeStatusUpdated", selection);
    }

    /**
     * Triggered when the merge status of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestMergeStatusUpdated(Consumer<IssuableCgBuilder> selection, Consumer<MergeRequestMergeStatusUpdatedArgs> options) {
        return $_field("mergeRequestMergeStatusUpdated", new IssuableCgBuilder(), selection, new MergeRequestMergeStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when the merge status of a merge request is updated.
     */
    public SubscriptionCgBuilder mergeRequestMergeStatusUpdated(IssuableCgBuilder selection, Consumer<MergeRequestMergeStatusUpdatedArgs> options) {
        return $_field("mergeRequestMergeStatusUpdated", selection, new MergeRequestMergeStatusUpdatedArgs(), options);
    }

    /**
     * Triggered when the reviewers of a merge request are updated.
     */
    public SubscriptionCgBuilder mergeRequestReviewersUpdated(Consumer<IssuableCgBuilder> selection) {
        return $_field("mergeRequestReviewersUpdated", new IssuableCgBuilder(), selection);
    }

    /**
     * Triggered when the reviewers of a merge request are updated.
     */
    public SubscriptionCgBuilder mergeRequestReviewersUpdated(IssuableCgBuilder selection) {
        return $_field("mergeRequestReviewersUpdated", selection);
    }

    /**
     * Triggered when the reviewers of a merge request are updated.
     */
    public SubscriptionCgBuilder mergeRequestReviewersUpdated(Consumer<IssuableCgBuilder> selection, Consumer<MergeRequestReviewersUpdatedArgs> options) {
        return $_field("mergeRequestReviewersUpdated", new IssuableCgBuilder(), selection, new MergeRequestReviewersUpdatedArgs(), options);
    }

    /**
     * Triggered when the reviewers of a merge request are updated.
     */
    public SubscriptionCgBuilder mergeRequestReviewersUpdated(IssuableCgBuilder selection, Consumer<MergeRequestReviewersUpdatedArgs> options) {
        return $_field("mergeRequestReviewersUpdated", selection, new MergeRequestReviewersUpdatedArgs(), options);
    }

    /**
     * Triggered when a work item in a namespace is created, updated, or deleted. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder namespaceWorkItemChanges(Consumer<NamespaceWorkItemChangesPayloadCgBuilder> selection) {
        return $_field("namespaceWorkItemChanges", new NamespaceWorkItemChangesPayloadCgBuilder(), selection);
    }

    /**
     * Triggered when a work item in a namespace is created, updated, or deleted. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder namespaceWorkItemChanges(NamespaceWorkItemChangesPayloadCgBuilder selection) {
        return $_field("namespaceWorkItemChanges", selection);
    }

    /**
     * Triggered when a work item in a namespace is created, updated, or deleted. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder namespaceWorkItemChanges(Consumer<NamespaceWorkItemChangesPayloadCgBuilder> selection, Consumer<NamespaceWorkItemChangesArgs> options) {
        return $_field("namespaceWorkItemChanges", new NamespaceWorkItemChangesPayloadCgBuilder(), selection, new NamespaceWorkItemChangesArgs(), options);
    }

    /**
     * Triggered when a work item in a namespace is created, updated, or deleted. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SubscriptionCgBuilder namespaceWorkItemChanges(NamespaceWorkItemChangesPayloadCgBuilder selection, Consumer<NamespaceWorkItemChangesArgs> options) {
        return $_field("namespaceWorkItemChanges", selection, new NamespaceWorkItemChangesArgs(), options);
    }

    /**
     * Triggered when the security policy project is created for a specific group or project. Introduced in GitLab 17.3: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyProjectCreated(Consumer<PolicyProjectCreatedCgBuilder> selection) {
        return $_field("securityPolicyProjectCreated", new PolicyProjectCreatedCgBuilder(), selection);
    }

    /**
     * Triggered when the security policy project is created for a specific group or project. Introduced in GitLab 17.3: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyProjectCreated(PolicyProjectCreatedCgBuilder selection) {
        return $_field("securityPolicyProjectCreated", selection);
    }

    /**
     * Triggered when the security policy project is created for a specific group or project. Introduced in GitLab 17.3: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyProjectCreated(Consumer<PolicyProjectCreatedCgBuilder> selection, Consumer<SecurityPolicyProjectCreatedArgs> options) {
        return $_field("securityPolicyProjectCreated", new PolicyProjectCreatedCgBuilder(), selection, new SecurityPolicyProjectCreatedArgs(), options);
    }

    /**
     * Triggered when the security policy project is created for a specific group or project. Introduced in GitLab 17.3: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyProjectCreated(PolicyProjectCreatedCgBuilder selection, Consumer<SecurityPolicyProjectCreatedArgs> options) {
        return $_field("securityPolicyProjectCreated", selection, new SecurityPolicyProjectCreatedArgs(), options);
    }

    /**
     * Triggered when a policy schedule test run state is updated. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyScheduleTestRunUpdated(Consumer<PolicyScheduleTestRunCgBuilder> selection) {
        return $_field("securityPolicyScheduleTestRunUpdated", new PolicyScheduleTestRunCgBuilder(), selection);
    }

    /**
     * Triggered when a policy schedule test run state is updated. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyScheduleTestRunUpdated(PolicyScheduleTestRunCgBuilder selection) {
        return $_field("securityPolicyScheduleTestRunUpdated", selection);
    }

    /**
     * Triggered when a policy schedule test run state is updated. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyScheduleTestRunUpdated(Consumer<PolicyScheduleTestRunCgBuilder> selection, Consumer<SecurityPolicyScheduleTestRunUpdatedArgs> options) {
        return $_field("securityPolicyScheduleTestRunUpdated", new PolicyScheduleTestRunCgBuilder(), selection, new SecurityPolicyScheduleTestRunUpdatedArgs(), options);
    }

    /**
     * Triggered when a policy schedule test run state is updated. Introduced in GitLab 19.0: Status: Experiment.
     */
    public SubscriptionCgBuilder securityPolicyScheduleTestRunUpdated(PolicyScheduleTestRunCgBuilder selection, Consumer<SecurityPolicyScheduleTestRunUpdatedArgs> options) {
        return $_field("securityPolicyScheduleTestRunUpdated", selection, new SecurityPolicyScheduleTestRunUpdatedArgs(), options);
    }

    /**
     * Triggered when a merge request the user is an assignee or a reviewer of is updated. Introduced in GitLab 17.9: Status: Experiment.
     */
    public SubscriptionCgBuilder userMergeRequestUpdated(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("userMergeRequestUpdated", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Triggered when a merge request the user is an assignee or a reviewer of is updated. Introduced in GitLab 17.9: Status: Experiment.
     */
    public SubscriptionCgBuilder userMergeRequestUpdated(MergeRequestCgBuilder selection) {
        return $_field("userMergeRequestUpdated", selection);
    }

    /**
     * Triggered when a merge request the user is an assignee or a reviewer of is updated. Introduced in GitLab 17.9: Status: Experiment.
     */
    public SubscriptionCgBuilder userMergeRequestUpdated(Consumer<MergeRequestCgBuilder> selection, Consumer<UserMergeRequestUpdatedArgs> options) {
        return $_field("userMergeRequestUpdated", new MergeRequestCgBuilder(), selection, new UserMergeRequestUpdatedArgs(), options);
    }

    /**
     * Triggered when a merge request the user is an assignee or a reviewer of is updated. Introduced in GitLab 17.9: Status: Experiment.
     */
    public SubscriptionCgBuilder userMergeRequestUpdated(MergeRequestCgBuilder selection, Consumer<UserMergeRequestUpdatedArgs> options) {
        return $_field("userMergeRequestUpdated", selection, new UserMergeRequestUpdatedArgs(), options);
    }

    /**
     * Triggered when a note is created. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteCreated(Consumer<NoteCgBuilder> selection) {
        return $_field("workItemNoteCreated", new NoteCgBuilder(), selection);
    }

    /**
     * Triggered when a note is created. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteCreated(NoteCgBuilder selection) {
        return $_field("workItemNoteCreated", selection);
    }

    /**
     * Triggered when a note is created. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteCreated(Consumer<NoteCgBuilder> selection, Consumer<WorkItemNoteCreatedArgs> options) {
        return $_field("workItemNoteCreated", new NoteCgBuilder(), selection, new WorkItemNoteCreatedArgs(), options);
    }

    /**
     * Triggered when a note is created. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteCreated(NoteCgBuilder selection, Consumer<WorkItemNoteCreatedArgs> options) {
        return $_field("workItemNoteCreated", selection, new WorkItemNoteCreatedArgs(), options);
    }

    /**
     * Triggered when a note is deleted. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteDeleted(Consumer<DeletedNoteCgBuilder> selection) {
        return $_field("workItemNoteDeleted", new DeletedNoteCgBuilder(), selection);
    }

    /**
     * Triggered when a note is deleted. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteDeleted(DeletedNoteCgBuilder selection) {
        return $_field("workItemNoteDeleted", selection);
    }

    /**
     * Triggered when a note is deleted. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteDeleted(Consumer<DeletedNoteCgBuilder> selection, Consumer<WorkItemNoteDeletedArgs> options) {
        return $_field("workItemNoteDeleted", new DeletedNoteCgBuilder(), selection, new WorkItemNoteDeletedArgs(), options);
    }

    /**
     * Triggered when a note is deleted. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteDeleted(DeletedNoteCgBuilder selection, Consumer<WorkItemNoteDeletedArgs> options) {
        return $_field("workItemNoteDeleted", selection, new WorkItemNoteDeletedArgs(), options);
    }

    /**
     * Triggered when a note is updated. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteUpdated(Consumer<NoteCgBuilder> selection) {
        return $_field("workItemNoteUpdated", new NoteCgBuilder(), selection);
    }

    /**
     * Triggered when a note is updated. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteUpdated(NoteCgBuilder selection) {
        return $_field("workItemNoteUpdated", selection);
    }

    /**
     * Triggered when a note is updated. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteUpdated(Consumer<NoteCgBuilder> selection, Consumer<WorkItemNoteUpdatedArgs> options) {
        return $_field("workItemNoteUpdated", new NoteCgBuilder(), selection, new WorkItemNoteUpdatedArgs(), options);
    }

    /**
     * Triggered when a note is updated. Introduced in GitLab 15.9: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemNoteUpdated(NoteCgBuilder selection, Consumer<WorkItemNoteUpdatedArgs> options) {
        return $_field("workItemNoteUpdated", selection, new WorkItemNoteUpdatedArgs(), options);
    }

    /**
     * Triggered when the configuration of a work item saved view is updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemSavedViewUpdated(Consumer<WorkItemSavedViewTypeCgBuilder> selection) {
        return $_field("workItemSavedViewUpdated", new WorkItemSavedViewTypeCgBuilder(), selection);
    }

    /**
     * Triggered when the configuration of a work item saved view is updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemSavedViewUpdated(WorkItemSavedViewTypeCgBuilder selection) {
        return $_field("workItemSavedViewUpdated", selection);
    }

    /**
     * Triggered when the configuration of a work item saved view is updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemSavedViewUpdated(Consumer<WorkItemSavedViewTypeCgBuilder> selection, Consumer<WorkItemSavedViewUpdatedArgs> options) {
        return $_field("workItemSavedViewUpdated", new WorkItemSavedViewTypeCgBuilder(), selection, new WorkItemSavedViewUpdatedArgs(), options);
    }

    /**
     * Triggered when the configuration of a work item saved view is updated. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SubscriptionCgBuilder workItemSavedViewUpdated(WorkItemSavedViewTypeCgBuilder selection, Consumer<WorkItemSavedViewUpdatedArgs> options) {
        return $_field("workItemSavedViewUpdated", selection, new WorkItemSavedViewUpdatedArgs(), options);
    }

    /**
     * Triggered when a work item is updated.
     */
    public SubscriptionCgBuilder workItemUpdated(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItemUpdated", new WorkItemCgBuilder(), selection);
    }

    /**
     * Triggered when a work item is updated.
     */
    public SubscriptionCgBuilder workItemUpdated(WorkItemCgBuilder selection) {
        return $_field("workItemUpdated", selection);
    }

    /**
     * Triggered when a work item is updated.
     */
    public SubscriptionCgBuilder workItemUpdated(Consumer<WorkItemCgBuilder> selection, Consumer<WorkItemUpdatedArgs> options) {
        return $_field("workItemUpdated", new WorkItemCgBuilder(), selection, new WorkItemUpdatedArgs(), options);
    }

    /**
     * Triggered when a work item is updated.
     */
    public SubscriptionCgBuilder workItemUpdated(WorkItemCgBuilder selection, Consumer<WorkItemUpdatedArgs> options) {
        return $_field("workItemUpdated", selection, new WorkItemUpdatedArgs(), options);
    }

    /**
     * Triggered when the checkpoints/events of a workflow is updated.
     */
    public SubscriptionCgBuilder workflowEventsUpdated(Consumer<DuoWorkflowEventCgBuilder> selection) {
        return $_field("workflowEventsUpdated", new DuoWorkflowEventCgBuilder(), selection);
    }

    /**
     * Triggered when the checkpoints/events of a workflow is updated.
     */
    public SubscriptionCgBuilder workflowEventsUpdated(DuoWorkflowEventCgBuilder selection) {
        return $_field("workflowEventsUpdated", selection);
    }

    /**
     * Triggered when the checkpoints/events of a workflow is updated.
     */
    public SubscriptionCgBuilder workflowEventsUpdated(Consumer<DuoWorkflowEventCgBuilder> selection, Consumer<WorkflowEventsUpdatedArgs> options) {
        return $_field("workflowEventsUpdated", new DuoWorkflowEventCgBuilder(), selection, new WorkflowEventsUpdatedArgs(), options);
    }

    /**
     * Triggered when the checkpoints/events of a workflow is updated.
     */
    public SubscriptionCgBuilder workflowEventsUpdated(DuoWorkflowEventCgBuilder selection, Consumer<WorkflowEventsUpdatedArgs> options) {
        return $_field("workflowEventsUpdated", selection, new WorkflowEventsUpdatedArgs(), options);
    }

    /**
     * Arguments of <code>aiCompletionResponse</code>. The required ones are always parameters of the method.
     */
    public static class AiCompletionResponseArgs extends CgFieldBuilder<AiCompletionResponseArgs> {

        public AiCompletionResponseArgs $_addAllArgs() {
            $_arg("resourceId");
            $_arg("userId");
            $_arg("clientSubscriptionId");
            $_arg("aiAction");
            return this;
        }

        /**
         * ID of the resource.
         */
        public AiCompletionResponseArgs resourceId() {
            return $_arg("resourceId");
        }

        /**
         * ID of the resource.
         */
        public AiCompletionResponseArgs resourceId(Consumer<CgArgBuilder> options) {
            return $_arg("resourceId", options);
        }

        /**
         * ID of the user.
         */
        public AiCompletionResponseArgs userId() {
            return $_arg("userId");
        }

        /**
         * ID of the user.
         */
        public AiCompletionResponseArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }

        /**
         * Client generated ID that be subscribed to, to receive a response for the mutation.
         */
        public AiCompletionResponseArgs clientSubscriptionId() {
            return $_arg("clientSubscriptionId");
        }

        /**
         * Client generated ID that be subscribed to, to receive a response for the mutation.
         */
        public AiCompletionResponseArgs clientSubscriptionId(Consumer<CgArgBuilder> options) {
            return $_arg("clientSubscriptionId", options);
        }

        /**
         * Name of the AI action performed as part of the mutation.
         */
        public AiCompletionResponseArgs aiAction() {
            return $_arg("aiAction");
        }

        /**
         * Name of the AI action performed as part of the mutation.
         */
        public AiCompletionResponseArgs aiAction(Consumer<CgArgBuilder> options) {
            return $_arg("aiAction", options);
        }
    }

    /**
     * Arguments of <code>cdApplicationHealthUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdApplicationHealthUpdatedArgs extends CgFieldBuilder<CdApplicationHealthUpdatedArgs> {

        public CdApplicationHealthUpdatedArgs $_addAllArgs() {
            $_arg("organizationId");
            return this;
        }

        /**
         * Global ID of the organization whose application health to watch.
         */
        public CdApplicationHealthUpdatedArgs organizationId() {
            return $_arg("organizationId");
        }

        /**
         * Global ID of the organization whose application health to watch.
         */
        public CdApplicationHealthUpdatedArgs organizationId(Consumer<CgArgBuilder> options) {
            return $_arg("organizationId", options);
        }
    }

    /**
     * Arguments of <code>cdDeploymentUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdDeploymentUpdatedArgs extends CgFieldBuilder<CdDeploymentUpdatedArgs> {

        public CdDeploymentUpdatedArgs $_addAllArgs() {
            $_arg("applicationId");
            return this;
        }

        /**
         * Global ID of the application whose deployments to watch.
         */
        public CdDeploymentUpdatedArgs applicationId() {
            return $_arg("applicationId");
        }

        /**
         * Global ID of the application whose deployments to watch.
         */
        public CdDeploymentUpdatedArgs applicationId(Consumer<CgArgBuilder> options) {
            return $_arg("applicationId", options);
        }
    }

    /**
     * Arguments of <code>cdEnvironmentServiceUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdEnvironmentServiceUpdatedArgs extends CgFieldBuilder<CdEnvironmentServiceUpdatedArgs> {

        public CdEnvironmentServiceUpdatedArgs $_addAllArgs() {
            $_arg("environmentId");
            return this;
        }

        /**
         * Global ID of the environment whose deployed services to watch.
         */
        public CdEnvironmentServiceUpdatedArgs environmentId() {
            return $_arg("environmentId");
        }

        /**
         * Global ID of the environment whose deployed services to watch.
         */
        public CdEnvironmentServiceUpdatedArgs environmentId(Consumer<CgArgBuilder> options) {
            return $_arg("environmentId", options);
        }
    }

    /**
     * Arguments of <code>cdRolloutGateUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdRolloutGateUpdatedArgs extends CgFieldBuilder<CdRolloutGateUpdatedArgs> {

        public CdRolloutGateUpdatedArgs $_addAllArgs() {
            $_arg("rolloutId");
            return this;
        }

        /**
         * Global ID of the rollout whose approval gates to watch.
         */
        public CdRolloutGateUpdatedArgs rolloutId() {
            return $_arg("rolloutId");
        }

        /**
         * Global ID of the rollout whose approval gates to watch.
         */
        public CdRolloutGateUpdatedArgs rolloutId(Consumer<CgArgBuilder> options) {
            return $_arg("rolloutId", options);
        }
    }

    /**
     * Arguments of <code>cdRolloutStepUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdRolloutStepUpdatedArgs extends CgFieldBuilder<CdRolloutStepUpdatedArgs> {

        public CdRolloutStepUpdatedArgs $_addAllArgs() {
            $_arg("rolloutId");
            return this;
        }

        /**
         * Global ID of the rollout whose steps to watch.
         */
        public CdRolloutStepUpdatedArgs rolloutId() {
            return $_arg("rolloutId");
        }

        /**
         * Global ID of the rollout whose steps to watch.
         */
        public CdRolloutStepUpdatedArgs rolloutId(Consumer<CgArgBuilder> options) {
            return $_arg("rolloutId", options);
        }
    }

    /**
     * Arguments of <code>cdRolloutUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdRolloutUpdatedArgs extends CgFieldBuilder<CdRolloutUpdatedArgs> {

        public CdRolloutUpdatedArgs $_addAllArgs() {
            $_arg("applicationId");
            return this;
        }

        /**
         * Global ID of the application whose rollouts to watch.
         */
        public CdRolloutUpdatedArgs applicationId() {
            return $_arg("applicationId");
        }

        /**
         * Global ID of the application whose rollouts to watch.
         */
        public CdRolloutUpdatedArgs applicationId(Consumer<CgArgBuilder> options) {
            return $_arg("applicationId", options);
        }
    }

    /**
     * Arguments of <code>cdServiceUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdServiceUpdatedArgs extends CgFieldBuilder<CdServiceUpdatedArgs> {

        public CdServiceUpdatedArgs $_addAllArgs() {
            $_arg("applicationId");
            return this;
        }

        /**
         * Global ID of the application whose services to watch.
         */
        public CdServiceUpdatedArgs applicationId() {
            return $_arg("applicationId");
        }

        /**
         * Global ID of the application whose services to watch.
         */
        public CdServiceUpdatedArgs applicationId(Consumer<CgArgBuilder> options) {
            return $_arg("applicationId", options);
        }
    }

    /**
     * Arguments of <code>cdVersionSetUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CdVersionSetUpdatedArgs extends CgFieldBuilder<CdVersionSetUpdatedArgs> {

        public CdVersionSetUpdatedArgs $_addAllArgs() {
            $_arg("applicationId");
            return this;
        }

        /**
         * Global ID of the application whose releases to watch.
         */
        public CdVersionSetUpdatedArgs applicationId() {
            return $_arg("applicationId");
        }

        /**
         * Global ID of the application whose releases to watch.
         */
        public CdVersionSetUpdatedArgs applicationId(Consumer<CgArgBuilder> options) {
            return $_arg("applicationId", options);
        }
    }

    /**
     * Arguments of <code>ciJobProcessed</code>. The required ones are always parameters of the method.
     */
    public static class CiJobProcessedArgs extends CgFieldBuilder<CiJobProcessedArgs> {

        public CiJobProcessedArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("withArtifacts");
            return this;
        }

        /**
         * Global ID of the project.
         */
        public CiJobProcessedArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project.
         */
        public CiJobProcessedArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Indicates if the job contains artifacts.
         */
        public CiJobProcessedArgs withArtifacts() {
            return $_arg("withArtifacts");
        }

        /**
         * Indicates if the job contains artifacts.
         */
        public CiJobProcessedArgs withArtifacts(Consumer<CgArgBuilder> options) {
            return $_arg("withArtifacts", options);
        }
    }

    /**
     * Arguments of <code>ciJobStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiJobStatusUpdatedArgs extends CgFieldBuilder<CiJobStatusUpdatedArgs> {

        public CiJobStatusUpdatedArgs $_addAllArgs() {
            $_arg("jobId");
            return this;
        }

        /**
         * Global ID of the job.
         */
        public CiJobStatusUpdatedArgs jobId() {
            return $_arg("jobId");
        }

        /**
         * Global ID of the job.
         */
        public CiJobStatusUpdatedArgs jobId(Consumer<CgArgBuilder> options) {
            return $_arg("jobId", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineCreationRequestsUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineCreationRequestsUpdatedArgs extends CgFieldBuilder<CiPipelineCreationRequestsUpdatedArgs> {

        public CiPipelineCreationRequestsUpdatedArgs $_addAllArgs() {
            $_arg("mergeRequestId");
            return this;
        }

        /**
         * Global ID of the merge request.
         */
        public CiPipelineCreationRequestsUpdatedArgs mergeRequestId() {
            return $_arg("mergeRequestId");
        }

        /**
         * Global ID of the merge request.
         */
        public CiPipelineCreationRequestsUpdatedArgs mergeRequestId(Consumer<CgArgBuilder> options) {
            return $_arg("mergeRequestId", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineScheduleStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineScheduleStatusUpdatedArgs extends CgFieldBuilder<CiPipelineScheduleStatusUpdatedArgs> {

        public CiPipelineScheduleStatusUpdatedArgs $_addAllArgs() {
            $_arg("projectId");
            return this;
        }

        /**
         * Global ID of the project.
         */
        public CiPipelineScheduleStatusUpdatedArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project.
         */
        public CiPipelineScheduleStatusUpdatedArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineStatusUpdatedArgs extends CgFieldBuilder<CiPipelineStatusUpdatedArgs> {

        public CiPipelineStatusUpdatedArgs $_addAllArgs() {
            $_arg("pipelineId");
            return this;
        }

        /**
         * Global ID of the pipeline.
         */
        public CiPipelineStatusUpdatedArgs pipelineId() {
            return $_arg("pipelineId");
        }

        /**
         * Global ID of the pipeline.
         */
        public CiPipelineStatusUpdatedArgs pipelineId(Consumer<CgArgBuilder> options) {
            return $_arg("pipelineId", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineStatusesUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineStatusesUpdatedArgs extends CgFieldBuilder<CiPipelineStatusesUpdatedArgs> {

        public CiPipelineStatusesUpdatedArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("projectFullPath");
            $_arg("sha");
            return this;
        }

        /**
         * Global ID of the project.
         */
        public CiPipelineStatusesUpdatedArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project.
         */
        public CiPipelineStatusesUpdatedArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Full path of the project.
         */
        public CiPipelineStatusesUpdatedArgs projectFullPath() {
            return $_arg("projectFullPath");
        }

        /**
         * Full path of the project.
         */
        public CiPipelineStatusesUpdatedArgs projectFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectFullPath", options);
        }

        /**
         * Filter updates to pipelines run for the given commit SHA.
         */
        public CiPipelineStatusesUpdatedArgs sha() {
            return $_arg("sha");
        }

        /**
         * Filter updates to pipelines run for the given commit SHA.
         */
        public CiPipelineStatusesUpdatedArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }
    }

    /**
     * Arguments of <code>ciStageStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiStageStatusUpdatedArgs extends CgFieldBuilder<CiStageStatusUpdatedArgs> {

        public CiStageStatusUpdatedArgs $_addAllArgs() {
            $_arg("stageId");
            return this;
        }

        /**
         * Global ID of the stage.
         */
        public CiStageStatusUpdatedArgs stageId() {
            return $_arg("stageId");
        }

        /**
         * Global ID of the stage.
         */
        public CiStageStatusUpdatedArgs stageId(Consumer<CgArgBuilder> options) {
            return $_arg("stageId", options);
        }
    }

    /**
     * Arguments of <code>ciStageUpdated</code>. The required ones are always parameters of the method.
     */
    public static class CiStageUpdatedArgs extends CgFieldBuilder<CiStageUpdatedArgs> {

        public CiStageUpdatedArgs $_addAllArgs() {
            $_arg("stageId");
            return this;
        }

        /**
         * Global ID of the stage.
         */
        public CiStageUpdatedArgs stageId() {
            return $_arg("stageId");
        }

        /**
         * Global ID of the stage.
         */
        public CiStageUpdatedArgs stageId(Consumer<CgArgBuilder> options) {
            return $_arg("stageId", options);
        }
    }

    /**
     * Arguments of <code>issuableAssigneesUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableAssigneesUpdatedArgs extends CgFieldBuilder<IssuableAssigneesUpdatedArgs> {

        public IssuableAssigneesUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableAssigneesUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableAssigneesUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableDatesUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableDatesUpdatedArgs extends CgFieldBuilder<IssuableDatesUpdatedArgs> {

        public IssuableDatesUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableDatesUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableDatesUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableDescriptionUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableDescriptionUpdatedArgs extends CgFieldBuilder<IssuableDescriptionUpdatedArgs> {

        public IssuableDescriptionUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableDescriptionUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableDescriptionUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableEpicUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableEpicUpdatedArgs extends CgFieldBuilder<IssuableEpicUpdatedArgs> {

        public IssuableEpicUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableEpicUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableEpicUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableHealthStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableHealthStatusUpdatedArgs extends CgFieldBuilder<IssuableHealthStatusUpdatedArgs> {

        public IssuableHealthStatusUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableHealthStatusUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableHealthStatusUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableIterationUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableIterationUpdatedArgs extends CgFieldBuilder<IssuableIterationUpdatedArgs> {

        public IssuableIterationUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableIterationUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableIterationUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableLabelsUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableLabelsUpdatedArgs extends CgFieldBuilder<IssuableLabelsUpdatedArgs> {

        public IssuableLabelsUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableLabelsUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableLabelsUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableMilestoneUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableMilestoneUpdatedArgs extends CgFieldBuilder<IssuableMilestoneUpdatedArgs> {

        public IssuableMilestoneUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableMilestoneUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableMilestoneUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableTitleUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableTitleUpdatedArgs extends CgFieldBuilder<IssuableTitleUpdatedArgs> {

        public IssuableTitleUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableTitleUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableTitleUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableTodoUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableTodoUpdatedArgs extends CgFieldBuilder<IssuableTodoUpdatedArgs> {

        public IssuableTodoUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableTodoUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableTodoUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issuableWeightUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssuableWeightUpdatedArgs extends CgFieldBuilder<IssuableWeightUpdatedArgs> {

        public IssuableWeightUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssuableWeightUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssuableWeightUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>issueCrmContactsUpdated</code>. The required ones are always parameters of the method.
     */
    public static class IssueCrmContactsUpdatedArgs extends CgFieldBuilder<IssueCrmContactsUpdatedArgs> {

        public IssueCrmContactsUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public IssueCrmContactsUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public IssueCrmContactsUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestAiSuggestedReviewersUpdated</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestAiSuggestedReviewersUpdatedArgs extends CgFieldBuilder<MergeRequestAiSuggestedReviewersUpdatedArgs> {

        public MergeRequestAiSuggestedReviewersUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestAiSuggestedReviewersUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestAiSuggestedReviewersUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestApprovalStateUpdated</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestApprovalStateUpdatedArgs extends CgFieldBuilder<MergeRequestApprovalStateUpdatedArgs> {

        public MergeRequestApprovalStateUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestApprovalStateUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestApprovalStateUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestDiffGenerated</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestDiffGeneratedArgs extends CgFieldBuilder<MergeRequestDiffGeneratedArgs> {

        public MergeRequestDiffGeneratedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestDiffGeneratedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestDiffGeneratedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestMergeStatusUpdated</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestMergeStatusUpdatedArgs extends CgFieldBuilder<MergeRequestMergeStatusUpdatedArgs> {

        public MergeRequestMergeStatusUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestMergeStatusUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestMergeStatusUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestReviewersUpdated</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestReviewersUpdatedArgs extends CgFieldBuilder<MergeRequestReviewersUpdatedArgs> {

        public MergeRequestReviewersUpdatedArgs $_addAllArgs() {
            $_arg("issuableId");
            return this;
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestReviewersUpdatedArgs issuableId() {
            return $_arg("issuableId");
        }

        /**
         * ID of the issuable.
         */
        public MergeRequestReviewersUpdatedArgs issuableId(Consumer<CgArgBuilder> options) {
            return $_arg("issuableId", options);
        }
    }

    /**
     * Arguments of <code>namespaceWorkItemChanges</code>. The required ones are always parameters of the method.
     */
    public static class NamespaceWorkItemChangesArgs extends CgFieldBuilder<NamespaceWorkItemChangesArgs> {

        public NamespaceWorkItemChangesArgs $_addAllArgs() {
            $_arg("namespaceId");
            return this;
        }

        /**
         * Namespace to receive work item updates for.
         */
        public NamespaceWorkItemChangesArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Namespace to receive work item updates for.
         */
        public NamespaceWorkItemChangesArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyProjectCreated</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyProjectCreatedArgs extends CgFieldBuilder<SecurityPolicyProjectCreatedArgs> {

        public SecurityPolicyProjectCreatedArgs $_addAllArgs() {
            $_arg("fullPath");
            return this;
        }

        /**
         * Full path of the project or group.
         */
        public SecurityPolicyProjectCreatedArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the project or group.
         */
        public SecurityPolicyProjectCreatedArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyScheduleTestRunUpdated</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyScheduleTestRunUpdatedArgs extends CgFieldBuilder<SecurityPolicyScheduleTestRunUpdatedArgs> {

        public SecurityPolicyScheduleTestRunUpdatedArgs $_addAllArgs() {
            $_arg("testRunId");
            return this;
        }

        /**
         * Global ID of the policy schedule test run.
         */
        public SecurityPolicyScheduleTestRunUpdatedArgs testRunId() {
            return $_arg("testRunId");
        }

        /**
         * Global ID of the policy schedule test run.
         */
        public SecurityPolicyScheduleTestRunUpdatedArgs testRunId(Consumer<CgArgBuilder> options) {
            return $_arg("testRunId", options);
        }
    }

    /**
     * Arguments of <code>userMergeRequestUpdated</code>. The required ones are always parameters of the method.
     */
    public static class UserMergeRequestUpdatedArgs extends CgFieldBuilder<UserMergeRequestUpdatedArgs> {

        public UserMergeRequestUpdatedArgs $_addAllArgs() {
            $_arg("userId");
            return this;
        }

        /**
         * ID of the user.
         */
        public UserMergeRequestUpdatedArgs userId() {
            return $_arg("userId");
        }

        /**
         * ID of the user.
         */
        public UserMergeRequestUpdatedArgs userId(Consumer<CgArgBuilder> options) {
            return $_arg("userId", options);
        }
    }

    /**
     * Arguments of <code>workItemNoteCreated</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemNoteCreatedArgs extends CgFieldBuilder<WorkItemNoteCreatedArgs> {

        public WorkItemNoteCreatedArgs $_addAllArgs() {
            $_arg("noteableId");
            return this;
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteCreatedArgs noteableId() {
            return $_arg("noteableId");
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteCreatedArgs noteableId(Consumer<CgArgBuilder> options) {
            return $_arg("noteableId", options);
        }
    }

    /**
     * Arguments of <code>workItemNoteDeleted</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemNoteDeletedArgs extends CgFieldBuilder<WorkItemNoteDeletedArgs> {

        public WorkItemNoteDeletedArgs $_addAllArgs() {
            $_arg("noteableId");
            return this;
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteDeletedArgs noteableId() {
            return $_arg("noteableId");
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteDeletedArgs noteableId(Consumer<CgArgBuilder> options) {
            return $_arg("noteableId", options);
        }
    }

    /**
     * Arguments of <code>workItemNoteUpdated</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemNoteUpdatedArgs extends CgFieldBuilder<WorkItemNoteUpdatedArgs> {

        public WorkItemNoteUpdatedArgs $_addAllArgs() {
            $_arg("noteableId");
            return this;
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteUpdatedArgs noteableId() {
            return $_arg("noteableId");
        }

        /**
         * ID of the noteable.
         */
        public WorkItemNoteUpdatedArgs noteableId(Consumer<CgArgBuilder> options) {
            return $_arg("noteableId", options);
        }
    }

    /**
     * Arguments of <code>workItemSavedViewUpdated</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemSavedViewUpdatedArgs extends CgFieldBuilder<WorkItemSavedViewUpdatedArgs> {

        public WorkItemSavedViewUpdatedArgs $_addAllArgs() {
            $_arg("savedViewId");
            return this;
        }

        /**
         * ID of the saved view.
         */
        public WorkItemSavedViewUpdatedArgs savedViewId() {
            return $_arg("savedViewId");
        }

        /**
         * ID of the saved view.
         */
        public WorkItemSavedViewUpdatedArgs savedViewId(Consumer<CgArgBuilder> options) {
            return $_arg("savedViewId", options);
        }
    }

    /**
     * Arguments of <code>workItemUpdated</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemUpdatedArgs extends CgFieldBuilder<WorkItemUpdatedArgs> {

        public WorkItemUpdatedArgs $_addAllArgs() {
            $_arg("workItemId");
            return this;
        }

        /**
         * ID of the work item.
         */
        public WorkItemUpdatedArgs workItemId() {
            return $_arg("workItemId");
        }

        /**
         * ID of the work item.
         */
        public WorkItemUpdatedArgs workItemId(Consumer<CgArgBuilder> options) {
            return $_arg("workItemId", options);
        }
    }

    /**
     * Arguments of <code>workflowEventsUpdated</code>. The required ones are always parameters of the method.
     */
    public static class WorkflowEventsUpdatedArgs extends CgFieldBuilder<WorkflowEventsUpdatedArgs> {

        public WorkflowEventsUpdatedArgs $_addAllArgs() {
            $_arg("workflowId");
            return this;
        }

        /**
         * Workflow ID to fetch duo workflow.
         */
        public WorkflowEventsUpdatedArgs workflowId() {
            return $_arg("workflowId");
        }

        /**
         * Workflow ID to fetch duo workflow.
         */
        public WorkflowEventsUpdatedArgs workflowId(Consumer<CgArgBuilder> options) {
            return $_arg("workflowId", options);
        }
    }
}
