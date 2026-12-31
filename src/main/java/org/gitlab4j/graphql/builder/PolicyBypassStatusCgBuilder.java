package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents bypass status of a merge request for a security policy
 */
public class PolicyBypassStatusCgBuilder extends CgTypeBuilder<PolicyBypassStatusCgBuilder> {

    public PolicyBypassStatusCgBuilder() {
        super("PolicyBypassStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyBypassStatusCgBuilder $_addAllFields() {
        $_field("allowBypass");
        $_field("bypassed");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Indicates if bypass is allowed for the policy.
     */
    public PolicyBypassStatusCgBuilder allowBypass() {
        return $_field("allowBypass");
    }

    /**
     * Indicates if bypass is allowed for the policy.
     */
    public PolicyBypassStatusCgBuilder allowBypass(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowBypass", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the policy has been bypassed.
     */
    public PolicyBypassStatusCgBuilder bypassed() {
        return $_field("bypassed");
    }

    /**
     * Indicates if the policy has been bypassed.
     */
    public PolicyBypassStatusCgBuilder bypassed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bypassed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the security policy.
     */
    public PolicyBypassStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the security policy.
     */
    public PolicyBypassStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security policy.
     */
    public PolicyBypassStatusCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security policy.
     */
    public PolicyBypassStatusCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
