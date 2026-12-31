package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the source of a security policy belonging to a group
 */
public class GroupSecurityPolicySourceCgBuilder extends CgTypeBuilder<GroupSecurityPolicySourceCgBuilder> {

    public GroupSecurityPolicySourceCgBuilder() {
        super("GroupSecurityPolicySource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecurityPolicySourceCgBuilder $_addAllFields() {
        $_field("inherited");
        return this;
    }

    /**
     * Indicates whether the policy is inherited from parent group.
     */
    public GroupSecurityPolicySourceCgBuilder inherited() {
        return $_field("inherited");
    }

    /**
     * Indicates whether the policy is inherited from parent group.
     */
    public GroupSecurityPolicySourceCgBuilder inherited(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inherited", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the policy is associated with.
     */
    public GroupSecurityPolicySourceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Project the policy is associated with.
     */
    public GroupSecurityPolicySourceCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Project the policy is associated with.
     */
    public GroupSecurityPolicySourceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the policy is associated with.
     */
    public GroupSecurityPolicySourceCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
