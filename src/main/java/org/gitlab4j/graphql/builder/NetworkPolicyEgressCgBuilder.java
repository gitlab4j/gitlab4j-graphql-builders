package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NetworkPolicyEgressCgBuilder extends CgTypeBuilder<NetworkPolicyEgressCgBuilder> {

    public NetworkPolicyEgressCgBuilder() {
        super("NetworkPolicyEgress");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NetworkPolicyEgressCgBuilder $_addAllFields() {
        $_field("allow");
        $_field("except");
        return this;
    }

    /**
     * IP range to allow traffic from.
     */
    public NetworkPolicyEgressCgBuilder allow() {
        return $_field("allow");
    }

    /**
     * IP range to allow traffic from.
     */
    public NetworkPolicyEgressCgBuilder allow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of IP ranges to exclude from the `allow` range.
     */
    public NetworkPolicyEgressCgBuilder except() {
        return $_field("except");
    }

    /**
     * List of IP ranges to exclude from the `allow` range.
     */
    public NetworkPolicyEgressCgBuilder except(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("except", new CgFieldBuilder.WithoutArgs(), options);
    }
}
