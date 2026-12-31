package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment rollout.
 */
public class CdRolloutCgBuilder extends CgTypeBuilder<CdRolloutCgBuilder> {

    public CdRolloutCgBuilder() {
        super("CdRollout");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        $_field("id");
        $_field("iid");
        $_field("startedAt");
        $_field("state");
        $_field("updatedAt");
        $_field("workflowRef");
        return this;
    }

    /**
     * Application the rollout belongs to.
     */
    public CdRolloutCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application the rollout belongs to.
     */
    public CdRolloutCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application the rollout belongs to.
     */
    public CdRolloutCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application the rollout belongs to.
     */
    public CdRolloutCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow definition the rollout was created from. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder applicationFlowDefinition(Consumer<CdApplicationFlowDefinitionCgBuilder> selection) {
        return $_field("applicationFlowDefinition", new CdApplicationFlowDefinitionCgBuilder(), selection);
    }

    /**
     * Flow definition the rollout was created from. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder applicationFlowDefinition(CdApplicationFlowDefinitionCgBuilder selection) {
        return $_field("applicationFlowDefinition", selection);
    }

    /**
     * Flow definition the rollout was created from. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder applicationFlowDefinition(Consumer<CdApplicationFlowDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applicationFlowDefinition", new CdApplicationFlowDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow definition the rollout was created from. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder applicationFlowDefinition(CdApplicationFlowDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applicationFlowDefinition", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the rollout has an open approval gate awaiting a decision, derived from its transition journal. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder awaitingApproval() {
        return $_field("awaitingApproval");
    }

    /**
     * Indicates whether the rollout has an open approval gate awaiting a decision, derived from its transition journal. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder awaitingApproval(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awaitingApproval", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout was created.
     */
    public CdRolloutCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the rollout was created.
     */
    public CdRolloutCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout finished.
     */
    public CdRolloutCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp of when the rollout finished.
     */
    public CdRolloutCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval gates recorded against the rollout, in the order they were opened, derived from its transition journal. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdRolloutCgBuilder gates(Consumer<CdRolloutGateCgBuilder> selection) {
        return $_field("gates", new CdRolloutGateCgBuilder(), selection);
    }

    /**
     * Approval gates recorded against the rollout, in the order they were opened, derived from its transition journal. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdRolloutCgBuilder gates(CdRolloutGateCgBuilder selection) {
        return $_field("gates", selection);
    }

    /**
     * Approval gates recorded against the rollout, in the order they were opened, derived from its transition journal. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdRolloutCgBuilder gates(Consumer<CdRolloutGateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gates", new CdRolloutGateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval gates recorded against the rollout, in the order they were opened, derived from its transition journal. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdRolloutCgBuilder gates(CdRolloutGateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gates", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rollout.
     */
    public CdRolloutCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rollout.
     */
    public CdRolloutCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the rollout, unique and user-facing within its application.
     */
    public CdRolloutCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the rollout, unique and user-facing within its application.
     */
    public CdRolloutCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environments of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutEnvironments(Consumer<CdRolloutEnvironmentConnectionCgBuilder> selection) {
        return $_field("rolloutEnvironments", new CdRolloutEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Rollout environments of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutEnvironments(CdRolloutEnvironmentConnectionCgBuilder selection) {
        return $_field("rolloutEnvironments", selection);
    }

    /**
     * Rollout environments of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutEnvironments(Consumer<CdRolloutEnvironmentConnectionCgBuilder> selection, Consumer<RolloutEnvironmentsArgs> options) {
        return $_field("rolloutEnvironments", new CdRolloutEnvironmentConnectionCgBuilder(), selection, new RolloutEnvironmentsArgs(), options);
    }

    /**
     * Rollout environments of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutEnvironments(CdRolloutEnvironmentConnectionCgBuilder selection, Consumer<RolloutEnvironmentsArgs> options) {
        return $_field("rolloutEnvironments", selection, new RolloutEnvironmentsArgs(), options);
    }

    /**
     * Top-level nodes of the rollout flow definition tree, in position order. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutSteps(Consumer<CdRolloutStepCgBuilder> selection) {
        return $_field("rolloutSteps", new CdRolloutStepCgBuilder(), selection);
    }

    /**
     * Top-level nodes of the rollout flow definition tree, in position order. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutSteps(CdRolloutStepCgBuilder selection) {
        return $_field("rolloutSteps", selection);
    }

    /**
     * Top-level nodes of the rollout flow definition tree, in position order. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutSteps(Consumer<CdRolloutStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutSteps", new CdRolloutStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level nodes of the rollout flow definition tree, in position order. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutSteps(CdRolloutStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutSteps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Transition journal of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutTransitions(Consumer<CdRolloutTransitionConnectionCgBuilder> selection) {
        return $_field("rolloutTransitions", new CdRolloutTransitionConnectionCgBuilder(), selection);
    }

    /**
     * Transition journal of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutTransitions(CdRolloutTransitionConnectionCgBuilder selection) {
        return $_field("rolloutTransitions", selection);
    }

    /**
     * Transition journal of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutTransitions(Consumer<CdRolloutTransitionConnectionCgBuilder> selection, Consumer<RolloutTransitionsArgs> options) {
        return $_field("rolloutTransitions", new CdRolloutTransitionConnectionCgBuilder(), selection, new RolloutTransitionsArgs(), options);
    }

    /**
     * Transition journal of the rollout. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutCgBuilder rolloutTransitions(CdRolloutTransitionConnectionCgBuilder selection, Consumer<RolloutTransitionsArgs> options) {
        return $_field("rolloutTransitions", selection, new RolloutTransitionsArgs(), options);
    }

    /**
     * Timestamp of when the rollout started.
     */
    public CdRolloutCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp of when the rollout started.
     */
    public CdRolloutCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the rollout.
     */
    public CdRolloutCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the rollout.
     */
    public CdRolloutCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the rollout, derived from its transition journal. Null if the rollout was triggered by a non-user principal (for example, a policy or schedule). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder triggeredByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("triggeredByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the rollout, derived from its transition journal. Null if the rollout was triggered by a non-user principal (for example, a policy or schedule). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder triggeredByUser(UserCoreCgBuilder selection) {
        return $_field("triggeredByUser", selection);
    }

    /**
     * User who triggered the rollout, derived from its transition journal. Null if the rollout was triggered by a non-user principal (for example, a policy or schedule). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder triggeredByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the rollout, derived from its transition journal. Null if the rollout was triggered by a non-user principal (for example, a policy or schedule). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdRolloutCgBuilder triggeredByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout was last updated.
     */
    public CdRolloutCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the rollout was last updated.
     */
    public CdRolloutCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version set the rollout deploys.
     */
    public CdRolloutCgBuilder versionSet(Consumer<CdVersionSetCgBuilder> selection) {
        return $_field("versionSet", new CdVersionSetCgBuilder(), selection);
    }

    /**
     * Version set the rollout deploys.
     */
    public CdRolloutCgBuilder versionSet(CdVersionSetCgBuilder selection) {
        return $_field("versionSet", selection);
    }

    /**
     * Version set the rollout deploys.
     */
    public CdRolloutCgBuilder versionSet(Consumer<CdVersionSetCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionSet", new CdVersionSetCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version set the rollout deploys.
     */
    public CdRolloutCgBuilder versionSet(CdVersionSetCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionSet", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workflow reference of the rollout.
     */
    public CdRolloutCgBuilder workflowRef() {
        return $_field("workflowRef");
    }

    /**
     * Workflow reference of the rollout.
     */
    public CdRolloutCgBuilder workflowRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflowRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>rolloutEnvironments</code>. The required ones are always parameters of the method.
     */
    public static class RolloutEnvironmentsArgs extends CgFieldBuilder<RolloutEnvironmentsArgs> {

        public RolloutEnvironmentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutEnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutEnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutEnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutEnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>rolloutTransitions</code>. The required ones are always parameters of the method.
     */
    public static class RolloutTransitionsArgs extends CgFieldBuilder<RolloutTransitionsArgs> {

        public RolloutTransitionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutTransitionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutTransitionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutTransitionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutTransitionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutTransitionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutTransitionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutTransitionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutTransitionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
