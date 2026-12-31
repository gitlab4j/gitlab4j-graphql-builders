package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RuleInterfaceCgBuilder extends CgTypeBuilder<RuleInterfaceCgBuilder> {

    public RuleInterfaceCgBuilder() {
        super("RuleInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RuleInterfaceCgBuilder $_addAllFields() {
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
    public RuleInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the rule was created.
     */
    public RuleInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rule.
     */
    public RuleInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rule.
     */
    public RuleInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pattern for the rule.
     */
    public RuleInterfaceCgBuilder pattern() {
        return $_field("pattern");
    }

    /**
     * Pattern for the rule.
     */
    public RuleInterfaceCgBuilder pattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pattern", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of pattern (WILDCARD or REGEX).
     */
    public RuleInterfaceCgBuilder patternType() {
        return $_field("patternType");
    }

    /**
     * Type of pattern (WILDCARD or REGEX).
     */
    public RuleInterfaceCgBuilder patternType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("patternType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target coordinate for the rule.
     */
    public RuleInterfaceCgBuilder targetCoordinate() {
        return $_field("targetCoordinate");
    }

    /**
     * Target coordinate for the rule.
     */
    public RuleInterfaceCgBuilder targetCoordinate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetCoordinate", new CgFieldBuilder.WithoutArgs(), options);
    }

    public RuleInterfaceCgBuilder $_onMavenUpstreamRule(Consumer<MavenUpstreamRuleCgBuilder> selection) {
        return $_on(new MavenUpstreamRuleCgBuilder(), selection);
    }

    public RuleInterfaceCgBuilder $_onMavenUpstreamRule(MavenUpstreamRuleCgBuilder selection) {
        return $_on(selection);
    }
}
