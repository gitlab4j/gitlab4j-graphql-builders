package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a security policy
 */
public class SecurityPolicyCgBuilder extends CgTypeBuilder<SecurityPolicyCgBuilder> {

    public SecurityPolicyCgBuilder() {
        super("SecurityPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityPolicyCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the security policy.
     */
    public SecurityPolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the security policy.
     */
    public SecurityPolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security policy.
     */
    public SecurityPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security policy.
     */
    public SecurityPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
