package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog agent version
 */
public class AiCatalogAgentVersionCgBuilder extends CgTypeBuilder<AiCatalogAgentVersionCgBuilder> {

    public AiCatalogAgentVersionCgBuilder() {
        super("AiCatalogAgentVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogAgentVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("deprecated");
        $_field("humanVersionName");
        $_field("id");
        $_field("released");
        $_field("releasedAt");
        $_field("systemPrompt");
        $_field("updatedAt");
        $_field("userPrompt");
        $_field("versionName");
        return this;
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogAgentVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogAgentVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogAgentVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogAgentVersionCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogAgentVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogAgentVersionCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogAgentVersionCgBuilder deprecated() {
        return $_field("deprecated");
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogAgentVersionCgBuilder deprecated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogAgentVersionCgBuilder humanVersionName() {
        return $_field("humanVersionName");
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogAgentVersionCgBuilder humanVersionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanVersionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the item version.
     */
    public AiCatalogAgentVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the item version.
     */
    public AiCatalogAgentVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogAgentVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogAgentVersionCgBuilder item(AiCatalogItemCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogAgentVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogAgentVersionCgBuilder item(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * MCP servers associated with the item. Introduced in GitLab 18.10: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpServers(Consumer<AiCatalogMcpServerConnectionCgBuilder> selection) {
        return $_field("mcpServers", new AiCatalogMcpServerConnectionCgBuilder(), selection);
    }

    /**
     * MCP servers associated with the item. Introduced in GitLab 18.10: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpServers(AiCatalogMcpServerConnectionCgBuilder selection) {
        return $_field("mcpServers", selection);
    }

    /**
     * MCP servers associated with the item. Introduced in GitLab 18.10: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpServers(Consumer<AiCatalogMcpServerConnectionCgBuilder> selection, Consumer<McpServersArgs> options) {
        return $_field("mcpServers", new AiCatalogMcpServerConnectionCgBuilder(), selection, new McpServersArgs(), options);
    }

    /**
     * MCP servers associated with the item. Introduced in GitLab 18.10: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpServers(AiCatalogMcpServerConnectionCgBuilder selection, Consumer<McpServersArgs> options) {
        return $_field("mcpServers", selection, new McpServersArgs(), options);
    }

    /**
     * List of MCP tools enabled for the agent. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpTools() {
        return $_field("mcpTools");
    }

    /**
     * List of MCP tools enabled for the agent. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiCatalogAgentVersionCgBuilder mcpTools(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mcpTools", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogAgentVersionCgBuilder released() {
        return $_field("released");
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogAgentVersionCgBuilder released(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("released", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogAgentVersionCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogAgentVersionCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * System prompt for the agent.
     */
    public AiCatalogAgentVersionCgBuilder systemPrompt() {
        return $_field("systemPrompt");
    }

    /**
     * System prompt for the agent.
     */
    public AiCatalogAgentVersionCgBuilder systemPrompt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemPrompt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of GitLab tools enabled for the agent.
     */
    public AiCatalogAgentVersionCgBuilder tools(Consumer<AiCatalogBuiltInToolConnectionCgBuilder> selection) {
        return $_field("tools", new AiCatalogBuiltInToolConnectionCgBuilder(), selection);
    }

    /**
     * List of GitLab tools enabled for the agent.
     */
    public AiCatalogAgentVersionCgBuilder tools(AiCatalogBuiltInToolConnectionCgBuilder selection) {
        return $_field("tools", selection);
    }

    /**
     * List of GitLab tools enabled for the agent.
     */
    public AiCatalogAgentVersionCgBuilder tools(Consumer<AiCatalogBuiltInToolConnectionCgBuilder> selection, Consumer<ToolsArgs> options) {
        return $_field("tools", new AiCatalogBuiltInToolConnectionCgBuilder(), selection, new ToolsArgs(), options);
    }

    /**
     * List of GitLab tools enabled for the agent.
     */
    public AiCatalogAgentVersionCgBuilder tools(AiCatalogBuiltInToolConnectionCgBuilder selection, Consumer<ToolsArgs> options) {
        return $_field("tools", selection, new ToolsArgs(), options);
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogAgentVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogAgentVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User prompt for the agent.
     */
    public AiCatalogAgentVersionCgBuilder userPrompt() {
        return $_field("userPrompt");
    }

    /**
     * User prompt for the agent.
     */
    public AiCatalogAgentVersionCgBuilder userPrompt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPrompt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogAgentVersionCgBuilder versionName() {
        return $_field("versionName");
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogAgentVersionCgBuilder versionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>mcpServers</code>. The required ones are always parameters of the method.
     */
    public static class McpServersArgs extends CgFieldBuilder<McpServersArgs> {

        public McpServersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public McpServersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public McpServersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public McpServersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public McpServersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public McpServersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public McpServersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public McpServersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public McpServersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>tools</code>. The required ones are always parameters of the method.
     */
    public static class ToolsArgs extends CgFieldBuilder<ToolsArgs> {

        public ToolsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ToolsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ToolsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ToolsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ToolsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ToolsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ToolsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ToolsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ToolsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
