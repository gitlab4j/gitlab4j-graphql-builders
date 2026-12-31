package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetDevelopmentCreateInputCgBuilder extends CgInputBuilder<WorkItemWidgetDevelopmentCreateInputCgBuilder> {

    public WorkItemWidgetDevelopmentCreateInputCgBuilder() {
        super("WorkItemWidgetDevelopmentCreateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetDevelopmentCreateInputCgBuilder $_addAllFields() {
        $_field("linkType");
        $_field("mergeRequestIds");
        return this;
    }

    /**
     * Type of link. Defaults to `RELATED`.
     */
    public WorkItemWidgetDevelopmentCreateInputCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of link. Defaults to `RELATED`.
     */
    public WorkItemWidgetDevelopmentCreateInputCgBuilder linkType(Consumer<CgInputFieldBuilder> options) {
        return $_field("linkType", options);
    }

    /**
     * Global IDs of the merge requests to link. Maximum number of IDs you can provide: 100.
     */
    public WorkItemWidgetDevelopmentCreateInputCgBuilder mergeRequestIds() {
        return $_field("mergeRequestIds");
    }

    /**
     * Global IDs of the merge requests to link. Maximum number of IDs you can provide: 100.
     */
    public WorkItemWidgetDevelopmentCreateInputCgBuilder mergeRequestIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergeRequestIds", options);
    }
}
