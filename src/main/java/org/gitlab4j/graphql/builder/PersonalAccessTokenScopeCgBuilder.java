package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Scope applied to a personal access token.
 */
public class PersonalAccessTokenScopeCgBuilder extends CgTypeBuilder<PersonalAccessTokenScopeCgBuilder> {

    public PersonalAccessTokenScopeCgBuilder() {
        super("PersonalAccessTokenScope");
    }

    public PersonalAccessTokenScopeCgBuilder $_onAccessTokenGranularScope(Consumer<AccessTokenGranularScopeCgBuilder> selection) {
        return $_on(new AccessTokenGranularScopeCgBuilder(), selection);
    }

    public PersonalAccessTokenScopeCgBuilder $_onAccessTokenGranularScope(AccessTokenGranularScopeCgBuilder selection) {
        return $_on(selection);
    }

    public PersonalAccessTokenScopeCgBuilder $_onAccessTokenLegacyScope(Consumer<AccessTokenLegacyScopeCgBuilder> selection) {
        return $_on(new AccessTokenLegacyScopeCgBuilder(), selection);
    }

    public PersonalAccessTokenScopeCgBuilder $_onAccessTokenLegacyScope(AccessTokenLegacyScopeCgBuilder selection) {
        return $_on(selection);
    }
}
