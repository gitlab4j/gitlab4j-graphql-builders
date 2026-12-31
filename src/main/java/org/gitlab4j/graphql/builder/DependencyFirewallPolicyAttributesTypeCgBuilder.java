package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy fields related to the dependency firewall policy.
 */
public class DependencyFirewallPolicyAttributesTypeCgBuilder extends CgTypeBuilder<DependencyFirewallPolicyAttributesTypeCgBuilder> {

    public DependencyFirewallPolicyAttributesTypeCgBuilder() {
        super("DependencyFirewallPolicyAttributesType");
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public DependencyFirewallPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public DependencyFirewallPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public DependencyFirewallPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public DependencyFirewallPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
