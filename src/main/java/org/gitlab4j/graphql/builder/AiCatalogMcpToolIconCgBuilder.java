package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An icon advertised for an MCP tool, per the MCP spec icons field.
 */
public class AiCatalogMcpToolIconCgBuilder extends CgTypeBuilder<AiCatalogMcpToolIconCgBuilder> {

    public AiCatalogMcpToolIconCgBuilder() {
        super("AiCatalogMcpToolIcon");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogMcpToolIconCgBuilder $_addAllFields() {
        $_field("mimeType");
        $_field("src");
        $_field("theme");
        return this;
    }

    /**
     * MIME type of the icon image.
     */
    public AiCatalogMcpToolIconCgBuilder mimeType() {
        return $_field("mimeType");
    }

    /**
     * MIME type of the icon image.
     */
    public AiCatalogMcpToolIconCgBuilder mimeType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mimeType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the icon image.
     */
    public AiCatalogMcpToolIconCgBuilder src() {
        return $_field("src");
    }

    /**
     * URL to the icon image.
     */
    public AiCatalogMcpToolIconCgBuilder src(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("src", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Theme the icon is intended for: "light" or "dark".
     */
    public AiCatalogMcpToolIconCgBuilder theme() {
        return $_field("theme");
    }

    /**
     * Theme the icon is intended for: "light" or "dark".
     */
    public AiCatalogMcpToolIconCgBuilder theme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("theme", new CgFieldBuilder.WithoutArgs(), options);
    }
}
