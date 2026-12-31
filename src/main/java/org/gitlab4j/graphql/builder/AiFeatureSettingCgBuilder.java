package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Duo Chat feature setting
 */
public class AiFeatureSettingCgBuilder extends CgTypeBuilder<AiFeatureSettingCgBuilder> {

    public AiFeatureSettingCgBuilder() {
        super("AiFeatureSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFeatureSettingCgBuilder $_addAllFields() {
        $_field("compatibleLlms");
        $_field("feature");
        $_field("mainFeature");
        $_field("provider");
        $_field("releaseState");
        $_field("title");
        return this;
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiFeatureSettingCgBuilder allowList(Consumer<AiModelSelectionAllowListCgBuilder> selection) {
        return $_field("allowList", new AiModelSelectionAllowListCgBuilder(), selection);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiFeatureSettingCgBuilder allowList(AiModelSelectionAllowListCgBuilder selection) {
        return $_field("allowList", selection);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiFeatureSettingCgBuilder allowList(Consumer<AiModelSelectionAllowListCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowList", new AiModelSelectionAllowListCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model selection allowlist for the feature. Returns `null` when the current user cannot read the allowlist or when the feature does not support one. Introduced in GitLab 19.1: Status: Experiment.
     */
    public AiFeatureSettingCgBuilder allowList(AiModelSelectionAllowListCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowList", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiFeatureSettingCgBuilder compatibleLlms() {
        return $_field("compatibleLlms");
    }

    /**
     * LLMs Compatible with the feature.
     */
    public AiFeatureSettingCgBuilder compatibleLlms(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("compatibleLlms", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder defaultGitlabModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("defaultGitlabModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder defaultGitlabModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("defaultGitlabModel", selection);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder defaultGitlabModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultGitlabModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder defaultGitlabModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultGitlabModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the AI feature.
     */
    public AiFeatureSettingCgBuilder feature() {
        return $_field("feature");
    }

    /**
     * Identifier for the AI feature.
     */
    public AiFeatureSettingCgBuilder feature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("feature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder gitlabModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("gitlabModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder gitlabModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("gitlabModel", selection);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder gitlabModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder gitlabModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Displayed name of the main feature.
     */
    public AiFeatureSettingCgBuilder mainFeature() {
        return $_field("mainFeature");
    }

    /**
     * Displayed name of the main feature.
     */
    public AiFeatureSettingCgBuilder mainFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mainFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Humanized name for the AI feature, e.g "Code Completion".
     */
    public AiFeatureSettingCgBuilder provider() {
        return $_field("provider");
    }

    /**
     * Humanized name for the AI feature, e.g "Code Completion".
     */
    public AiFeatureSettingCgBuilder provider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("provider", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current release state of the feature.
     */
    public AiFeatureSettingCgBuilder releaseState() {
        return $_field("releaseState");
    }

    /**
     * Current release state of the feature.
     */
    public AiFeatureSettingCgBuilder releaseState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releaseState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Self-hosted model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder selfHostedModel(Consumer<AiSelfHostedModelCgBuilder> selection) {
        return $_field("selfHostedModel", new AiSelfHostedModelCgBuilder(), selection);
    }

    /**
     * Self-hosted model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder selfHostedModel(AiSelfHostedModelCgBuilder selection) {
        return $_field("selfHostedModel", selection);
    }

    /**
     * Self-hosted model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder selfHostedModel(Consumer<AiSelfHostedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selfHostedModel", new AiSelfHostedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Self-hosted model selected for use with the AI feature.
     */
    public AiFeatureSettingCgBuilder selfHostedModel(AiSelfHostedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selfHostedModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Displayed AI feature name.
     */
    public AiFeatureSettingCgBuilder title() {
        return $_field("title");
    }

    /**
     * Displayed AI feature name.
     */
    public AiFeatureSettingCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Valid GitLab managed models for the feature.
     */
    public AiFeatureSettingCgBuilder validGitlabModels(Consumer<AiModelSelectionOfferedModelConnectionCgBuilder> selection) {
        return $_field("validGitlabModels", new AiModelSelectionOfferedModelConnectionCgBuilder(), selection);
    }

    /**
     * Valid GitLab managed models for the feature.
     */
    public AiFeatureSettingCgBuilder validGitlabModels(AiModelSelectionOfferedModelConnectionCgBuilder selection) {
        return $_field("validGitlabModels", selection);
    }

    /**
     * Valid GitLab managed models for the feature.
     */
    public AiFeatureSettingCgBuilder validGitlabModels(Consumer<AiModelSelectionOfferedModelConnectionCgBuilder> selection, Consumer<ValidGitlabModelsArgs> options) {
        return $_field("validGitlabModels", new AiModelSelectionOfferedModelConnectionCgBuilder(), selection, new ValidGitlabModelsArgs(), options);
    }

    /**
     * Valid GitLab managed models for the feature.
     */
    public AiFeatureSettingCgBuilder validGitlabModels(AiModelSelectionOfferedModelConnectionCgBuilder selection, Consumer<ValidGitlabModelsArgs> options) {
        return $_field("validGitlabModels", selection, new ValidGitlabModelsArgs(), options);
    }

    /**
     * Compatible self-hosted models for the feature.
     */
    public AiFeatureSettingCgBuilder validModels(Consumer<AiSelfHostedModelConnectionCgBuilder> selection) {
        return $_field("validModels", new AiSelfHostedModelConnectionCgBuilder(), selection);
    }

    /**
     * Compatible self-hosted models for the feature.
     */
    public AiFeatureSettingCgBuilder validModels(AiSelfHostedModelConnectionCgBuilder selection) {
        return $_field("validModels", selection);
    }

    /**
     * Compatible self-hosted models for the feature.
     */
    public AiFeatureSettingCgBuilder validModels(Consumer<AiSelfHostedModelConnectionCgBuilder> selection, Consumer<ValidModelsArgs> options) {
        return $_field("validModels", new AiSelfHostedModelConnectionCgBuilder(), selection, new ValidModelsArgs(), options);
    }

    /**
     * Compatible self-hosted models for the feature.
     */
    public AiFeatureSettingCgBuilder validModels(AiSelfHostedModelConnectionCgBuilder selection, Consumer<ValidModelsArgs> options) {
        return $_field("validModels", selection, new ValidModelsArgs(), options);
    }

    /**
     * Arguments of <code>validGitlabModels</code>. The required ones are always parameters of the method.
     */
    public static class ValidGitlabModelsArgs extends CgFieldBuilder<ValidGitlabModelsArgs> {

        public ValidGitlabModelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValidGitlabModelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValidGitlabModelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValidGitlabModelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValidGitlabModelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValidGitlabModelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValidGitlabModelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValidGitlabModelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValidGitlabModelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>validModels</code>. The required ones are always parameters of the method.
     */
    public static class ValidModelsArgs extends CgFieldBuilder<ValidModelsArgs> {

        public ValidModelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValidModelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValidModelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValidModelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValidModelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValidModelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValidModelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValidModelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValidModelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
