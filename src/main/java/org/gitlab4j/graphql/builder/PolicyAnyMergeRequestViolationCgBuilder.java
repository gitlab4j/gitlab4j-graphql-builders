package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy violation for `any_merge_request` report_type
 */
public class PolicyAnyMergeRequestViolationCgBuilder extends CgTypeBuilder<PolicyAnyMergeRequestViolationCgBuilder> {

    public PolicyAnyMergeRequestViolationCgBuilder() {
        super("PolicyAnyMergeRequestViolation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyAnyMergeRequestViolationCgBuilder $_addAllFields() {
        $_field("commits");
        $_field("name");
        return this;
    }

    /**
     * List of unsigned commits causing the violation. If policy targets any commits, it returns `true`.
     */
    public PolicyAnyMergeRequestViolationCgBuilder commits() {
        return $_field("commits");
    }

    /**
     * List of unsigned commits causing the violation. If policy targets any commits, it returns `true`.
     */
    public PolicyAnyMergeRequestViolationCgBuilder commits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commits", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the policy name.
     */
    public PolicyAnyMergeRequestViolationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Represents the policy name.
     */
    public PolicyAnyMergeRequestViolationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
