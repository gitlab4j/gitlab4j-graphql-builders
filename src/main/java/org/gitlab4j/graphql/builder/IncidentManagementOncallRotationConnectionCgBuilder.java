package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for IncidentManagementOncallRotation.
 */
public class IncidentManagementOncallRotationConnectionCgBuilder extends CgTypeBuilder<IncidentManagementOncallRotationConnectionCgBuilder> {

    public IncidentManagementOncallRotationConnectionCgBuilder() {
        super("IncidentManagementOncallRotationConnection");
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder edges(Consumer<IncidentManagementOncallRotationEdgeCgBuilder> selection) {
        return $_field("edges", new IncidentManagementOncallRotationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder edges(IncidentManagementOncallRotationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder edges(Consumer<IncidentManagementOncallRotationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new IncidentManagementOncallRotationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder edges(IncidentManagementOncallRotationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder nodes(Consumer<IncidentManagementOncallRotationCgBuilder> selection) {
        return $_field("nodes", new IncidentManagementOncallRotationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder nodes(IncidentManagementOncallRotationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder nodes(Consumer<IncidentManagementOncallRotationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new IncidentManagementOncallRotationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder nodes(IncidentManagementOncallRotationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallRotationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
