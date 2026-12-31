package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Core Agent available for GitLab features.
 */
public class AiFoundationalChatAgentCgBuilder extends CgTypeBuilder<AiFoundationalChatAgentCgBuilder> {

    public AiFoundationalChatAgentCgBuilder() {
        super("AiFoundationalChatAgent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFoundationalChatAgentCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("description");
        $_field("id");
        $_field("itemType");
        $_field("name");
        $_field("reference");
        $_field("referenceWithVersion");
        $_field("selectableInChat");
        $_field("systemPrompt");
        $_field("version");
        $_field("visibility");
        return this;
    }

    /**
     * Avatar URL of the foundational chat agent.
     */
    public AiFoundationalChatAgentCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the foundational chat agent.
     */
    public AiFoundationalChatAgentCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the agent.
     */
    public AiFoundationalChatAgentCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the agent.
     */
    public AiFoundationalChatAgentCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow versioning parameters used when starting a workflow for this agent. Null for agents that resolve versioning elsewhere (e.g. AI Catalog-backed agents).
     */
    public AiFoundationalChatAgentCgBuilder flowConfig(Consumer<AiFoundationalChatAgentFlowConfigCgBuilder> selection) {
        return $_field("flowConfig", new AiFoundationalChatAgentFlowConfigCgBuilder(), selection);
    }

    /**
     * Flow versioning parameters used when starting a workflow for this agent. Null for agents that resolve versioning elsewhere (e.g. AI Catalog-backed agents).
     */
    public AiFoundationalChatAgentCgBuilder flowConfig(AiFoundationalChatAgentFlowConfigCgBuilder selection) {
        return $_field("flowConfig", selection);
    }

    /**
     * Flow versioning parameters used when starting a workflow for this agent. Null for agents that resolve versioning elsewhere (e.g. AI Catalog-backed agents).
     */
    public AiFoundationalChatAgentCgBuilder flowConfig(Consumer<AiFoundationalChatAgentFlowConfigCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowConfig", new AiFoundationalChatAgentFlowConfigCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow versioning parameters used when starting a workflow for this agent. Null for agents that resolve versioning elsewhere (e.g. AI Catalog-backed agents).
     */
    public AiFoundationalChatAgentCgBuilder flowConfig(AiFoundationalChatAgentFlowConfigCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowConfig", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the foundational chat agent.
     */
    public AiFoundationalChatAgentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the foundational chat agent.
     */
    public AiFoundationalChatAgentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the agent.
     */
    public AiFoundationalChatAgentCgBuilder itemType() {
        return $_field("itemType");
    }

    /**
     * Type of the agent.
     */
    public AiFoundationalChatAgentCgBuilder itemType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the agent.
     */
    public AiFoundationalChatAgentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the agent.
     */
    public AiFoundationalChatAgentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference ID of the agent.
     */
    public AiFoundationalChatAgentCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Reference ID of the agent.
     */
    public AiFoundationalChatAgentCgBuilder reference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versioned reference of the agent.
     */
    public AiFoundationalChatAgentCgBuilder referenceWithVersion() {
        return $_field("referenceWithVersion");
    }

    /**
     * Versioned reference of the agent.
     */
    public AiFoundationalChatAgentCgBuilder referenceWithVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referenceWithVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the agent is selectable in the chat agent selection UI.
     */
    public AiFoundationalChatAgentCgBuilder selectableInChat() {
        return $_field("selectableInChat");
    }

    /**
     * Whether the agent is selectable in the chat agent selection UI.
     */
    public AiFoundationalChatAgentCgBuilder selectableInChat(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("selectableInChat", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * System prompt for the agent.
     */
    public AiFoundationalChatAgentCgBuilder systemPrompt() {
        return $_field("systemPrompt");
    }

    /**
     * System prompt for the agent.
     */
    public AiFoundationalChatAgentCgBuilder systemPrompt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemPrompt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of built-in tools enabled for the agent.
     */
    public AiFoundationalChatAgentCgBuilder tools(Consumer<AiCatalogBuiltInToolCgBuilder> selection) {
        return $_field("tools", new AiCatalogBuiltInToolCgBuilder(), selection);
    }

    /**
     * List of built-in tools enabled for the agent.
     */
    public AiFoundationalChatAgentCgBuilder tools(AiCatalogBuiltInToolCgBuilder selection) {
        return $_field("tools", selection);
    }

    /**
     * List of built-in tools enabled for the agent.
     */
    public AiFoundationalChatAgentCgBuilder tools(Consumer<AiCatalogBuiltInToolCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tools", new AiCatalogBuiltInToolCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of built-in tools enabled for the agent.
     */
    public AiFoundationalChatAgentCgBuilder tools(AiCatalogBuiltInToolCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tools", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the agent.
     */
    public AiFoundationalChatAgentCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the agent.
     */
    public AiFoundationalChatAgentCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility of the agent in the catalog.
     */
    public AiFoundationalChatAgentCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the agent in the catalog.
     */
    public AiFoundationalChatAgentCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }
}
