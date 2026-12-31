package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An MCP tool dynamically discovered from the GitLab MCP server.
 */
public class AiCatalogMcpToolCgBuilder extends CgTypeBuilder<AiCatalogMcpToolCgBuilder> {

    public AiCatalogMcpToolCgBuilder() {
        super("AiCatalogMcpTool");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogMcpToolCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        $_field("title");
        return this;
    }

    /**
     * Description of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icons advertised for the MCP tool, per the MCP spec icons field.
     */
    public AiCatalogMcpToolCgBuilder icons(Consumer<AiCatalogMcpToolIconCgBuilder> selection) {
        return $_field("icons", new AiCatalogMcpToolIconCgBuilder(), selection);
    }

    /**
     * Icons advertised for the MCP tool, per the MCP spec icons field.
     */
    public AiCatalogMcpToolCgBuilder icons(AiCatalogMcpToolIconCgBuilder selection) {
        return $_field("icons", selection);
    }

    /**
     * Icons advertised for the MCP tool, per the MCP spec icons field.
     */
    public AiCatalogMcpToolCgBuilder icons(Consumer<AiCatalogMcpToolIconCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icons", new AiCatalogMcpToolIconCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icons advertised for the MCP tool, per the MCP spec icons field.
     */
    public AiCatalogMcpToolCgBuilder icons(AiCatalogMcpToolIconCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icons", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Machine-readable name of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder name() {
        return $_field("name");
    }

    /**
     * Machine-readable name of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable title of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder title() {
        return $_field("title");
    }

    /**
     * Human-readable title of the MCP tool.
     */
    public AiCatalogMcpToolCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
