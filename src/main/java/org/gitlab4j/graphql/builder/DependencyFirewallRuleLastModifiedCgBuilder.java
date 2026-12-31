package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * When and by whom a dependency firewall policy was last modified.
 */
public class DependencyFirewallRuleLastModifiedCgBuilder extends CgTypeBuilder<DependencyFirewallRuleLastModifiedCgBuilder> {

    public DependencyFirewallRuleLastModifiedCgBuilder() {
        super("DependencyFirewallRuleLastModified");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder $_addAllFields() {
        $_field("at");
        return this;
    }

    /**
     * Timestamp of when the policy was last modified.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder at() {
        return $_field("at");
    }

    /**
     * Timestamp of when the policy was last modified.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder at(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("at", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last modified the policy.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder by(Consumer<UserCoreCgBuilder> selection) {
        return $_field("by", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last modified the policy.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder by(UserCoreCgBuilder selection) {
        return $_field("by", selection);
    }

    /**
     * User who last modified the policy.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder by(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("by", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last modified the policy.
     */
    public DependencyFirewallRuleLastModifiedCgBuilder by(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("by", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
