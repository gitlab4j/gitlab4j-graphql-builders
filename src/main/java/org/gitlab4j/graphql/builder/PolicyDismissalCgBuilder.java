package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a policy dismissal for a security finding or license occurrence
 */
public class PolicyDismissalCgBuilder extends CgTypeBuilder<PolicyDismissalCgBuilder> {

    public PolicyDismissalCgBuilder() {
        super("PolicyDismissal");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyDismissalCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * ID of the policy dismissal.
     */
    public PolicyDismissalCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy dismissal.
     */
    public PolicyDismissalCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy associated with the dismissal.
     */
    public PolicyDismissalCgBuilder securityPolicy(Consumer<SecurityPolicyCgBuilder> selection) {
        return $_field("securityPolicy", new SecurityPolicyCgBuilder(), selection);
    }

    /**
     * Security policy associated with the dismissal.
     */
    public PolicyDismissalCgBuilder securityPolicy(SecurityPolicyCgBuilder selection) {
        return $_field("securityPolicy", selection);
    }

    /**
     * Security policy associated with the dismissal.
     */
    public PolicyDismissalCgBuilder securityPolicy(Consumer<SecurityPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicy", new SecurityPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy associated with the dismissal.
     */
    public PolicyDismissalCgBuilder securityPolicy(SecurityPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
