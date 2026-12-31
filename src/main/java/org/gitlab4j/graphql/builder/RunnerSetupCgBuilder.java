package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RunnerSetupCgBuilder extends CgTypeBuilder<RunnerSetupCgBuilder> {

    public RunnerSetupCgBuilder() {
        super("RunnerSetup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerSetupCgBuilder $_addAllFields() {
        $_field("installInstructions");
        $_field("registerInstructions");
        return this;
    }

    /**
     * Instructions for installing the runner on the specified architecture.
     */
    public RunnerSetupCgBuilder installInstructions() {
        return $_field("installInstructions");
    }

    /**
     * Instructions for installing the runner on the specified architecture.
     */
    public RunnerSetupCgBuilder installInstructions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("installInstructions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Instructions for registering the runner. The actual registration tokens are not included in the commands. Instead, a placeholder `$REGISTRATION_TOKEN` is shown.
     */
    public RunnerSetupCgBuilder registerInstructions() {
        return $_field("registerInstructions");
    }

    /**
     * Instructions for registering the runner. The actual registration tokens are not included in the commands. Instead, a placeholder `$REGISTRATION_TOKEN` is shown.
     */
    public RunnerSetupCgBuilder registerInstructions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registerInstructions", new CgFieldBuilder.WithoutArgs(), options);
    }
}
