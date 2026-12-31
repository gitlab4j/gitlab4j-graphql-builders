package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for IncidentManagementOncallShift.
 */
public class IncidentManagementOncallShiftConnectionCgBuilder extends CgTypeBuilder<IncidentManagementOncallShiftConnectionCgBuilder> {

    public IncidentManagementOncallShiftConnectionCgBuilder() {
        super("IncidentManagementOncallShiftConnection");
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder edges(Consumer<IncidentManagementOncallShiftEdgeCgBuilder> selection) {
        return $_field("edges", new IncidentManagementOncallShiftEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder edges(IncidentManagementOncallShiftEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder edges(Consumer<IncidentManagementOncallShiftEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new IncidentManagementOncallShiftEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder edges(IncidentManagementOncallShiftEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder nodes(Consumer<IncidentManagementOncallShiftCgBuilder> selection) {
        return $_field("nodes", new IncidentManagementOncallShiftCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder nodes(IncidentManagementOncallShiftCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder nodes(Consumer<IncidentManagementOncallShiftCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new IncidentManagementOncallShiftCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder nodes(IncidentManagementOncallShiftCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallShiftConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
