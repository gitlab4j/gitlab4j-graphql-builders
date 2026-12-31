package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents Depth limit reached for the allowed work item type.
 */
public class WorkItemTypeDepthLimitReachedByTypeCgBuilder extends CgTypeBuilder<WorkItemTypeDepthLimitReachedByTypeCgBuilder> {

    public WorkItemTypeDepthLimitReachedByTypeCgBuilder() {
        super("WorkItemTypeDepthLimitReachedByType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder $_addAllFields() {
        $_field("depthLimitReached");
        return this;
    }

    /**
     * Indicates if maximum allowed depth has been reached for the descendant type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder depthLimitReached() {
        return $_field("depthLimitReached");
    }

    /**
     * Indicates if maximum allowed depth has been reached for the descendant type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder depthLimitReached(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("depthLimitReached", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item type.
     */
    public WorkItemTypeDepthLimitReachedByTypeCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
