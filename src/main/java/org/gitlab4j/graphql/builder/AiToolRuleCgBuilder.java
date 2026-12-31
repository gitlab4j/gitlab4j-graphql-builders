package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A governance rule for an AI agent tool
 */
public class AiToolRuleCgBuilder extends CgTypeBuilder<AiToolRuleCgBuilder> {

    public AiToolRuleCgBuilder() {
        super("AiToolRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiToolRuleCgBuilder $_addAllFields() {
        $_field("actionType");
        $_field("category");
        $_field("id");
        $_field("localAccess");
        $_field("name");
        $_field("source");
        $_field("webAccess");
        return this;
    }

    /**
     * Action type categorisation for the tool.
     */
    public AiToolRuleCgBuilder actionType() {
        return $_field("actionType");
    }

    /**
     * Action type categorisation for the tool.
     */
    public AiToolRuleCgBuilder actionType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Effective permission mode for the background-flow surface, after applying group and project rules and the default. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiToolRuleCgBuilder backgroundAccess() {
        return $_field("backgroundAccess");
    }

    /**
     * Effective permission mode for the background-flow surface, after applying group and project rules and the default. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiToolRuleCgBuilder backgroundAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("backgroundAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display category for the tool. For example, GitLab Read, Files, and Commands.
     */
    public AiToolRuleCgBuilder category() {
        return $_field("category");
    }

    /**
     * Display category for the tool. For example, GitLab Read, Files, and Commands.
     */
    public AiToolRuleCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission modes set at the requested scope: the project when a project path is given, otherwise the namespace. A null mode is not set at that scope. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder configuredAccess(Consumer<AiToolRuleAccessCgBuilder> selection) {
        return $_field("configuredAccess", new AiToolRuleAccessCgBuilder(), selection);
    }

    /**
     * Permission modes set at the requested scope: the project when a project path is given, otherwise the namespace. A null mode is not set at that scope. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder configuredAccess(AiToolRuleAccessCgBuilder selection) {
        return $_field("configuredAccess", selection);
    }

    /**
     * Permission modes set at the requested scope: the project when a project path is given, otherwise the namespace. A null mode is not set at that scope. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder configuredAccess(Consumer<AiToolRuleAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configuredAccess", new AiToolRuleAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission modes set at the requested scope: the project when a project path is given, otherwise the namespace. A null mode is not set at that scope. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder configuredAccess(AiToolRuleAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configuredAccess", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission modes that apply when no rule is set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder defaultAccess(Consumer<AiToolRuleAccessCgBuilder> selection) {
        return $_field("defaultAccess", new AiToolRuleAccessCgBuilder(), selection);
    }

    /**
     * Permission modes that apply when no rule is set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder defaultAccess(AiToolRuleAccessCgBuilder selection) {
        return $_field("defaultAccess", selection);
    }

    /**
     * Permission modes that apply when no rule is set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder defaultAccess(Consumer<AiToolRuleAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultAccess", new AiToolRuleAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission modes that apply when no rule is set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiToolRuleCgBuilder defaultAccess(AiToolRuleAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultAccess", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool name. Used as stable identifier. Always the tool name string and never a database ID.
     */
    public AiToolRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Tool name. Used as stable identifier. Always the tool name string and never a database ID.
     */
    public AiToolRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Effective permission mode for local or IDE surface, after applying group and project rules and the default.
     */
    public AiToolRuleCgBuilder localAccess() {
        return $_field("localAccess");
    }

    /**
     * Effective permission mode for local or IDE surface, after applying group and project rules and the default.
     */
    public AiToolRuleCgBuilder localAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tool as registered in the tool registry.
     */
    public AiToolRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tool as registered in the tool registry.
     */
    public AiToolRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the tool. Either "gitlab" or "mcp".
     */
    public AiToolRuleCgBuilder source() {
        return $_field("source");
    }

    /**
     * Source of the tool. Either "gitlab" or "mcp".
     */
    public AiToolRuleCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Effective permission mode for web surface, after applying group and project rules and the default.
     */
    public AiToolRuleCgBuilder webAccess() {
        return $_field("webAccess");
    }

    /**
     * Effective permission mode for web surface, after applying group and project rules and the default.
     */
    public AiToolRuleCgBuilder webAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webAccess", new CgFieldBuilder.WithoutArgs(), options);
    }
}
