package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes where code is deployed for a project
 */
public class EnvironmentCgBuilder extends CgTypeBuilder<EnvironmentCgBuilder> {

    public EnvironmentCgBuilder() {
        super("Environment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EnvironmentCgBuilder $_addAllFields() {
        $_field("autoDeleteAt");
        $_field("autoStopAt");
        $_field("autoStopSetting");
        $_field("createdAt");
        $_field("deploymentsDisplayCount");
        $_field("description");
        $_field("descriptionHtml");
        $_field("environmentType");
        $_field("externalUrl");
        $_field("fluxResourcePath");
        $_field("id");
        $_field("kubernetesNamespace");
        $_field("name");
        $_field("path");
        $_field("slug");
        $_field("state");
        $_field("tier");
        $_field("updatedAt");
        return this;
    }

    /**
     * When the environment is going to be deleted automatically.
     */
    public EnvironmentCgBuilder autoDeleteAt() {
        return $_field("autoDeleteAt");
    }

    /**
     * When the environment is going to be deleted automatically.
     */
    public EnvironmentCgBuilder autoDeleteAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoDeleteAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the environment is going to be stopped automatically.
     */
    public EnvironmentCgBuilder autoStopAt() {
        return $_field("autoStopAt");
    }

    /**
     * When the environment is going to be stopped automatically.
     */
    public EnvironmentCgBuilder autoStopAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoStopAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Auto stop setting of the environment.
     */
    public EnvironmentCgBuilder autoStopSetting() {
        return $_field("autoStopSetting");
    }

    /**
     * Auto stop setting of the environment.
     */
    public EnvironmentCgBuilder autoStopSetting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoStopSetting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent of the environment.
     */
    public EnvironmentCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Cluster agent of the environment.
     */
    public EnvironmentCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Cluster agent of the environment.
     */
    public EnvironmentCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent of the environment.
     */
    public EnvironmentCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the environment was created.
     */
    public EnvironmentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the environment was created.
     */
    public EnvironmentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment freeze periods of the environment.
     */
    public EnvironmentCgBuilder deployFreezes(Consumer<CiFreezePeriodCgBuilder> selection) {
        return $_field("deployFreezes", new CiFreezePeriodCgBuilder(), selection);
    }

    /**
     * Deployment freeze periods of the environment.
     */
    public EnvironmentCgBuilder deployFreezes(CiFreezePeriodCgBuilder selection) {
        return $_field("deployFreezes", selection);
    }

    /**
     * Deployment freeze periods of the environment.
     */
    public EnvironmentCgBuilder deployFreezes(Consumer<CiFreezePeriodCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deployFreezes", new CiFreezePeriodCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment freeze periods of the environment.
     */
    public EnvironmentCgBuilder deployFreezes(CiFreezePeriodCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deployFreezes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployments of the environment. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder deployments(Consumer<DeploymentConnectionCgBuilder> selection) {
        return $_field("deployments", new DeploymentConnectionCgBuilder(), selection);
    }

    /**
     * Deployments of the environment. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder deployments(DeploymentConnectionCgBuilder selection) {
        return $_field("deployments", selection);
    }

    /**
     * Deployments of the environment. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder deployments(Consumer<DeploymentConnectionCgBuilder> selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", new DeploymentConnectionCgBuilder(), selection, new DeploymentsArgs(), options);
    }

    /**
     * Deployments of the environment. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder deployments(DeploymentConnectionCgBuilder selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", selection, new DeploymentsArgs(), options);
    }

    /**
     * Number of deployments in the environment for display. Returns the precise number up to 999, and "999+" for counts exceeding this limit.
     */
    public EnvironmentCgBuilder deploymentsDisplayCount() {
        return $_field("deploymentsDisplayCount");
    }

    /**
     * Number of deployments in the environment for display. Returns the precise number up to 999, and "999+" for counts exceeding this limit.
     */
    public EnvironmentCgBuilder deploymentsDisplayCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploymentsDisplayCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the environment.
     */
    public EnvironmentCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the environment.
     */
    public EnvironmentCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public EnvironmentCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public EnvironmentCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Folder name of the environment.
     */
    public EnvironmentCgBuilder environmentType() {
        return $_field("environmentType");
    }

    /**
     * Folder name of the environment.
     */
    public EnvironmentCgBuilder environmentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External URL of the environment.
     */
    public EnvironmentCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * External URL of the environment.
     */
    public EnvironmentCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flux resource path of the environment.
     */
    public EnvironmentCgBuilder fluxResourcePath() {
        return $_field("fluxResourcePath");
    }

    /**
     * Flux resource path of the environment.
     */
    public EnvironmentCgBuilder fluxResourcePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fluxResourcePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the environment.
     */
    public EnvironmentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the environment.
     */
    public EnvironmentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes namespace of the environment.
     */
    public EnvironmentCgBuilder kubernetesNamespace() {
        return $_field("kubernetesNamespace");
    }

    /**
     * Kubernetes namespace of the environment.
     */
    public EnvironmentCgBuilder kubernetesNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kubernetesNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last deployment of the environment.
     */
    public EnvironmentCgBuilder lastDeployment(Consumer<DeploymentCgBuilder> selection) {
        return $_field("lastDeployment", new DeploymentCgBuilder(), selection);
    }

    /**
     * Last deployment of the environment.
     */
    public EnvironmentCgBuilder lastDeployment(DeploymentCgBuilder selection) {
        return $_field("lastDeployment", selection);
    }

    /**
     * Last deployment of the environment.
     */
    public EnvironmentCgBuilder lastDeployment(Consumer<DeploymentCgBuilder> selection, Consumer<LastDeploymentArgs> options) {
        return $_field("lastDeployment", new DeploymentCgBuilder(), selection, new LastDeploymentArgs(), options);
    }

    /**
     * Last deployment of the environment.
     */
    public EnvironmentCgBuilder lastDeployment(DeploymentCgBuilder selection, Consumer<LastDeploymentArgs> options) {
        return $_field("lastDeployment", selection, new LastDeploymentArgs(), options);
    }

    /**
     * Most severe open alert for the environment. If multiple alerts have equal severity, the most recent is returned.
     */
    public EnvironmentCgBuilder latestOpenedMostSevereAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("latestOpenedMostSevereAlert", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * Most severe open alert for the environment. If multiple alerts have equal severity, the most recent is returned.
     */
    public EnvironmentCgBuilder latestOpenedMostSevereAlert(AlertManagementAlertCgBuilder selection) {
        return $_field("latestOpenedMostSevereAlert", selection);
    }

    /**
     * Most severe open alert for the environment. If multiple alerts have equal severity, the most recent is returned.
     */
    public EnvironmentCgBuilder latestOpenedMostSevereAlert(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestOpenedMostSevereAlert", new AlertManagementAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most severe open alert for the environment. If multiple alerts have equal severity, the most recent is returned.
     */
    public EnvironmentCgBuilder latestOpenedMostSevereAlert(AlertManagementAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestOpenedMostSevereAlert", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the environment.
     */
    public EnvironmentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the environment.
     */
    public EnvironmentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the environment.
     */
    public EnvironmentCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path to the environment.
     */
    public EnvironmentCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Protected Environments for the environment.
     */
    public EnvironmentCgBuilder protectedEnvironments(Consumer<ProtectedEnvironmentConnectionCgBuilder> selection) {
        return $_field("protectedEnvironments", new ProtectedEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Protected Environments for the environment.
     */
    public EnvironmentCgBuilder protectedEnvironments(ProtectedEnvironmentConnectionCgBuilder selection) {
        return $_field("protectedEnvironments", selection);
    }

    /**
     * Protected Environments for the environment.
     */
    public EnvironmentCgBuilder protectedEnvironments(Consumer<ProtectedEnvironmentConnectionCgBuilder> selection, Consumer<ProtectedEnvironmentsArgs> options) {
        return $_field("protectedEnvironments", new ProtectedEnvironmentConnectionCgBuilder(), selection, new ProtectedEnvironmentsArgs(), options);
    }

    /**
     * Protected Environments for the environment.
     */
    public EnvironmentCgBuilder protectedEnvironments(ProtectedEnvironmentConnectionCgBuilder selection, Consumer<ProtectedEnvironmentsArgs> options) {
        return $_field("protectedEnvironments", selection, new ProtectedEnvironmentsArgs(), options);
    }

    /**
     * Slug of the environment.
     */
    public EnvironmentCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Slug of the environment.
     */
    public EnvironmentCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the environment, for example: available/stopped.
     */
    public EnvironmentCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the environment, for example: available/stopped.
     */
    public EnvironmentCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment tier of the environment.
     */
    public EnvironmentCgBuilder tier() {
        return $_field("tier");
    }

    /**
     * Deployment tier of the environment.
     */
    public EnvironmentCgBuilder tier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the environment was updated.
     */
    public EnvironmentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the environment was updated.
     */
    public EnvironmentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder userPermissions(Consumer<EnvironmentPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new EnvironmentPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder userPermissions(EnvironmentPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder userPermissions(Consumer<EnvironmentPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new EnvironmentPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource. This field can only be resolved for one environment in any single request.
     */
    public EnvironmentCgBuilder userPermissions(EnvironmentPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deployments</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentsArgs extends CgFieldBuilder<DeploymentsArgs> {

        public DeploymentsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("orderBy");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Statuses of the deployments.
         */
        public DeploymentsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Statuses of the deployments.
         */
        public DeploymentsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Order by a specified field.
         */
        public DeploymentsArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Order by a specified field.
         */
        public DeploymentsArgs orderBy(Consumer<DeploymentsOrderByInputCgBuilder> selection) {
            return $_arg("orderBy", new DeploymentsOrderByInputCgBuilder(), selection);
        }

        /**
         * Order by a specified field.
         */
        public DeploymentsArgs orderBy(Consumer<DeploymentsOrderByInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", new DeploymentsOrderByInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>lastDeployment</code>. The required ones are always parameters of the method.
     */
    public static class LastDeploymentArgs extends CgFieldBuilder<LastDeploymentArgs> {

        public LastDeploymentArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        /**
         * Status of the Deployment.
         */
        public LastDeploymentArgs status() {
            return $_arg("status");
        }

        /**
         * Status of the Deployment.
         */
        public LastDeploymentArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }

    /**
     * Arguments of <code>protectedEnvironments</code>. The required ones are always parameters of the method.
     */
    public static class ProtectedEnvironmentsArgs extends CgFieldBuilder<ProtectedEnvironmentsArgs> {

        public ProtectedEnvironmentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProtectedEnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProtectedEnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProtectedEnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProtectedEnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProtectedEnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProtectedEnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProtectedEnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProtectedEnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
