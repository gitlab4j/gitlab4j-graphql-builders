package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ImportSourceUser.
 */
public class ImportSourceUserConnectionCgBuilder extends CgTypeBuilder<ImportSourceUserConnectionCgBuilder> {

    public ImportSourceUserConnectionCgBuilder() {
        super("ImportSourceUserConnection");
    }

    /**
     * A list of edges.
     */
    public ImportSourceUserConnectionCgBuilder edges(Consumer<ImportSourceUserEdgeCgBuilder> selection) {
        return $_field("edges", new ImportSourceUserEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ImportSourceUserConnectionCgBuilder edges(ImportSourceUserEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ImportSourceUserConnectionCgBuilder edges(Consumer<ImportSourceUserEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ImportSourceUserEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ImportSourceUserConnectionCgBuilder edges(ImportSourceUserEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ImportSourceUserConnectionCgBuilder nodes(Consumer<ImportSourceUserCgBuilder> selection) {
        return $_field("nodes", new ImportSourceUserCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ImportSourceUserConnectionCgBuilder nodes(ImportSourceUserCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ImportSourceUserConnectionCgBuilder nodes(Consumer<ImportSourceUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ImportSourceUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ImportSourceUserConnectionCgBuilder nodes(ImportSourceUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ImportSourceUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ImportSourceUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ImportSourceUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ImportSourceUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
