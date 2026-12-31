package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An MCP (Model Context Protocol) server
 */
public class AiCatalogMcpServerCgBuilder extends CgTypeBuilder<AiCatalogMcpServerCgBuilder> {

    public AiCatalogMcpServerCgBuilder() {
        super("AiCatalogMcpServer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogMcpServerCgBuilder $_addAllFields() {
        $_field("authType");
        $_field("blockStatus");
        $_field("createdAt");
        $_field("currentUserConnected");
        $_field("description");
        $_field("homepageUrl");
        $_field("id");
        $_field("name");
        $_field("oauthClientId");
        $_field("transport");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * Authentication type for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder authType() {
        return $_field("authType");
    }

    /**
     * Authentication type for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder authType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Block status of the MCP server for the given group or project (kill-switch state). Provide exactly one of `groupFullPath` or `projectFullPath`.
     */
    public AiCatalogMcpServerCgBuilder blockStatus() {
        return $_field("blockStatus");
    }

    /**
     * Block status of the MCP server for the given group or project (kill-switch state). Provide exactly one of `groupFullPath` or `projectFullPath`.
     */
    public AiCatalogMcpServerCgBuilder blockStatus(Consumer<BlockStatusArgs> options) {
        return $_field("blockStatus", new BlockStatusArgs(), options);
    }

    /**
     * Timestamp when the MCP server was created.
     */
    public AiCatalogMcpServerCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the MCP server was created.
     */
    public AiCatalogMcpServerCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user has connected to the MCP server.
     */
    public AiCatalogMcpServerCgBuilder currentUserConnected() {
        return $_field("currentUserConnected");
    }

    /**
     * Whether the current user has connected to the MCP server.
     */
    public AiCatalogMcpServerCgBuilder currentUserConnected(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentUserConnected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Homepage URL of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder homepageUrl() {
        return $_field("homepageUrl");
    }

    /**
     * Homepage URL of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder homepageUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("homepageUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * OAuth client ID for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder oauthClientId() {
        return $_field("oauthClientId");
    }

    /**
     * OAuth client ID for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder oauthClientId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oauthClientId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization that owns the MCP server.
     */
    public AiCatalogMcpServerCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Organization that owns the MCP server.
     */
    public AiCatalogMcpServerCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization that owns the MCP server.
     */
    public AiCatalogMcpServerCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization that owns the MCP server.
     */
    public AiCatalogMcpServerCgBuilder organization(OrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Transport type for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder transport() {
        return $_field("transport");
    }

    /**
     * Transport type for the MCP server.
     */
    public AiCatalogMcpServerCgBuilder transport(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("transport", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the MCP server was last updated.
     */
    public AiCatalogMcpServerCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the MCP server was last updated.
     */
    public AiCatalogMcpServerCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the MCP server.
     */
    public AiCatalogMcpServerCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>blockStatus</code>. The required ones are always parameters of the method.
     */
    public static class BlockStatusArgs extends CgFieldBuilder<BlockStatusArgs> {

        public BlockStatusArgs $_addAllArgs() {
            $_arg("groupFullPath");
            $_arg("projectFullPath");
            return this;
        }

        /**
         * Full path of the group to resolve the block status for.
         */
        public BlockStatusArgs groupFullPath() {
            return $_arg("groupFullPath");
        }

        /**
         * Full path of the group to resolve the block status for.
         */
        public BlockStatusArgs groupFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupFullPath", options);
        }

        /**
         * Full path of the project to resolve the block status for.
         */
        public BlockStatusArgs projectFullPath() {
            return $_arg("projectFullPath");
        }

        /**
         * Full path of the project to resolve the block status for.
         */
        public BlockStatusArgs projectFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectFullPath", options);
        }
    }
}
