package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetLinkedItemsCreateInputCgBuilder extends CgInputBuilder<WorkItemWidgetLinkedItemsCreateInputCgBuilder> {

    public WorkItemWidgetLinkedItemsCreateInputCgBuilder() {
        super("WorkItemWidgetLinkedItemsCreateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetLinkedItemsCreateInputCgBuilder $_addAllFields() {
        $_field("linkType");
        $_field("workItemsIds");
        return this;
    }

    /**
     * Type of link. Defaults to `RELATED`.
     */
    public WorkItemWidgetLinkedItemsCreateInputCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of link. Defaults to `RELATED`.
     */
    public WorkItemWidgetLinkedItemsCreateInputCgBuilder linkType(Consumer<CgInputFieldBuilder> options) {
        return $_field("linkType", options);
    }

    /**
     * Global IDs of the items to link. Maximum number of IDs you can provide: 10.
     */
    public WorkItemWidgetLinkedItemsCreateInputCgBuilder workItemsIds() {
        return $_field("workItemsIds");
    }

    /**
     * Global IDs of the items to link. Maximum number of IDs you can provide: 10.
     */
    public WorkItemWidgetLinkedItemsCreateInputCgBuilder workItemsIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemsIds", options);
    }
}
