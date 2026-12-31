package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AiNamespaceSettingsCgBuilder extends CgTypeBuilder<AiNamespaceSettingsCgBuilder> {

    public AiNamespaceSettingsCgBuilder() {
        super("AiNamespaceSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiNamespaceSettingsCgBuilder $_addAllFields() {
        $_field("aiCatalogRestrictedToGroupHierarchy");
        $_field("duoWorkflowMcpEnabled");
        $_field("promptInjectionProtectionLevel");
        $_field("webSearchEnabled");
        return this;
    }

    /**
     * Indicates whether the AI Catalog is restricted to items within the top-level group's hierarchy.
     */
    public AiNamespaceSettingsCgBuilder aiCatalogRestrictedToGroupHierarchy() {
        return $_field("aiCatalogRestrictedToGroupHierarchy");
    }

    /**
     * Indicates whether the AI Catalog is restricted to items within the top-level group's hierarchy.
     */
    public AiNamespaceSettingsCgBuilder aiCatalogRestrictedToGroupHierarchy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogRestrictedToGroupHierarchy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the namespace has MCP enabled.
     */
    public AiNamespaceSettingsCgBuilder duoWorkflowMcpEnabled() {
        return $_field("duoWorkflowMcpEnabled");
    }

    /**
     * Indicates whether the namespace has MCP enabled.
     */
    public AiNamespaceSettingsCgBuilder duoWorkflowMcpEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowMcpEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Level of prompt injection protection for the namespace.
     */
    public AiNamespaceSettingsCgBuilder promptInjectionProtectionLevel() {
        return $_field("promptInjectionProtectionLevel");
    }

    /**
     * Level of prompt injection protection for the namespace.
     */
    public AiNamespaceSettingsCgBuilder promptInjectionProtectionLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("promptInjectionProtectionLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether web search is allowed in GitLab Duo Chat for the namespace.
     */
    public AiNamespaceSettingsCgBuilder webSearchEnabled() {
        return $_field("webSearchEnabled");
    }

    /**
     * Indicates whether web search is allowed in GitLab Duo Chat for the namespace.
     */
    public AiNamespaceSettingsCgBuilder webSearchEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webSearchEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
