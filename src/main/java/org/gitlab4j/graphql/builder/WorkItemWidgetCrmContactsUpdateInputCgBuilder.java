package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetCrmContactsUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetCrmContactsUpdateInputCgBuilder> {

    public WorkItemWidgetCrmContactsUpdateInputCgBuilder() {
        super("WorkItemWidgetCrmContactsUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetCrmContactsUpdateInputCgBuilder $_addAllFields() {
        $_field("contactIds");
        $_field("operationMode");
        return this;
    }

    /**
     * CRM contact IDs to set. Replaces existing contacts by default.
     */
    public WorkItemWidgetCrmContactsUpdateInputCgBuilder contactIds() {
        return $_field("contactIds");
    }

    /**
     * CRM contact IDs to set. Replaces existing contacts by default.
     */
    public WorkItemWidgetCrmContactsUpdateInputCgBuilder contactIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("contactIds", options);
    }

    /**
     * Set the operation mode.
     */
    public WorkItemWidgetCrmContactsUpdateInputCgBuilder operationMode() {
        return $_field("operationMode");
    }

    /**
     * Set the operation mode.
     */
    public WorkItemWidgetCrmContactsUpdateInputCgBuilder operationMode(Consumer<CgInputFieldBuilder> options) {
        return $_field("operationMode", options);
    }
}
