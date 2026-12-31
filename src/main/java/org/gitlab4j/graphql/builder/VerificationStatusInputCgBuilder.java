package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class VerificationStatusInputCgBuilder extends CgInputBuilder<VerificationStatusInputCgBuilder> {

    public VerificationStatusInputCgBuilder() {
        super("VerificationStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public VerificationStatusInputCgBuilder $_addAllFields() {
        $_field("verificationStatus");
        return this;
    }

    /**
     * Verification status of the work item.
     */
    public VerificationStatusInputCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Verification status of the work item.
     */
    public VerificationStatusInputCgBuilder verificationStatus(Consumer<CgInputFieldBuilder> options) {
        return $_field("verificationStatus", options);
    }
}
