package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Block and warn enforcement activity for a single dependency firewall policy rule.
 */
public class DependencyFirewallRuleActivityCgBuilder extends CgTypeBuilder<DependencyFirewallRuleActivityCgBuilder> {

    public DependencyFirewallRuleActivityCgBuilder() {
        super("DependencyFirewallRuleActivity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyFirewallRuleActivityCgBuilder $_addAllFields() {
        $_field("activityCount");
        $_field("blockedCount");
        $_field("enabled");
        $_field("id");
        $_field("mode");
        $_field("policyName");
        $_field("ruleType");
        $_field("sourceRelationship");
        $_field("warnedCount");
        return this;
    }

    /**
     * Activity count matching the rule mode: blocks for enforce, warns for warn.
     */
    public DependencyFirewallRuleActivityCgBuilder activityCount() {
        return $_field("activityCount");
    }

    /**
     * Activity count matching the rule mode: blocks for enforce, warns for warn.
     */
    public DependencyFirewallRuleActivityCgBuilder activityCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activityCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of blocked enforcement events for the rule in the window.
     */
    public DependencyFirewallRuleActivityCgBuilder blockedCount() {
        return $_field("blockedCount");
    }

    /**
     * Number of blocked enforcement events for the rule in the window.
     */
    public DependencyFirewallRuleActivityCgBuilder blockedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the policy the rule belongs to is enabled.
     */
    public DependencyFirewallRuleActivityCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the policy the rule belongs to is enabled.
     */
    public DependencyFirewallRuleActivityCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the dependency firewall policy rule.
     */
    public DependencyFirewallRuleActivityCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the dependency firewall policy rule.
     */
    public DependencyFirewallRuleActivityCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When and by whom the policy the rule belongs to was last modified.
     */
    public DependencyFirewallRuleActivityCgBuilder lastModified(Consumer<DependencyFirewallRuleLastModifiedCgBuilder> selection) {
        return $_field("lastModified", new DependencyFirewallRuleLastModifiedCgBuilder(), selection);
    }

    /**
     * When and by whom the policy the rule belongs to was last modified.
     */
    public DependencyFirewallRuleActivityCgBuilder lastModified(DependencyFirewallRuleLastModifiedCgBuilder selection) {
        return $_field("lastModified", selection);
    }

    /**
     * When and by whom the policy the rule belongs to was last modified.
     */
    public DependencyFirewallRuleActivityCgBuilder lastModified(Consumer<DependencyFirewallRuleLastModifiedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastModified", new DependencyFirewallRuleLastModifiedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When and by whom the policy the rule belongs to was last modified.
     */
    public DependencyFirewallRuleActivityCgBuilder lastModified(DependencyFirewallRuleLastModifiedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastModified", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforcement mode of the rule.
     */
    public DependencyFirewallRuleActivityCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Enforcement mode of the rule.
     */
    public DependencyFirewallRuleActivityCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder policyName() {
        return $_field("policyName");
    }

    /**
     * Name of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder policyName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the rule.
     */
    public DependencyFirewallRuleActivityCgBuilder ruleType() {
        return $_field("ruleType");
    }

    /**
     * Type of the rule.
     */
    public DependencyFirewallRuleActivityCgBuilder ruleType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ruleType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder scope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("scope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder scope(PolicyScopeCgBuilder selection) {
        return $_field("scope", selection);
    }

    /**
     * Scope of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder scope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy the rule belongs to.
     */
    public DependencyFirewallRuleActivityCgBuilder scope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy, indicating whether it is inherited from an ancestor group.
     */
    public DependencyFirewallRuleActivityCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy, indicating whether it is inherited from an ancestor group.
     */
    public DependencyFirewallRuleActivityCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy, indicating whether it is inherited from an ancestor group.
     */
    public DependencyFirewallRuleActivityCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy, indicating whether it is inherited from an ancestor group.
     */
    public DependencyFirewallRuleActivityCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Where the policy is defined relative to the viewed container.
     */
    public DependencyFirewallRuleActivityCgBuilder sourceRelationship() {
        return $_field("sourceRelationship");
    }

    /**
     * Where the policy is defined relative to the viewed container.
     */
    public DependencyFirewallRuleActivityCgBuilder sourceRelationship(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceRelationship", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of warned enforcement events for the rule in the window.
     */
    public DependencyFirewallRuleActivityCgBuilder warnedCount() {
        return $_field("warnedCount");
    }

    /**
     * Number of warned enforcement events for the rule in the window.
     */
    public DependencyFirewallRuleActivityCgBuilder warnedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnedCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
