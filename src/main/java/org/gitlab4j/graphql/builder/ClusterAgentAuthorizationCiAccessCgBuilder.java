package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ClusterAgentAuthorizationCiAccessCgBuilder extends CgTypeBuilder<ClusterAgentAuthorizationCiAccessCgBuilder> {

    public ClusterAgentAuthorizationCiAccessCgBuilder() {
        super("ClusterAgentAuthorizationCiAccess");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder $_addAllFields() {
        $_field("config");
        return this;
    }

    /**
     * Authorized cluster agent.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder agent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("agent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Authorized cluster agent.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder agent(ClusterAgentCgBuilder selection) {
        return $_field("agent", selection);
    }

    /**
     * Authorized cluster agent.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder agent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Authorized cluster agent.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder agent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration for the authorized project.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder config() {
        return $_field("config");
    }

    /**
     * Configuration for the authorized project.
     */
    public ClusterAgentAuthorizationCiAccessCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }
}
