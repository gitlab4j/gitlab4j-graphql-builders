package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Approval match details for a Duo Workflow tool call.
 */
public class DuoWorkflowToolCallApprovalMatchCgBuilder extends CgTypeBuilder<DuoWorkflowToolCallApprovalMatchCgBuilder> {

    public DuoWorkflowToolCallApprovalMatchCgBuilder() {
        super("DuoWorkflowToolCallApprovalMatch");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder $_addAllFields() {
        $_field("matchType");
        $_field("matched");
        $_field("matchedPattern");
        return this;
    }

    /**
     * Mechanism that produced the match, null when unmatched.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matchType() {
        return $_field("matchType");
    }

    /**
     * Mechanism that produced the match, null when unmatched.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matchType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the tool call matches a stored approval.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matched() {
        return $_field("matched");
    }

    /**
     * Indicates the tool call matches a stored approval.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matched(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matched", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Glob pattern that produced the match, present only for pattern matches.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matchedPattern() {
        return $_field("matchedPattern");
    }

    /**
     * Glob pattern that produced the match, present only for pattern matches.
     */
    public DuoWorkflowToolCallApprovalMatchCgBuilder matchedPattern(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchedPattern", new CgFieldBuilder.WithoutArgs(), options);
    }
}
