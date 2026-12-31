package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Upstream credentials for a remote Artifact Registry repository. Write-only: no field returns them.
 */
public class ArtifactRegistryRemoteCredentialsInputCgBuilder extends CgInputBuilder<ArtifactRegistryRemoteCredentialsInputCgBuilder> {

    public ArtifactRegistryRemoteCredentialsInputCgBuilder() {
        super("ArtifactRegistryRemoteCredentialsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder $_addAllFields() {
        $_field("username");
        $_field("password");
        $_field("authToken");
        return this;
    }

    /**
     * Username for the upstream. Maven and the container formats only; pair it with a password. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username for the upstream. Maven and the container formats only; pair it with a password. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder username(Consumer<CgInputFieldBuilder> options) {
        return $_field("username", options);
    }

    /**
     * Password for the upstream. Maven and the container formats only; pair it with a username. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder password() {
        return $_field("password");
    }

    /**
     * Password for the upstream. Maven and the container formats only; pair it with a username. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder password(Consumer<CgInputFieldBuilder> options) {
        return $_field("password", options);
    }

    /**
     * Bearer token for the upstream. npm only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder authToken() {
        return $_field("authToken");
    }

    /**
     * Bearer token for the upstream. npm only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteCredentialsInputCgBuilder authToken(Consumer<CgInputFieldBuilder> options) {
        return $_field("authToken", options);
    }
}
