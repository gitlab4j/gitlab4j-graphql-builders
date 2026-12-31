package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Duo settings
 */
public class DuoSettingsCgBuilder extends CgTypeBuilder<DuoSettingsCgBuilder> {

    public DuoSettingsCgBuilder() {
        super("DuoSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoSettingsCgBuilder $_addAllFields() {
        $_field("aiGatewayTimeoutSeconds");
        $_field("selfHostedDuoAgentPlatformServiceSecure");
        return this;
    }

    /**
     * Timeout in seconds for requests to the AI Gateway server.
     */
    public DuoSettingsCgBuilder aiGatewayTimeoutSeconds() {
        return $_field("aiGatewayTimeoutSeconds");
    }

    /**
     * Timeout in seconds for requests to the AI Gateway server.
     */
    public DuoSettingsCgBuilder aiGatewayTimeoutSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiGatewayTimeoutSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for the local AI Gateway server. Introduced in GitLab 17.9: Status: Experiment.
     */
    public DuoSettingsCgBuilder aiGatewayUrl() {
        return $_field("aiGatewayUrl");
    }

    /**
     * URL for the local AI Gateway server. Introduced in GitLab 17.9: Status: Experiment.
     */
    public DuoSettingsCgBuilder aiGatewayUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiGatewayUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether all Unix sockets are allowed for network access. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder allowAllUnixSockets() {
        return $_field("allowAllUnixSockets");
    }

    /**
     * Whether all Unix sockets are allowed for network access. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder allowAllUnixSockets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowAllUnixSockets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether projects can extend the network access domain allowlist. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder allowProjectExtension() {
        return $_field("allowProjectExtension");
    }

    /**
     * Whether projects can extend the network access domain allowlist. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder allowProjectExtension(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowProjectExtension", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for local Duo Agent Platform service. Introduced in GitLab 18.4: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoAgentPlatformServiceUrl() {
        return $_field("duoAgentPlatformServiceUrl");
    }

    /**
     * URL for local Duo Agent Platform service. Introduced in GitLab 18.4: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoAgentPlatformServiceUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoAgentPlatformServiceUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether GitLab Duo CLI access is enabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoCliEnabled() {
        return $_field("duoCliEnabled");
    }

    /**
     * Indicates whether GitLab Duo CLI access is enabled. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoCliEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoCliEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether GitLab Duo Core features are enabled. Introduced in GitLab 18.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoCoreFeaturesEnabled() {
        return $_field("duoCoreFeaturesEnabled");
    }

    /**
     * Indicates whether GitLab Duo Core features are enabled. Introduced in GitLab 18.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder duoCoreFeaturesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoCoreFeaturesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether recommended domains are included in the network access allowlist. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder includeRecommendedAllowed() {
        return $_field("includeRecommendedAllowed");
    }

    /**
     * Whether recommended domains are included in the network access allowlist. Introduced in GitLab 19.0: Status: Experiment.
     */
    public DuoSettingsCgBuilder includeRecommendedAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includeRecommendedAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum access level required to enable Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelEnableOnProjects() {
        return $_field("minimumAccessLevelEnableOnProjects");
    }

    /**
     * Minimum access level required to enable Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelEnableOnProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelEnableOnProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum access level required to execute Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelExecute() {
        return $_field("minimumAccessLevelExecute");
    }

    /**
     * Minimum access level required to execute Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelExecute(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelExecute", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum access level required to execute Duo Agent Platform features in CI/CD. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelExecuteAsync() {
        return $_field("minimumAccessLevelExecuteAsync");
    }

    /**
     * Minimum access level required to execute Duo Agent Platform features in CI/CD. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelExecuteAsync(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelExecuteAsync", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum access level required to manage Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelManage() {
        return $_field("minimumAccessLevelManage");
    }

    /**
     * Minimum access level required to manage Duo Agent Platform. Returns `null` if `dap_instance_customizable_permissions` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public DuoSettingsCgBuilder minimumAccessLevelManage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minimumAccessLevelManage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether local Duo Agent Platform service uses secure transport (TLS).
     */
    public DuoSettingsCgBuilder selfHostedDuoAgentPlatformServiceSecure() {
        return $_field("selfHostedDuoAgentPlatformServiceSecure");
    }

    /**
     * Whether local Duo Agent Platform service uses secure transport (TLS).
     */
    public DuoSettingsCgBuilder selfHostedDuoAgentPlatformServiceSecure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selfHostedDuoAgentPlatformServiceSecure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last GitLab Duo setting update. Introduced in GitLab 17.9: Status: Experiment.
     */
    public DuoSettingsCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of last GitLab Duo setting update. Introduced in GitLab 17.9: Status: Experiment.
     */
    public DuoSettingsCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
