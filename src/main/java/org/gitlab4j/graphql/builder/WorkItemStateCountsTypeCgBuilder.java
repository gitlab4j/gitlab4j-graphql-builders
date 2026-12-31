package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents total number of work items for the represented states
 */
public class WorkItemStateCountsTypeCgBuilder extends CgTypeBuilder<WorkItemStateCountsTypeCgBuilder> {

    public WorkItemStateCountsTypeCgBuilder() {
        super("WorkItemStateCountsType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemStateCountsTypeCgBuilder $_addAllFields() {
        $_field("all");
        $_field("closed");
        $_field("opened");
        return this;
    }

    /**
     * Number of work items for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder all() {
        return $_field("all");
    }

    /**
     * Number of work items for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of work items with state CLOSED for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder closed() {
        return $_field("closed");
    }

    /**
     * Number of work items with state CLOSED for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder closed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of work items with state OPENED for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder opened() {
        return $_field("opened");
    }

    /**
     * Number of work items with state OPENED for the project or group.
     */
    public WorkItemStateCountsTypeCgBuilder opened(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("opened", new CgFieldBuilder.WithoutArgs(), options);
    }
}
