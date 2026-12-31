package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PackageMetadataAdvisory.
 */
public class PackageMetadataAdvisoryConnectionCgBuilder extends CgTypeBuilder<PackageMetadataAdvisoryConnectionCgBuilder> {

    public PackageMetadataAdvisoryConnectionCgBuilder() {
        super("PackageMetadataAdvisoryConnection");
    }

    /**
     * A list of edges.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder edges(Consumer<PackageMetadataAdvisoryEdgeCgBuilder> selection) {
        return $_field("edges", new PackageMetadataAdvisoryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder edges(PackageMetadataAdvisoryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder edges(Consumer<PackageMetadataAdvisoryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PackageMetadataAdvisoryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder edges(PackageMetadataAdvisoryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder nodes(Consumer<PackageMetadataAdvisoryCgBuilder> selection) {
        return $_field("nodes", new PackageMetadataAdvisoryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder nodes(PackageMetadataAdvisoryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder nodes(Consumer<PackageMetadataAdvisoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PackageMetadataAdvisoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder nodes(PackageMetadataAdvisoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageMetadataAdvisoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
