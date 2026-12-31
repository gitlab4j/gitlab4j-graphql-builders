package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class VerificationStatusFilterInputCgBuilder extends CgInputBuilder<VerificationStatusFilterInputCgBuilder> {

    public VerificationStatusFilterInputCgBuilder() {
        super("VerificationStatusFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public VerificationStatusFilterInputCgBuilder $_addAllFields() {
        $_field("verificationStatus");
        return this;
    }

    /**
     * Verification status of the work item.
     */
    public VerificationStatusFilterInputCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Verification status of the work item.
     */
    public VerificationStatusFilterInputCgBuilder verificationStatus(Consumer<CgInputFieldBuilder> options) {
        return $_field("verificationStatus", options);
    }
}
