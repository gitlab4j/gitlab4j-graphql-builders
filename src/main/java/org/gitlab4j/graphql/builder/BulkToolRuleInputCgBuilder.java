package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input for a single tool rule update within a bulk operation.
 */
public class BulkToolRuleInputCgBuilder extends CgInputBuilder<BulkToolRuleInputCgBuilder> {

    public BulkToolRuleInputCgBuilder() {
        super("BulkToolRuleInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BulkToolRuleInputCgBuilder $_addAllFields() {
        $_field("toolId");
        $_field("webAccess");
        $_field("localAccess");
        $_field("backgroundAccess");
        return this;
    }

    /**
     * Tool name string identifying the tool to update. For example, "create_issue".
     */
    public BulkToolRuleInputCgBuilder toolId() {
        return $_field("toolId");
    }

    /**
     * Tool name string identifying the tool to update. For example, "create_issue".
     */
    public BulkToolRuleInputCgBuilder toolId(Consumer<CgInputFieldBuilder> options) {
        return $_field("toolId", options);
    }

    /**
     * Permission mode for web surface. Omitting the field sets it to null, clearing any existing value.
     */
    public BulkToolRuleInputCgBuilder webAccess() {
        return $_field("webAccess");
    }

    /**
     * Permission mode for web surface. Omitting the field sets it to null, clearing any existing value.
     */
    public BulkToolRuleInputCgBuilder webAccess(Consumer<CgInputFieldBuilder> options) {
        return $_field("webAccess", options);
    }

    /**
     * Permission mode for local or IDE surface. Omitting the field sets it to null, clearing any existing value.
     */
    public BulkToolRuleInputCgBuilder localAccess() {
        return $_field("localAccess");
    }

    /**
     * Permission mode for local or IDE surface. Omitting the field sets it to null, clearing any existing value.
     */
    public BulkToolRuleInputCgBuilder localAccess(Consumer<CgInputFieldBuilder> options) {
        return $_field("localAccess", options);
    }

    /**
     * Permission mode for the background-flow surface. Omitting the field sets it to null, clearing any existing value. Introduced in GitLab 19.3: Status: Experiment.
     */
    public BulkToolRuleInputCgBuilder backgroundAccess() {
        return $_field("backgroundAccess");
    }

    /**
     * Permission mode for the background-flow surface. Omitting the field sets it to null, clearing any existing value. Introduced in GitLab 19.3: Status: Experiment.
     */
    public BulkToolRuleInputCgBuilder backgroundAccess(Consumer<CgInputFieldBuilder> options) {
        return $_field("backgroundAccess", options);
    }
}
