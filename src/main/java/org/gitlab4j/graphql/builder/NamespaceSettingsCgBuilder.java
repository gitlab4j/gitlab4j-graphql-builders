package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Settings for the namespace
 */
public class NamespaceSettingsCgBuilder extends CgTypeBuilder<NamespaceSettingsCgBuilder> {

    public NamespaceSettingsCgBuilder() {
        super("NamespaceSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceSettingsCgBuilder $_addAllFields() {
        $_field("stepUpAuthRequiredOauthProvider");
        return this;
    }

    /**
     * OAuth provider required for step-up authentication.
     */
    public NamespaceSettingsCgBuilder stepUpAuthRequiredOauthProvider() {
        return $_field("stepUpAuthRequiredOauthProvider");
    }

    /**
     * OAuth provider required for step-up authentication.
     */
    public NamespaceSettingsCgBuilder stepUpAuthRequiredOauthProvider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stepUpAuthRequiredOauthProvider", new CgFieldBuilder.WithoutArgs(), options);
    }
}
