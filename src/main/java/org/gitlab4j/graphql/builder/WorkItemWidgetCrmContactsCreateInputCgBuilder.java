package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetCrmContactsCreateInputCgBuilder extends CgInputBuilder<WorkItemWidgetCrmContactsCreateInputCgBuilder> {

    public WorkItemWidgetCrmContactsCreateInputCgBuilder() {
        super("WorkItemWidgetCrmContactsCreateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetCrmContactsCreateInputCgBuilder $_addAllFields() {
        $_field("contactIds");
        return this;
    }

    /**
     * CRM contact IDs to set.
     */
    public WorkItemWidgetCrmContactsCreateInputCgBuilder contactIds() {
        return $_field("contactIds");
    }

    /**
     * CRM contact IDs to set.
     */
    public WorkItemWidgetCrmContactsCreateInputCgBuilder contactIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("contactIds", options);
    }
}
