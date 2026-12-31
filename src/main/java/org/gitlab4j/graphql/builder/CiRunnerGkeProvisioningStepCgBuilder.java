package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Step used to provision the runner to GKE.
 */
public class CiRunnerGkeProvisioningStepCgBuilder extends CgTypeBuilder<CiRunnerGkeProvisioningStepCgBuilder> {

    public CiRunnerGkeProvisioningStepCgBuilder() {
        super("CiRunnerGkeProvisioningStep");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerGkeProvisioningStepCgBuilder $_addAllFields() {
        $_field("instructions");
        $_field("languageIdentifier");
        $_field("title");
        return this;
    }

    /**
     * Instructions to provision the runner.
     */
    public CiRunnerGkeProvisioningStepCgBuilder instructions() {
        return $_field("instructions");
    }

    /**
     * Instructions to provision the runner.
     */
    public CiRunnerGkeProvisioningStepCgBuilder instructions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("instructions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the language used for the instructions field. This identifier can be any of the identifiers specified in the [list of supported languages and lexers](https://github.com/rouge-ruby/rouge/wiki/List-of-supported-languages-and-lexers).
     */
    public CiRunnerGkeProvisioningStepCgBuilder languageIdentifier() {
        return $_field("languageIdentifier");
    }

    /**
     * Identifier of the language used for the instructions field. This identifier can be any of the identifiers specified in the [list of supported languages and lexers](https://github.com/rouge-ruby/rouge/wiki/List-of-supported-languages-and-lexers).
     */
    public CiRunnerGkeProvisioningStepCgBuilder languageIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languageIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the step.
     */
    public CiRunnerGkeProvisioningStepCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the step.
     */
    public CiRunnerGkeProvisioningStepCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
