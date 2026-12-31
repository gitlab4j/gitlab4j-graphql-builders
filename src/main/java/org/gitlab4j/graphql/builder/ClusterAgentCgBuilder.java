package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ClusterAgentCgBuilder extends CgTypeBuilder<ClusterAgentCgBuilder> {

    public ClusterAgentCgBuilder() {
        super("ClusterAgent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("isReceptive");
        $_field("name");
        $_field("updatedAt");
        $_field("webPath");
        return this;
    }

    /**
     * Recent activity for the cluster agent.
     */
    public ClusterAgentCgBuilder activityEvents(Consumer<ClusterAgentActivityEventConnectionCgBuilder> selection) {
        return $_field("activityEvents", new ClusterAgentActivityEventConnectionCgBuilder(), selection);
    }

    /**
     * Recent activity for the cluster agent.
     */
    public ClusterAgentCgBuilder activityEvents(ClusterAgentActivityEventConnectionCgBuilder selection) {
        return $_field("activityEvents", selection);
    }

    /**
     * Recent activity for the cluster agent.
     */
    public ClusterAgentCgBuilder activityEvents(Consumer<ClusterAgentActivityEventConnectionCgBuilder> selection, Consumer<ActivityEventsArgs> options) {
        return $_field("activityEvents", new ClusterAgentActivityEventConnectionCgBuilder(), selection, new ActivityEventsArgs(), options);
    }

    /**
     * Recent activity for the cluster agent.
     */
    public ClusterAgentCgBuilder activityEvents(ClusterAgentActivityEventConnectionCgBuilder selection, Consumer<ActivityEventsArgs> options) {
        return $_field("activityEvents", selection, new ActivityEventsArgs(), options);
    }

    /**
     * Active connections for the cluster agent
     */
    public ClusterAgentCgBuilder connections(Consumer<ConnectedAgentConnectionCgBuilder> selection) {
        return $_field("connections", new ConnectedAgentConnectionCgBuilder(), selection);
    }

    /**
     * Active connections for the cluster agent
     */
    public ClusterAgentCgBuilder connections(ConnectedAgentConnectionCgBuilder selection) {
        return $_field("connections", selection);
    }

    /**
     * Active connections for the cluster agent
     */
    public ClusterAgentCgBuilder connections(Consumer<ConnectedAgentConnectionCgBuilder> selection, Consumer<ConnectionsArgs> options) {
        return $_field("connections", new ConnectedAgentConnectionCgBuilder(), selection, new ConnectionsArgs(), options);
    }

    /**
     * Active connections for the cluster agent
     */
    public ClusterAgentCgBuilder connections(ConnectedAgentConnectionCgBuilder selection, Consumer<ConnectionsArgs> options) {
        return $_field("connections", selection, new ConnectionsArgs(), options);
    }

    /**
     * Timestamp the cluster agent was created.
     */
    public ClusterAgentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the cluster agent was created.
     */
    public ClusterAgentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User object, containing information about the person who created the agent.
     */
    public ClusterAgentCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User object, containing information about the person who created the agent.
     */
    public ClusterAgentCgBuilder createdByUser(UserCoreCgBuilder selection) {
        return $_field("createdByUser", selection);
    }

    /**
     * User object, containing information about the person who created the agent.
     */
    public ClusterAgentCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User object, containing information about the person who created the agent.
     */
    public ClusterAgentCgBuilder createdByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the cluster agent.
     */
    public ClusterAgentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the cluster agent.
     */
    public ClusterAgentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the cluster agent is receptive or not.
     */
    public ClusterAgentCgBuilder isReceptive() {
        return $_field("isReceptive");
    }

    /**
     * Whether the cluster agent is receptive or not.
     */
    public ClusterAgentCgBuilder isReceptive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isReceptive", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the cluster agent.
     */
    public ClusterAgentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the cluster agent.
     */
    public ClusterAgentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the cluster agent is associated with.
     */
    public ClusterAgentCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the cluster agent is associated with.
     */
    public ClusterAgentCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the cluster agent is associated with.
     */
    public ClusterAgentCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the cluster agent is associated with.
     */
    public ClusterAgentCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tokens associated with the cluster agent.
     */
    public ClusterAgentCgBuilder tokens(Consumer<ClusterAgentTokenConnectionCgBuilder> selection) {
        return $_field("tokens", new ClusterAgentTokenConnectionCgBuilder(), selection);
    }

    /**
     * Tokens associated with the cluster agent.
     */
    public ClusterAgentCgBuilder tokens(ClusterAgentTokenConnectionCgBuilder selection) {
        return $_field("tokens", selection);
    }

    /**
     * Tokens associated with the cluster agent.
     */
    public ClusterAgentCgBuilder tokens(Consumer<ClusterAgentTokenConnectionCgBuilder> selection, Consumer<TokensArgs> options) {
        return $_field("tokens", new ClusterAgentTokenConnectionCgBuilder(), selection, new TokensArgs(), options);
    }

    /**
     * Tokens associated with the cluster agent.
     */
    public ClusterAgentCgBuilder tokens(ClusterAgentTokenConnectionCgBuilder selection, Consumer<TokensArgs> options) {
        return $_field("tokens", selection, new TokensArgs(), options);
    }

    /**
     * Timestamp the cluster agent was updated.
     */
    public ClusterAgentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the cluster agent was updated.
     */
    public ClusterAgentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL configurations for the cluster agent in case it is a receptive agent.
     */
    public ClusterAgentCgBuilder urlConfigurations(Consumer<ClusterAgentUrlConfigurationConnectionCgBuilder> selection) {
        return $_field("urlConfigurations", new ClusterAgentUrlConfigurationConnectionCgBuilder(), selection);
    }

    /**
     * URL configurations for the cluster agent in case it is a receptive agent.
     */
    public ClusterAgentCgBuilder urlConfigurations(ClusterAgentUrlConfigurationConnectionCgBuilder selection) {
        return $_field("urlConfigurations", selection);
    }

    /**
     * URL configurations for the cluster agent in case it is a receptive agent.
     */
    public ClusterAgentCgBuilder urlConfigurations(Consumer<ClusterAgentUrlConfigurationConnectionCgBuilder> selection, Consumer<UrlConfigurationsArgs> options) {
        return $_field("urlConfigurations", new ClusterAgentUrlConfigurationConnectionCgBuilder(), selection, new UrlConfigurationsArgs(), options);
    }

    /**
     * URL configurations for the cluster agent in case it is a receptive agent.
     */
    public ClusterAgentCgBuilder urlConfigurations(ClusterAgentUrlConfigurationConnectionCgBuilder selection, Consumer<UrlConfigurationsArgs> options) {
        return $_field("urlConfigurations", selection, new UrlConfigurationsArgs(), options);
    }

    /**
     * User access config for the cluster agent.
     */
    public ClusterAgentCgBuilder userAccessAuthorizations(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection) {
        return $_field("userAccessAuthorizations", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection);
    }

    /**
     * User access config for the cluster agent.
     */
    public ClusterAgentCgBuilder userAccessAuthorizations(ClusterAgentAuthorizationUserAccessCgBuilder selection) {
        return $_field("userAccessAuthorizations", selection);
    }

    /**
     * User access config for the cluster agent.
     */
    public ClusterAgentCgBuilder userAccessAuthorizations(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userAccessAuthorizations", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User access config for the cluster agent.
     */
    public ClusterAgentCgBuilder userAccessAuthorizations(ClusterAgentAuthorizationUserAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userAccessAuthorizations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container images reported on the agent vulnerabilities.
     */
    public ClusterAgentCgBuilder vulnerabilityImages(Consumer<VulnerabilityContainerImageConnectionCgBuilder> selection) {
        return $_field("vulnerabilityImages", new VulnerabilityContainerImageConnectionCgBuilder(), selection);
    }

    /**
     * Container images reported on the agent vulnerabilities.
     */
    public ClusterAgentCgBuilder vulnerabilityImages(VulnerabilityContainerImageConnectionCgBuilder selection) {
        return $_field("vulnerabilityImages", selection);
    }

    /**
     * Container images reported on the agent vulnerabilities.
     */
    public ClusterAgentCgBuilder vulnerabilityImages(Consumer<VulnerabilityContainerImageConnectionCgBuilder> selection, Consumer<VulnerabilityImagesArgs> options) {
        return $_field("vulnerabilityImages", new VulnerabilityContainerImageConnectionCgBuilder(), selection, new VulnerabilityImagesArgs(), options);
    }

    /**
     * Container images reported on the agent vulnerabilities.
     */
    public ClusterAgentCgBuilder vulnerabilityImages(VulnerabilityContainerImageConnectionCgBuilder selection, Consumer<VulnerabilityImagesArgs> options) {
        return $_field("vulnerabilityImages", selection, new VulnerabilityImagesArgs(), options);
    }

    /**
     * Web path of the cluster agent.
     */
    public ClusterAgentCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the cluster agent.
     */
    public ClusterAgentCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workspaces associated with the agent.
     */
    public ClusterAgentCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection);
    }

    /**
     * Workspaces associated with the agent.
     */
    public ClusterAgentCgBuilder workspaces(WorkspaceConnectionCgBuilder selection) {
        return $_field("workspaces", selection);
    }

    /**
     * Workspaces associated with the agent.
     */
    public ClusterAgentCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection, new WorkspacesArgs(), options);
    }

    /**
     * Workspaces associated with the agent.
     */
    public ClusterAgentCgBuilder workspaces(WorkspaceConnectionCgBuilder selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", selection, new WorkspacesArgs(), options);
    }

    /**
     * Workspaces agent config for the cluster agent. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ClusterAgentCgBuilder workspacesAgentConfig(Consumer<WorkspacesAgentConfigCgBuilder> selection) {
        return $_field("workspacesAgentConfig", new WorkspacesAgentConfigCgBuilder(), selection);
    }

    /**
     * Workspaces agent config for the cluster agent. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ClusterAgentCgBuilder workspacesAgentConfig(WorkspacesAgentConfigCgBuilder selection) {
        return $_field("workspacesAgentConfig", selection);
    }

    /**
     * Workspaces agent config for the cluster agent. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ClusterAgentCgBuilder workspacesAgentConfig(Consumer<WorkspacesAgentConfigCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workspacesAgentConfig", new WorkspacesAgentConfigCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workspaces agent config for the cluster agent. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ClusterAgentCgBuilder workspacesAgentConfig(WorkspacesAgentConfigCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workspacesAgentConfig", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>activityEvents</code>. The required ones are always parameters of the method.
     */
    public static class ActivityEventsArgs extends CgFieldBuilder<ActivityEventsArgs> {

        public ActivityEventsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ActivityEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ActivityEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ActivityEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ActivityEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ActivityEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ActivityEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ActivityEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ActivityEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>connections</code>. The required ones are always parameters of the method.
     */
    public static class ConnectionsArgs extends CgFieldBuilder<ConnectionsArgs> {

        public ConnectionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ConnectionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ConnectionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ConnectionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ConnectionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ConnectionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ConnectionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ConnectionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ConnectionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>tokens</code>. The required ones are always parameters of the method.
     */
    public static class TokensArgs extends CgFieldBuilder<TokensArgs> {

        public TokensArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TokensArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TokensArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TokensArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TokensArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TokensArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TokensArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TokensArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TokensArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>urlConfigurations</code>. The required ones are always parameters of the method.
     */
    public static class UrlConfigurationsArgs extends CgFieldBuilder<UrlConfigurationsArgs> {

        public UrlConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UrlConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UrlConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UrlConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UrlConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UrlConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UrlConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UrlConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UrlConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityImages</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityImagesArgs extends CgFieldBuilder<VulnerabilityImagesArgs> {

        public VulnerabilityImagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityImagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityImagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityImagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityImagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityImagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityImagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityImagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityImagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workspaces</code>. The required ones are always parameters of the method.
     */
    public static class WorkspacesArgs extends CgFieldBuilder<WorkspacesArgs> {

        public WorkspacesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("projectIds");
            $_arg("actualStates");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates() {
            return $_arg("actualStates");
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates(Consumer<CgArgBuilder> options) {
            return $_arg("actualStates", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
