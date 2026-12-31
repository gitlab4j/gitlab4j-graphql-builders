package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a LDAP provider.
 */
public class LdapProviderCgBuilder extends CgTypeBuilder<LdapProviderCgBuilder> {

    public LdapProviderCgBuilder() {
        super("LdapProvider");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LdapProviderCgBuilder $_addAllFields() {
        $_field("id");
        $_field("label");
        return this;
    }

    /**
     * ID of the LDAP provider.
     */
    public LdapProviderCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the LDAP provider.
     */
    public LdapProviderCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the LDAP provider.
     */
    public LdapProviderCgBuilder label() {
        return $_field("label");
    }

    /**
     * Display name of the LDAP provider.
     */
    public LdapProviderCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }
}
