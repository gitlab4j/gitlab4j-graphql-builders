package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Available models for Duo Agentic Chat
 */
public class AvailableModelsCgBuilder extends CgTypeBuilder<AvailableModelsCgBuilder> {

    public AvailableModelsCgBuilder() {
        super("AvailableModels");
    }

    /**
     * Default LLM for Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder defaultModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("defaultModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * Default LLM for Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder defaultModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("defaultModel", selection);
    }

    /**
     * Default LLM for Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder defaultModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default LLM for Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder defaultModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pinned model for Duo Agentic Chat if set via feature settings.
     */
    public AvailableModelsCgBuilder pinnedModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("pinnedModel", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * Pinned model for Duo Agentic Chat if set via feature settings.
     */
    public AvailableModelsCgBuilder pinnedModel(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("pinnedModel", selection);
    }

    /**
     * Pinned model for Duo Agentic Chat if set via feature settings.
     */
    public AvailableModelsCgBuilder pinnedModel(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pinnedModel", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pinned model for Duo Agentic Chat if set via feature settings.
     */
    public AvailableModelsCgBuilder pinnedModel(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pinnedModel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs compatible with Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder selectableModels(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("selectableModels", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * LLMs compatible with Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder selectableModels(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("selectableModels", selection);
    }

    /**
     * LLMs compatible with Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder selectableModels(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectableModels", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LLMs compatible with Duo Agentic Chat.
     */
    public AvailableModelsCgBuilder selectableModels(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectableModels", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
