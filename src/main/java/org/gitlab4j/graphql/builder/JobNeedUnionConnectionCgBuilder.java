package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for JobNeedUnion.
 */
public class JobNeedUnionConnectionCgBuilder extends CgTypeBuilder<JobNeedUnionConnectionCgBuilder> {

    public JobNeedUnionConnectionCgBuilder() {
        super("JobNeedUnionConnection");
    }

    /**
     * A list of edges.
     */
    public JobNeedUnionConnectionCgBuilder edges(Consumer<JobNeedUnionEdgeCgBuilder> selection) {
        return $_field("edges", new JobNeedUnionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public JobNeedUnionConnectionCgBuilder edges(JobNeedUnionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public JobNeedUnionConnectionCgBuilder edges(Consumer<JobNeedUnionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new JobNeedUnionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public JobNeedUnionConnectionCgBuilder edges(JobNeedUnionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public JobNeedUnionConnectionCgBuilder nodes(Consumer<JobNeedUnionCgBuilder> selection) {
        return $_field("nodes", new JobNeedUnionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public JobNeedUnionConnectionCgBuilder nodes(JobNeedUnionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public JobNeedUnionConnectionCgBuilder nodes(Consumer<JobNeedUnionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new JobNeedUnionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public JobNeedUnionConnectionCgBuilder nodes(JobNeedUnionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public JobNeedUnionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public JobNeedUnionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public JobNeedUnionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public JobNeedUnionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
