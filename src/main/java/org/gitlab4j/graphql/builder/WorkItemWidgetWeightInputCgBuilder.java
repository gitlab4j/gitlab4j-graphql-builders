package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetWeightInputCgBuilder extends CgInputBuilder<WorkItemWidgetWeightInputCgBuilder> {

    public WorkItemWidgetWeightInputCgBuilder() {
        super("WorkItemWidgetWeightInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetWeightInputCgBuilder $_addAllFields() {
        $_field("weight");
        return this;
    }

    /**
     * Weight of the work item.
     */
    public WorkItemWidgetWeightInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight of the work item.
     */
    public WorkItemWidgetWeightInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }
}
