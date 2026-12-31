package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a workspaces agent config
 */
public class WorkspacesAgentConfigCgBuilder extends CgTypeBuilder<WorkspacesAgentConfigCgBuilder> {

    public WorkspacesAgentConfigCgBuilder() {
        super("WorkspacesAgentConfig");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkspacesAgentConfigCgBuilder $_addAllFields() {
        $_field("allowPrivilegeEscalation");
        $_field("createdAt");
        $_field("defaultRuntimeClass");
        $_field("dnsZone");
        $_field("enabled");
        $_field("gitlabWorkspacesProxyNamespace");
        $_field("id");
        $_field("networkPolicyEnabled");
        $_field("projectId");
        $_field("updatedAt");
        $_field("useKubernetesUserNamespaces");
        $_field("workspacesPerUserQuota");
        $_field("workspacesQuota");
        return this;
    }

    /**
     * Allow privilege escalation.
     */
    public WorkspacesAgentConfigCgBuilder allowPrivilegeEscalation() {
        return $_field("allowPrivilegeEscalation");
    }

    /**
     * Allow privilege escalation.
     */
    public WorkspacesAgentConfigCgBuilder allowPrivilegeEscalation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowPrivilegeEscalation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Annotations to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder annotations(Consumer<KubernetesAnnotationCgBuilder> selection) {
        return $_field("annotations", new KubernetesAnnotationCgBuilder(), selection);
    }

    /**
     * Annotations to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder annotations(KubernetesAnnotationCgBuilder selection) {
        return $_field("annotations", selection);
    }

    /**
     * Annotations to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder annotations(Consumer<KubernetesAnnotationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("annotations", new KubernetesAnnotationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Annotations to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder annotations(KubernetesAnnotationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("annotations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Cluster agent that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Cluster agent that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cluster agent that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the workspaces agent config was created.
     */
    public WorkspacesAgentConfigCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the workspaces agent config was created.
     */
    public WorkspacesAgentConfigCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default cpu and memory resources of the workspace container. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder defaultResourcesPerWorkspaceContainer(Consumer<WorkspaceResourcesCgBuilder> selection) {
        return $_field("defaultResourcesPerWorkspaceContainer", new WorkspaceResourcesCgBuilder(), selection);
    }

    /**
     * Default cpu and memory resources of the workspace container. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder defaultResourcesPerWorkspaceContainer(WorkspaceResourcesCgBuilder selection) {
        return $_field("defaultResourcesPerWorkspaceContainer", selection);
    }

    /**
     * Default cpu and memory resources of the workspace container. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder defaultResourcesPerWorkspaceContainer(Consumer<WorkspaceResourcesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultResourcesPerWorkspaceContainer", new WorkspaceResourcesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default cpu and memory resources of the workspace container. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder defaultResourcesPerWorkspaceContainer(WorkspaceResourcesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultResourcesPerWorkspaceContainer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default Kubernetes RuntimeClass.
     */
    public WorkspacesAgentConfigCgBuilder defaultRuntimeClass() {
        return $_field("defaultRuntimeClass");
    }

    /**
     * Default Kubernetes RuntimeClass.
     */
    public WorkspacesAgentConfigCgBuilder defaultRuntimeClass(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultRuntimeClass", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * DNS zone where workspaces are available.
     */
    public WorkspacesAgentConfigCgBuilder dnsZone() {
        return $_field("dnsZone");
    }

    /**
     * DNS zone where workspaces are available.
     */
    public WorkspacesAgentConfigCgBuilder dnsZone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dnsZone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether remote development is enabled for the GitLab agent.
     */
    public WorkspacesAgentConfigCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether remote development is enabled for the GitLab agent.
     */
    public WorkspacesAgentConfigCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace where gitlab-workspaces-proxy is installed.
     */
    public WorkspacesAgentConfigCgBuilder gitlabWorkspacesProxyNamespace() {
        return $_field("gitlabWorkspacesProxyNamespace");
    }

    /**
     * Namespace where gitlab-workspaces-proxy is installed.
     */
    public WorkspacesAgentConfigCgBuilder gitlabWorkspacesProxyNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabWorkspacesProxyNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the workspaces agent config.
     */
    public WorkspacesAgentConfigCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the workspaces agent config.
     */
    public WorkspacesAgentConfigCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes secrets to pull private images for a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder imagePullSecrets(Consumer<ImagePullSecretsCgBuilder> selection) {
        return $_field("imagePullSecrets", new ImagePullSecretsCgBuilder(), selection);
    }

    /**
     * Kubernetes secrets to pull private images for a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder imagePullSecrets(ImagePullSecretsCgBuilder selection) {
        return $_field("imagePullSecrets", selection);
    }

    /**
     * Kubernetes secrets to pull private images for a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder imagePullSecrets(Consumer<ImagePullSecretsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imagePullSecrets", new ImagePullSecretsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes secrets to pull private images for a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder imagePullSecrets(ImagePullSecretsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imagePullSecrets", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder labels(Consumer<KubernetesLabelCgBuilder> selection) {
        return $_field("labels", new KubernetesLabelCgBuilder(), selection);
    }

    /**
     * Labels to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder labels(KubernetesLabelCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder labels(Consumer<KubernetesLabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labels", new KubernetesLabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels to apply to Kubernetes objects.
     */
    public WorkspacesAgentConfigCgBuilder labels(KubernetesLabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labels", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum cpu and memory resources of the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder maxResourcesPerWorkspace(Consumer<WorkspaceResourcesCgBuilder> selection) {
        return $_field("maxResourcesPerWorkspace", new WorkspaceResourcesCgBuilder(), selection);
    }

    /**
     * Maximum cpu and memory resources of the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder maxResourcesPerWorkspace(WorkspaceResourcesCgBuilder selection) {
        return $_field("maxResourcesPerWorkspace", selection);
    }

    /**
     * Maximum cpu and memory resources of the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder maxResourcesPerWorkspace(Consumer<WorkspaceResourcesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxResourcesPerWorkspace", new WorkspaceResourcesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum cpu and memory resources of the workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder maxResourcesPerWorkspace(WorkspaceResourcesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxResourcesPerWorkspace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IP CIDR range specifications for egress destinations from a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEgress(Consumer<NetworkPolicyEgressCgBuilder> selection) {
        return $_field("networkPolicyEgress", new NetworkPolicyEgressCgBuilder(), selection);
    }

    /**
     * IP CIDR range specifications for egress destinations from a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEgress(NetworkPolicyEgressCgBuilder selection) {
        return $_field("networkPolicyEgress", selection);
    }

    /**
     * IP CIDR range specifications for egress destinations from a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEgress(Consumer<NetworkPolicyEgressCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("networkPolicyEgress", new NetworkPolicyEgressCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IP CIDR range specifications for egress destinations from a workspace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEgress(NetworkPolicyEgressCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("networkPolicyEgress", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the network policy of the workspaces agent config is enabled.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEnabled() {
        return $_field("networkPolicyEnabled");
    }

    /**
     * Whether the network policy of the workspaces agent config is enabled.
     */
    public WorkspacesAgentConfigCgBuilder networkPolicyEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("networkPolicyEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the project that the workspaces agent config belongs to.
     */
    public WorkspacesAgentConfigCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last update to any mutable workspaces agent config property.
     */
    public WorkspacesAgentConfigCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the last update to any mutable workspaces agent config property.
     */
    public WorkspacesAgentConfigCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether to use user namespaces in Kubernetes.
     */
    public WorkspacesAgentConfigCgBuilder useKubernetesUserNamespaces() {
        return $_field("useKubernetesUserNamespaces");
    }

    /**
     * Indicates whether to use user namespaces in Kubernetes.
     */
    public WorkspacesAgentConfigCgBuilder useKubernetesUserNamespaces(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("useKubernetesUserNamespaces", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of workspaces per user.
     */
    public WorkspacesAgentConfigCgBuilder workspacesPerUserQuota() {
        return $_field("workspacesPerUserQuota");
    }

    /**
     * Maximum number of workspaces per user.
     */
    public WorkspacesAgentConfigCgBuilder workspacesPerUserQuota(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workspacesPerUserQuota", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of workspaces for the GitLab agent.
     */
    public WorkspacesAgentConfigCgBuilder workspacesQuota() {
        return $_field("workspacesQuota");
    }

    /**
     * Maximum number of workspaces for the GitLab agent.
     */
    public WorkspacesAgentConfigCgBuilder workspacesQuota(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workspacesQuota", new CgFieldBuilder.WithoutArgs(), options);
    }
}
