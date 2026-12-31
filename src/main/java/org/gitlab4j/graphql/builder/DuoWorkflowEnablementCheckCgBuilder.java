package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents single Duo Agent Platform enablement check.
 */
public class DuoWorkflowEnablementCheckCgBuilder extends CgTypeBuilder<DuoWorkflowEnablementCheckCgBuilder> {

    public DuoWorkflowEnablementCheckCgBuilder() {
        super("DuoWorkflowEnablementCheck");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowEnablementCheckCgBuilder $_addAllFields() {
        $_field("message");
        $_field("name");
        $_field("value");
        return this;
    }

    /**
     * Description of status check.
     */
    public DuoWorkflowEnablementCheckCgBuilder message() {
        return $_field("message");
    }

    /**
     * Description of status check.
     */
    public DuoWorkflowEnablementCheckCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the status check.
     */
    public DuoWorkflowEnablementCheckCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the status check.
     */
    public DuoWorkflowEnablementCheckCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the check was successful or not.
     */
    public DuoWorkflowEnablementCheckCgBuilder value() {
        return $_field("value");
    }

    /**
     * Whether the check was successful or not.
     */
    public DuoWorkflowEnablementCheckCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
