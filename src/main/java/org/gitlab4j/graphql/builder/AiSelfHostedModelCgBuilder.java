package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Self-hosted LLM servers
 */
public class AiSelfHostedModelCgBuilder extends CgTypeBuilder<AiSelfHostedModelCgBuilder> {

    public AiSelfHostedModelCgBuilder() {
        super("AiSelfHostedModel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiSelfHostedModelCgBuilder $_addAllFields() {
        $_field("apiToken");
        $_field("createdAt");
        $_field("endpoint");
        $_field("hasApiToken");
        $_field("iamRole");
        $_field("id");
        $_field("identifier");
        $_field("model");
        $_field("modelDisplayName");
        $_field("name");
        $_field("provider");
        $_field("releaseState");
        $_field("updatedAt");
        return this;
    }

    /**
     * Optional API key for the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder apiToken() {
        return $_field("apiToken");
    }

    /**
     * Optional API key for the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder apiToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of creation.
     */
    public AiSelfHostedModelCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of creation.
     */
    public AiSelfHostedModelCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Endpoint of the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder endpoint() {
        return $_field("endpoint");
    }

    /**
     * Endpoint of the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder endpoint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endpoint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI feature settings using the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder featureSettings(Consumer<AiFeatureSettingConnectionCgBuilder> selection) {
        return $_field("featureSettings", new AiFeatureSettingConnectionCgBuilder(), selection);
    }

    /**
     * AI feature settings using the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder featureSettings(AiFeatureSettingConnectionCgBuilder selection) {
        return $_field("featureSettings", selection);
    }

    /**
     * AI feature settings using the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder featureSettings(Consumer<AiFeatureSettingConnectionCgBuilder> selection, Consumer<FeatureSettingsArgs> options) {
        return $_field("featureSettings", new AiFeatureSettingConnectionCgBuilder(), selection, new FeatureSettingsArgs(), options);
    }

    /**
     * AI feature settings using the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder featureSettings(AiFeatureSettingConnectionCgBuilder selection, Consumer<FeatureSettingsArgs> options) {
        return $_field("featureSettings", selection, new FeatureSettingsArgs(), options);
    }

    /**
     * Indicates if an API key is set for the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder hasApiToken() {
        return $_field("hasApiToken");
    }

    /**
     * Indicates if an API key is set for the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder hasApiToken(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasApiToken", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IAM role ARN that the AI Gateway assumes when calling Amazon Bedrock.
     */
    public AiSelfHostedModelCgBuilder iamRole() {
        return $_field("iamRole");
    }

    /**
     * IAM role ARN that the AI Gateway assumes when calling Amazon Bedrock.
     */
    public AiSelfHostedModelCgBuilder iamRole(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iamRole", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the self-hosted model server.
     */
    public AiSelfHostedModelCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for 3rd party model provider.
     */
    public AiSelfHostedModelCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Identifier for 3rd party model provider.
     */
    public AiSelfHostedModelCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI model deployed.
     */
    public AiSelfHostedModelCgBuilder model() {
        return $_field("model");
    }

    /**
     * AI model deployed.
     */
    public AiSelfHostedModelCgBuilder model(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("model", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the AI model deployed.
     */
    public AiSelfHostedModelCgBuilder modelDisplayName() {
        return $_field("modelDisplayName");
    }

    /**
     * Display name of the AI model deployed.
     */
    public AiSelfHostedModelCgBuilder modelDisplayName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modelDisplayName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment name of the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder name() {
        return $_field("name");
    }

    /**
     * Deployment name of the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Provider for the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder provider() {
        return $_field("provider");
    }

    /**
     * Provider for the self-hosted model.
     */
    public AiSelfHostedModelCgBuilder provider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("provider", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab release status of the model.
     */
    public AiSelfHostedModelCgBuilder releaseState() {
        return $_field("releaseState");
    }

    /**
     * GitLab release status of the model.
     */
    public AiSelfHostedModelCgBuilder releaseState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releaseState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last update.
     */
    public AiSelfHostedModelCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of last update.
     */
    public AiSelfHostedModelCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>featureSettings</code>. The required ones are always parameters of the method.
     */
    public static class FeatureSettingsArgs extends CgFieldBuilder<FeatureSettingsArgs> {

        public FeatureSettingsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FeatureSettingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FeatureSettingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FeatureSettingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FeatureSettingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FeatureSettingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FeatureSettingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FeatureSettingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FeatureSettingsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
