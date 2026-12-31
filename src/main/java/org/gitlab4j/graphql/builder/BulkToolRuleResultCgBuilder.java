package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Result for a single tool rule update within a bulk operation.
 */
public class BulkToolRuleResultCgBuilder extends CgTypeBuilder<BulkToolRuleResultCgBuilder> {

    public BulkToolRuleResultCgBuilder() {
        super("BulkToolRuleResult");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BulkToolRuleResultCgBuilder $_addAllFields() {
        $_field("errors");
        $_field("toolId");
        return this;
    }

    /**
     * Errors for the specific tool rule update.
     */
    public BulkToolRuleResultCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Errors for the specific tool rule update.
     */
    public BulkToolRuleResultCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool name that was processed.
     */
    public BulkToolRuleResultCgBuilder toolId() {
        return $_field("toolId");
    }

    /**
     * Tool name that was processed.
     */
    public BulkToolRuleResultCgBuilder toolId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated tool rule, if successful.
     */
    public BulkToolRuleResultCgBuilder toolRule(Consumer<AiToolRuleCgBuilder> selection) {
        return $_field("toolRule", new AiToolRuleCgBuilder(), selection);
    }

    /**
     * Updated tool rule, if successful.
     */
    public BulkToolRuleResultCgBuilder toolRule(AiToolRuleCgBuilder selection) {
        return $_field("toolRule", selection);
    }

    /**
     * Updated tool rule, if successful.
     */
    public BulkToolRuleResultCgBuilder toolRule(Consumer<AiToolRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolRule", new AiToolRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated tool rule, if successful.
     */
    public BulkToolRuleResultCgBuilder toolRule(AiToolRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolRule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
