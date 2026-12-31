package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab-managed model row in the model selection allowlist for a feature
 */
public class AiModelSelectionAllowListModelCgBuilder extends CgTypeBuilder<AiModelSelectionAllowListModelCgBuilder> {

    public AiModelSelectionAllowListModelCgBuilder() {
        super("AiModelSelectionAllowListModel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionAllowListModelCgBuilder $_addAllFields() {
        $_field("allowed");
        $_field("currentlyChosenModelForFeature");
        $_field("name");
        $_field("ref");
        return this;
    }

    /**
     * Whether the model is allowed for this feature under the effective allowlist. The currently chosen/default model for the feature is implicitly allowed and is therefore true even when the allowlist is enabled and the model is not in the stored allowlist refs.
     */
    public AiModelSelectionAllowListModelCgBuilder allowed() {
        return $_field("allowed");
    }

    /**
     * Whether the model is allowed for this feature under the effective allowlist. The currently chosen/default model for the feature is implicitly allowed and is therefore true even when the allowlist is enabled and the model is not in the stored allowlist refs.
     */
    public AiModelSelectionAllowListModelCgBuilder allowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Presentational cost indicator for model usage, e.g "$", "$$", "$$$". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder costIndicator() {
        return $_field("costIndicator");
    }

    /**
     * Presentational cost indicator for model usage, e.g "$", "$$", "$$$". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder costIndicator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costIndicator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether this model is the currently chosen/default model for the feature. This is the admin-chosen model when set, otherwise the GitLab default model from definitions.
     */
    public AiModelSelectionAllowListModelCgBuilder currentlyChosenModelForFeature() {
        return $_field("currentlyChosenModelForFeature");
    }

    /**
     * Whether this model is the currently chosen/default model for the feature. This is the admin-chosen model when set, otherwise the GitLab default model from definitions.
     */
    public AiModelSelectionAllowListModelCgBuilder currentlyChosenModelForFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentlyChosenModelForFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Brief description of the model, e.g "Fast, cost-effective responses". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder modelDescription() {
        return $_field("modelDescription");
    }

    /**
     * Brief description of the model, e.g "Fast, cost-effective responses". Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder modelDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Provider for the model, e.g "OpenAI". Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder modelProvider() {
        return $_field("modelProvider");
    }

    /**
     * Provider for the model, e.g "OpenAI". Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiModelSelectionAllowListModelCgBuilder modelProvider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelProvider", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Humanized name for the offered model, e.g "Chat GPT 4o".
     */
    public AiModelSelectionAllowListModelCgBuilder name() {
        return $_field("name");
    }

    /**
     * Humanized name for the offered model, e.g "Chat GPT 4o".
     */
    public AiModelSelectionAllowListModelCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the offered model.
     */
    public AiModelSelectionAllowListModelCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Identifier for the offered model.
     */
    public AiModelSelectionAllowListModelCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }
}
