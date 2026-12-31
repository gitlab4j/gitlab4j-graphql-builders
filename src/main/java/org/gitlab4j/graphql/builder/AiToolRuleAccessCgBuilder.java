package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Permission modes of an AI tool rule for each surface
 */
public class AiToolRuleAccessCgBuilder extends CgTypeBuilder<AiToolRuleAccessCgBuilder> {

    public AiToolRuleAccessCgBuilder() {
        super("AiToolRuleAccess");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiToolRuleAccessCgBuilder $_addAllFields() {
        $_field("backgroundAccess");
        $_field("localAccess");
        $_field("webAccess");
        return this;
    }

    /**
     * Permission mode for the background-flow surface.
     */
    public AiToolRuleAccessCgBuilder backgroundAccess() {
        return $_field("backgroundAccess");
    }

    /**
     * Permission mode for the background-flow surface.
     */
    public AiToolRuleAccessCgBuilder backgroundAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("backgroundAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission mode for the local or IDE surface.
     */
    public AiToolRuleAccessCgBuilder localAccess() {
        return $_field("localAccess");
    }

    /**
     * Permission mode for the local or IDE surface.
     */
    public AiToolRuleAccessCgBuilder localAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission mode for the web surface.
     */
    public AiToolRuleAccessCgBuilder webAccess() {
        return $_field("webAccess");
    }

    /**
     * Permission mode for the web surface.
     */
    public AiToolRuleAccessCgBuilder webAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webAccess", new CgFieldBuilder.WithoutArgs(), options);
    }
}
