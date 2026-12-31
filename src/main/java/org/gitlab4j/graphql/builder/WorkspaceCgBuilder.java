package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a remote development workspace
 */
public class WorkspaceCgBuilder extends CgTypeBuilder<WorkspaceCgBuilder> {

    public WorkspaceCgBuilder() {
        super("Workspace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkspaceCgBuilder $_addAllFields() {
        $_field("actualState");
        $_field("createdAt");
        $_field("deploymentResourceVersion");
        $_field("desiredState");
        $_field("desiredStateUpdatedAt");
        $_field("devfile");
        $_field("devfilePath");
        $_field("id");
        $_field("name");
        $_field("namespace");
        $_field("processedDevfile");
        $_field("projectId");
        $_field("projectRef");
        $_field("respondedToAgentAt");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * Actual state of the workspace.
     */
    public WorkspaceCgBuilder actualState() {
        return $_field("actualState");
    }

    /**
     * Actual state of the workspace.
     */
    public WorkspaceCgBuilder actualState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last update to the actual state. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkspaceCgBuilder actualStateUpdatedAt() {
        return $_field("actualStateUpdatedAt");
    }

    /**
     * Timestamp of the last update to the actual state. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkspaceCgBuilder actualStateUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualStateUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes agent associated with the workspace.
     */
    public WorkspaceCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Kubernetes agent associated with the workspace.
     */
    public WorkspaceCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Kubernetes agent associated with the workspace.
     */
    public WorkspaceCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes agent associated with the workspace.
     */
    public WorkspaceCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the workspace was created.
     */
    public WorkspaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the workspace was created.
     */
    public WorkspaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the deployment resource for the workspace.
     */
    public WorkspaceCgBuilder deploymentResourceVersion() {
        return $_field("deploymentResourceVersion");
    }

    /**
     * Version of the deployment resource for the workspace.
     */
    public WorkspaceCgBuilder deploymentResourceVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploymentResourceVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Desired state of the workspace.
     */
    public WorkspaceCgBuilder desiredState() {
        return $_field("desiredState");
    }

    /**
     * Desired state of the workspace.
     */
    public WorkspaceCgBuilder desiredState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("desiredState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last update to the desired state.
     */
    public WorkspaceCgBuilder desiredStateUpdatedAt() {
        return $_field("desiredStateUpdatedAt");
    }

    /**
     * Timestamp of the last update to the desired state.
     */
    public WorkspaceCgBuilder desiredStateUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("desiredStateUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source YAML of the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder devfile() {
        return $_field("devfile");
    }

    /**
     * Source YAML of the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder devfile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("devfile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder devfilePath() {
        return $_field("devfilePath");
    }

    /**
     * Path to the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder devfilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("devfilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git reference that contains the devfile used to configure the workspace. Deprecated in GitLab 17.8: Field is renamed to project_ref.
     *
     * @deprecated Field is renamed to project_ref. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public WorkspaceCgBuilder devfileRef() {
        return $_field("devfileRef");
    }

    /**
     * Git reference that contains the devfile used to configure the workspace. Deprecated in GitLab 17.8: Field is renamed to project_ref.
     *
     * @deprecated Field is renamed to project_ref. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public WorkspaceCgBuilder devfileRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("devfileRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the devfile used to configure the workspace. Deprecated in GitLab 17.8: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public WorkspaceCgBuilder devfileWebUrl() {
        return $_field("devfileWebUrl");
    }

    /**
     * Web URL of the devfile used to configure the workspace. Deprecated in GitLab 17.8: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public WorkspaceCgBuilder devfileWebUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("devfileWebUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Editor used to configure the workspace. Must match a configured template. Deprecated in GitLab 17.5: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public WorkspaceCgBuilder editor() {
        return $_field("editor");
    }

    /**
     * Editor used to configure the workspace. Must match a configured template. Deprecated in GitLab 17.5: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public WorkspaceCgBuilder editor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Forces all resources to be included for the workspaceduring the next reconciliation with the agent. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkspaceCgBuilder forceIncludeAllResources() {
        return $_field("forceIncludeAllResources");
    }

    /**
     * Forces all resources to be included for the workspaceduring the next reconciliation with the agent. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkspaceCgBuilder forceIncludeAllResources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceIncludeAllResources", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the workspace.
     */
    public WorkspaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the workspace.
     */
    public WorkspaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of hours until the workspace automatically terminates. Deprecated in GitLab 17.9: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.9.
     */
    @Deprecated
    public WorkspaceCgBuilder maxHoursBeforeTermination() {
        return $_field("maxHoursBeforeTermination");
    }

    /**
     * Number of hours until the workspace automatically terminates. Deprecated in GitLab 17.9: Field is not used.
     *
     * @deprecated Field is not used. Deprecated in GitLab 17.9.
     */
    @Deprecated
    public WorkspaceCgBuilder maxHoursBeforeTermination(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxHoursBeforeTermination", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the workspace in Kubernetes.
     */
    public WorkspaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the workspace in Kubernetes.
     */
    public WorkspaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the workspace in Kubernetes.
     */
    public WorkspaceCgBuilder namespace() {
        return $_field("namespace");
    }

    /**
     * Namespace of the workspace in Kubernetes.
     */
    public WorkspaceCgBuilder namespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Processed YAML of the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder processedDevfile() {
        return $_field("processedDevfile");
    }

    /**
     * Processed YAML of the devfile used to configure the workspace.
     */
    public WorkspaceCgBuilder processedDevfile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("processedDevfile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project that contains the devfile for the workspace.
     */
    public WorkspaceCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the project that contains the devfile for the workspace.
     */
    public WorkspaceCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git reference that contains the devfile used to configure the workspace, and that will be cloned into the workspace
     */
    public WorkspaceCgBuilder projectRef() {
        return $_field("projectRef");
    }

    /**
     * Git reference that contains the devfile used to configure the workspace, and that will be cloned into the workspace
     */
    public WorkspaceCgBuilder projectRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last response sent to the GitLab agent for Kubernetes for the workspace.
     */
    public WorkspaceCgBuilder respondedToAgentAt() {
        return $_field("respondedToAgentAt");
    }

    /**
     * Timestamp of the last response sent to the GitLab agent for Kubernetes for the workspace.
     */
    public WorkspaceCgBuilder respondedToAgentAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("respondedToAgentAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last update to any mutable workspace property.
     */
    public WorkspaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the last update to any mutable workspace property.
     */
    public WorkspaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the workspace.
     */
    public WorkspaceCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the workspace.
     */
    public WorkspaceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the workspace.
     */
    public WorkspaceCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Owner of the workspace.
     */
    public WorkspaceCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Owner of the workspace.
     */
    public WorkspaceCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Owner of the workspace.
     */
    public WorkspaceCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User defined variables associated with the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspaceCgBuilder workspaceVariables(Consumer<WorkspaceVariableConnectionCgBuilder> selection) {
        return $_field("workspaceVariables", new WorkspaceVariableConnectionCgBuilder(), selection);
    }

    /**
     * User defined variables associated with the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspaceCgBuilder workspaceVariables(WorkspaceVariableConnectionCgBuilder selection) {
        return $_field("workspaceVariables", selection);
    }

    /**
     * User defined variables associated with the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspaceCgBuilder workspaceVariables(Consumer<WorkspaceVariableConnectionCgBuilder> selection, Consumer<WorkspaceVariablesArgs> options) {
        return $_field("workspaceVariables", new WorkspaceVariableConnectionCgBuilder(), selection, new WorkspaceVariablesArgs(), options);
    }

    /**
     * User defined variables associated with the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspaceCgBuilder workspaceVariables(WorkspaceVariableConnectionCgBuilder selection, Consumer<WorkspaceVariablesArgs> options) {
        return $_field("workspaceVariables", selection, new WorkspaceVariablesArgs(), options);
    }

    /**
     * Version of the associated WorkspacesAgentConfig for the workspace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkspaceCgBuilder workspacesAgentConfigVersion() {
        return $_field("workspacesAgentConfigVersion");
    }

    /**
     * Version of the associated WorkspacesAgentConfig for the workspace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public WorkspaceCgBuilder workspacesAgentConfigVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workspacesAgentConfigVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>workspaceVariables</code>. The required ones are always parameters of the method.
     */
    public static class WorkspaceVariablesArgs extends CgFieldBuilder<WorkspaceVariablesArgs> {

        public WorkspaceVariablesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspaceVariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspaceVariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspaceVariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspaceVariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspaceVariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspaceVariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspaceVariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspaceVariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
