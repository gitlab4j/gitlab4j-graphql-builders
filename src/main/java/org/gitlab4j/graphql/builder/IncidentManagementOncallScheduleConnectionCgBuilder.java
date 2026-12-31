package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for IncidentManagementOncallSchedule.
 */
public class IncidentManagementOncallScheduleConnectionCgBuilder extends CgTypeBuilder<IncidentManagementOncallScheduleConnectionCgBuilder> {

    public IncidentManagementOncallScheduleConnectionCgBuilder() {
        super("IncidentManagementOncallScheduleConnection");
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder edges(Consumer<IncidentManagementOncallScheduleEdgeCgBuilder> selection) {
        return $_field("edges", new IncidentManagementOncallScheduleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder edges(IncidentManagementOncallScheduleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder edges(Consumer<IncidentManagementOncallScheduleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new IncidentManagementOncallScheduleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder edges(IncidentManagementOncallScheduleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder nodes(Consumer<IncidentManagementOncallScheduleCgBuilder> selection) {
        return $_field("nodes", new IncidentManagementOncallScheduleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder nodes(IncidentManagementOncallScheduleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder nodes(Consumer<IncidentManagementOncallScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new IncidentManagementOncallScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder nodes(IncidentManagementOncallScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IncidentManagementOncallScheduleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
