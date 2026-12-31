package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Model Selection feature setting for namespaces.
 */
public class AiModelSelectionNamespaceFeatureSettingCgBuilder extends CgTypeBuilder<AiModelSelectionNamespaceFeatureSettingCgBuilder> {

    public AiModelSelectionNamespaceFeatureSettingCgBuilder() {
        super("AiModelSelectionNamespaceFeatureSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder $_addAllFields() {
        $_field("feature");
        $_field("mainFeature");
        $_field("title");
        return this;
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder allowList(Consumer<AiModelSelectionAllowListCgBuilder> selection) {
        return $_field("allowList", new AiModelSelectionAllowListCgBuilder(), selection);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder allowList(AiModelSelectionAllowListCgBuilder selection) {
        return $_field("allowList", selection);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder allowList(Consumer<AiModelSelectionAllowListCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowList", new AiModelSelectionAllowListCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder allowList(AiModelSelectionAllowListCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowList", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder defaultModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("defaultModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder defaultModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("defaultModel", selection);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder defaultModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder defaultModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the AI feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder feature() {
        return $_field("feature");
    }

    /**
     * Identifier for the AI feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder feature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("feature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Displayed name of the main feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder mainFeature() {
        return $_field("mainFeature");
    }

    /**
     * Displayed name of the main feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder mainFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mainFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace that the feature setting is set for.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder namespace(Consumer<GroupCgBuilder> selection) {
        return $_field("namespace", new GroupCgBuilder(), selection);
    }

    /**
     * Namespace that the feature setting is set for.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder namespace(GroupCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace that the feature setting is set for.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder namespace(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace that the feature setting is set for.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder namespace(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectableModels(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("selectableModels", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectableModels(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("selectableModels", selection);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectableModels(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectableModels", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectableModels(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectableModels", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the current model selected.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectedModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("selectedModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * Identifier of the current model selected.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectedModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("selectedModel", selection);
    }

    /**
     * Identifier of the current model selected.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectedModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectedModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the current model selected.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder selectedModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectedModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Displayed AI feature name.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder title() {
        return $_field("title");
    }

    /**
     * Displayed AI feature name.
     */
    public AiModelSelectionNamespaceFeatureSettingCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
