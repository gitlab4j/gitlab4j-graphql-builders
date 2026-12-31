package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents CRM contacts widget
 */
public class WorkItemWidgetCrmContactsCgBuilder extends CgTypeBuilder<WorkItemWidgetCrmContactsCgBuilder> {

    public WorkItemWidgetCrmContactsCgBuilder() {
        super("WorkItemWidgetCrmContacts");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetCrmContactsCgBuilder $_addAllFields() {
        $_field("contactsAvailable");
        $_field("type");
        return this;
    }

    /**
     * Collection of CRM contacts associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection) {
        return $_field("contacts", new CustomerRelationsContactConnectionCgBuilder(), selection);
    }

    /**
     * Collection of CRM contacts associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contacts(CustomerRelationsContactConnectionCgBuilder selection) {
        return $_field("contacts", selection);
    }

    /**
     * Collection of CRM contacts associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection, Consumer<ContactsArgs> options) {
        return $_field("contacts", new CustomerRelationsContactConnectionCgBuilder(), selection, new ContactsArgs(), options);
    }

    /**
     * Collection of CRM contacts associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contacts(CustomerRelationsContactConnectionCgBuilder selection, Consumer<ContactsArgs> options) {
        return $_field("contacts", selection, new ContactsArgs(), options);
    }

    /**
     * Indicates whether contacts are available to be associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contactsAvailable() {
        return $_field("contactsAvailable");
    }

    /**
     * Indicates whether contacts are available to be associated with the work item.
     */
    public WorkItemWidgetCrmContactsCgBuilder contactsAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contactsAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCrmContactsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCrmContactsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>contacts</code>. The required ones are always parameters of the method.
     */
    public static class ContactsArgs extends CgFieldBuilder<ContactsArgs> {

        public ContactsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContactsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContactsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContactsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContactsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContactsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContactsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContactsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContactsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
