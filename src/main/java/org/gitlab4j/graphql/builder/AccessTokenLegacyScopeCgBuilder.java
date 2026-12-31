package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Legacy scope applied to an access token
 */
public class AccessTokenLegacyScopeCgBuilder extends CgTypeBuilder<AccessTokenLegacyScopeCgBuilder> {

    public AccessTokenLegacyScopeCgBuilder() {
        super("AccessTokenLegacyScope");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessTokenLegacyScopeCgBuilder $_addAllFields() {
        $_field("value");
        return this;
    }

    /**
     * Value of the scope.
     */
    public AccessTokenLegacyScopeCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the scope.
     */
    public AccessTokenLegacyScopeCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
