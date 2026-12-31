package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Group-level Dependency Proxy TTL policy settings
 */
public class DependencyProxyImageTtlGroupPolicyCgBuilder extends CgTypeBuilder<DependencyProxyImageTtlGroupPolicyCgBuilder> {

    public DependencyProxyImageTtlGroupPolicyCgBuilder() {
        super("DependencyProxyImageTtlGroupPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("enabled");
        $_field("ttl");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of creation.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of creation.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled or disabled.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled or disabled.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of days to retain a cached image file.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder ttl() {
        return $_field("ttl");
    }

    /**
     * Number of days to retain a cached image file.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder ttl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ttl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent update.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the most recent update.
     */
    public DependencyProxyImageTtlGroupPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
