package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Model offered for Model Selection
 */
public class AiModelSelectionOfferedModelCgBuilder extends CgTypeBuilder<AiModelSelectionOfferedModelCgBuilder> {

    public AiModelSelectionOfferedModelCgBuilder() {
        super("AiModelSelectionOfferedModel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionOfferedModelCgBuilder $_addAllFields() {
        $_field("name");
        $_field("ref");
        return this;
    }

    /**
     * Presentational cost indicator for model usage, e.g "$", "$$", "$$$". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder costIndicator() {
        return $_field("costIndicator");
    }

    /**
     * Presentational cost indicator for model usage, e.g "$", "$$", "$$$". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder costIndicator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costIndicator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Brief description of the model, e.g "Fast, cost-effective responses". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder modelDescription() {
        return $_field("modelDescription");
    }

    /**
     * Brief description of the model, e.g "Fast, cost-effective responses". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder modelDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Provider for the model, e.g "OpenAI". Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder modelProvider() {
        return $_field("modelProvider");
    }

    /**
     * Provider for the model, e.g "OpenAI". Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder modelProvider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelProvider", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Humanized name for the offered model, e.g "Chat GPT 4o".
     */
    public AiModelSelectionOfferedModelCgBuilder name() {
        return $_field("name");
    }

    /**
     * Humanized name for the offered model, e.g "Chat GPT 4o".
     */
    public AiModelSelectionOfferedModelCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the offered model.
     */
    public AiModelSelectionOfferedModelCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Identifier for the offered model.
     */
    public AiModelSelectionOfferedModelCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether GitLab Credits must be purchased before the current user can use this model. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder requiresPaidCredits() {
        return $_field("requiresPaidCredits");
    }

    /**
     * Whether GitLab Credits must be purchased before the current user can use this model. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiModelSelectionOfferedModelCgBuilder requiresPaidCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiresPaidCredits", new CgFieldBuilder.WithoutArgs(), options);
    }
}
