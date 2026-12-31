package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MarkdownPathsCgBuilder extends CgTypeBuilder<MarkdownPathsCgBuilder> {

    public MarkdownPathsCgBuilder() {
        super("MarkdownPaths");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MarkdownPathsCgBuilder $_addAllFields() {
        $_field("autocompleteSourcesPath");
        $_field("markdownPreviewPath");
        $_field("uploadsPath");
        return this;
    }

    /**
     * Supported paths for autocomplete sources for a given namespace.
     */
    public MarkdownPathsCgBuilder autocompleteSourcesPath() {
        return $_field("autocompleteSourcesPath");
    }

    /**
     * Supported paths for autocomplete sources for a given namespace.
     */
    public MarkdownPathsCgBuilder autocompleteSourcesPath(Consumer<AutocompleteSourcesPathArgs> options) {
        return $_field("autocompleteSourcesPath", new AutocompleteSourcesPathArgs(), options);
    }

    /**
     * Path for the markdown preview for given namespace.
     */
    public MarkdownPathsCgBuilder markdownPreviewPath() {
        return $_field("markdownPreviewPath");
    }

    /**
     * Path for the markdown preview for given namespace.
     */
    public MarkdownPathsCgBuilder markdownPreviewPath(Consumer<MarkdownPreviewPathArgs> options) {
        return $_field("markdownPreviewPath", new MarkdownPreviewPathArgs(), options);
    }

    /**
     * Uploads path for a given namespace.
     */
    public MarkdownPathsCgBuilder uploadsPath() {
        return $_field("uploadsPath");
    }

    /**
     * Uploads path for a given namespace.
     */
    public MarkdownPathsCgBuilder uploadsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    public MarkdownPathsCgBuilder $_onGroupNamespaceMarkdownPaths(Consumer<GroupNamespaceMarkdownPathsCgBuilder> selection) {
        return $_on(new GroupNamespaceMarkdownPathsCgBuilder(), selection);
    }

    public MarkdownPathsCgBuilder $_onGroupNamespaceMarkdownPaths(GroupNamespaceMarkdownPathsCgBuilder selection) {
        return $_on(selection);
    }

    public MarkdownPathsCgBuilder $_onProjectNamespaceMarkdownPaths(Consumer<ProjectNamespaceMarkdownPathsCgBuilder> selection) {
        return $_on(new ProjectNamespaceMarkdownPathsCgBuilder(), selection);
    }

    public MarkdownPathsCgBuilder $_onProjectNamespaceMarkdownPaths(ProjectNamespaceMarkdownPathsCgBuilder selection) {
        return $_on(selection);
    }

    public MarkdownPathsCgBuilder $_onUserNamespaceMarkdownPaths(Consumer<UserNamespaceMarkdownPathsCgBuilder> selection) {
        return $_on(new UserNamespaceMarkdownPathsCgBuilder(), selection);
    }

    public MarkdownPathsCgBuilder $_onUserNamespaceMarkdownPaths(UserNamespaceMarkdownPathsCgBuilder selection) {
        return $_on(selection);
    }

    /**
     * Arguments of <code>autocompleteSourcesPath</code>. The required ones are always parameters of the method.
     */
    public static class AutocompleteSourcesPathArgs extends CgFieldBuilder<AutocompleteSourcesPathArgs> {

        public AutocompleteSourcesPathArgs $_addAllArgs() {
            $_arg("iid");
            $_arg("workItemTypeId");
            return this;
        }

        /**
         * IID of the work item.
         */
        public AutocompleteSourcesPathArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the work item.
         */
        public AutocompleteSourcesPathArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * ID of the work item type.
         */
        public AutocompleteSourcesPathArgs workItemTypeId() {
            return $_arg("workItemTypeId");
        }

        /**
         * ID of the work item type.
         */
        public AutocompleteSourcesPathArgs workItemTypeId(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeId", options);
        }
    }

    /**
     * Arguments of <code>markdownPreviewPath</code>. The required ones are always parameters of the method.
     */
    public static class MarkdownPreviewPathArgs extends CgFieldBuilder<MarkdownPreviewPathArgs> {

        public MarkdownPreviewPathArgs $_addAllArgs() {
            $_arg("iid");
            return this;
        }

        /**
         * IID of the target item for markdown preview.
         */
        public MarkdownPreviewPathArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the target item for markdown preview.
         */
        public MarkdownPreviewPathArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }
    }
}
