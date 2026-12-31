package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Paginated dependency paths for SBOM occurrences
 */
public class DependencyPathPageCgBuilder extends CgTypeBuilder<DependencyPathPageCgBuilder> {

    public DependencyPathPageCgBuilder() {
        super("DependencyPathPage");
    }

    /**
     * List of dependency path edges.
     */
    public DependencyPathPageCgBuilder edges(Consumer<DependencyPathEdgeCgBuilder> selection) {
        return $_field("edges", new DependencyPathEdgeCgBuilder(), selection);
    }

    /**
     * List of dependency path edges.
     */
    public DependencyPathPageCgBuilder edges(DependencyPathEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * List of dependency path edges.
     */
    public DependencyPathPageCgBuilder edges(Consumer<DependencyPathEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DependencyPathEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of dependency path edges.
     */
    public DependencyPathPageCgBuilder edges(DependencyPathEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of dependency paths.
     */
    public DependencyPathPageCgBuilder nodes(Consumer<DependencyPathCgBuilder> selection) {
        return $_field("nodes", new DependencyPathCgBuilder(), selection);
    }

    /**
     * List of dependency paths.
     */
    public DependencyPathPageCgBuilder nodes(DependencyPathCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * List of dependency paths.
     */
    public DependencyPathPageCgBuilder nodes(Consumer<DependencyPathCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DependencyPathCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of dependency paths.
     */
    public DependencyPathPageCgBuilder nodes(DependencyPathCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pagination information for dependency paths.
     */
    public DependencyPathPageCgBuilder pageInfo(Consumer<DependencyPathPageInfoCgBuilder> selection) {
        return $_field("pageInfo", new DependencyPathPageInfoCgBuilder(), selection);
    }

    /**
     * Pagination information for dependency paths.
     */
    public DependencyPathPageCgBuilder pageInfo(DependencyPathPageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Pagination information for dependency paths.
     */
    public DependencyPathPageCgBuilder pageInfo(Consumer<DependencyPathPageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new DependencyPathPageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pagination information for dependency paths.
     */
    public DependencyPathPageCgBuilder pageInfo(DependencyPathPageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
