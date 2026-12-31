package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for JiraImport.
 */
public class JiraImportConnectionCgBuilder extends CgTypeBuilder<JiraImportConnectionCgBuilder> {

    public JiraImportConnectionCgBuilder() {
        super("JiraImportConnection");
    }

    /**
     * A list of edges.
     */
    public JiraImportConnectionCgBuilder edges(Consumer<JiraImportEdgeCgBuilder> selection) {
        return $_field("edges", new JiraImportEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public JiraImportConnectionCgBuilder edges(JiraImportEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public JiraImportConnectionCgBuilder edges(Consumer<JiraImportEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new JiraImportEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public JiraImportConnectionCgBuilder edges(JiraImportEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public JiraImportConnectionCgBuilder nodes(Consumer<JiraImportCgBuilder> selection) {
        return $_field("nodes", new JiraImportCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public JiraImportConnectionCgBuilder nodes(JiraImportCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public JiraImportConnectionCgBuilder nodes(Consumer<JiraImportCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new JiraImportCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public JiraImportConnectionCgBuilder nodes(JiraImportCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public JiraImportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public JiraImportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public JiraImportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public JiraImportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
