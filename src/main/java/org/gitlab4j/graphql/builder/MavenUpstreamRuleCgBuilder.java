package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven upstream rule.
 */
public class MavenUpstreamRuleCgBuilder extends CgTypeBuilder<MavenUpstreamRuleCgBuilder> {

    public MavenUpstreamRuleCgBuilder() {
        super("MavenUpstreamRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenUpstreamRuleCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("pattern");
        $_field("patternType");
        $_field("targetCoordinate");
        return this;
    }

    /**
     * When the rule was created.
     */
    public MavenUpstreamRuleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the rule was created.
     */
    public MavenUpstreamRuleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rule.
     */
    public MavenUpstreamRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rule.
     */
    public MavenUpstreamRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pattern for the rule.
     */
    public MavenUpstreamRuleCgBuilder pattern() {
        return $_field("pattern");
    }

    /**
     * Pattern for the rule.
     */
    public MavenUpstreamRuleCgBuilder pattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of pattern (WILDCARD or REGEX).
     */
    public MavenUpstreamRuleCgBuilder patternType() {
        return $_field("patternType");
    }

    /**
     * Type of pattern (WILDCARD or REGEX).
     */
    public MavenUpstreamRuleCgBuilder patternType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("patternType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target coordinate for the rule.
     */
    public MavenUpstreamRuleCgBuilder targetCoordinate() {
        return $_field("targetCoordinate");
    }

    /**
     * Target coordinate for the rule.
     */
    public MavenUpstreamRuleCgBuilder targetCoordinate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetCoordinate", new CgFieldBuilder.WithoutArgs(), options);
    }
}
