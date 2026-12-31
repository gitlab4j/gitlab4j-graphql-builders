package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents work item counts for the work item type
 */
public class WorkItemTypeCountsByStateCgBuilder extends CgTypeBuilder<WorkItemTypeCountsByStateCgBuilder> {

    public WorkItemTypeCountsByStateCgBuilder() {
        super("WorkItemTypeCountsByState");
    }

    /**
     * Total number of work items for the represented states.
     */
    public WorkItemTypeCountsByStateCgBuilder countsByState(Consumer<WorkItemStateCountsTypeCgBuilder> selection) {
        return $_field("countsByState", new WorkItemStateCountsTypeCgBuilder(), selection);
    }

    /**
     * Total number of work items for the represented states.
     */
    public WorkItemTypeCountsByStateCgBuilder countsByState(WorkItemStateCountsTypeCgBuilder selection) {
        return $_field("countsByState", selection);
    }

    /**
     * Total number of work items for the represented states.
     */
    public WorkItemTypeCountsByStateCgBuilder countsByState(Consumer<WorkItemStateCountsTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countsByState", new WorkItemStateCountsTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of work items for the represented states.
     */
    public WorkItemTypeCountsByStateCgBuilder countsByState(WorkItemStateCountsTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("countsByState", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeCountsByStateCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeCountsByStateCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeCountsByStateCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeCountsByStateCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
