package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents email participants widget
 */
public class WorkItemWidgetEmailParticipantsCgBuilder extends CgTypeBuilder<WorkItemWidgetEmailParticipantsCgBuilder> {

    public WorkItemWidgetEmailParticipantsCgBuilder() {
        super("WorkItemWidgetEmailParticipants");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Collection of email participants associated with the work item.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder emailParticipants(Consumer<EmailParticipantTypeConnectionCgBuilder> selection) {
        return $_field("emailParticipants", new EmailParticipantTypeConnectionCgBuilder(), selection);
    }

    /**
     * Collection of email participants associated with the work item.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder emailParticipants(EmailParticipantTypeConnectionCgBuilder selection) {
        return $_field("emailParticipants", selection);
    }

    /**
     * Collection of email participants associated with the work item.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder emailParticipants(Consumer<EmailParticipantTypeConnectionCgBuilder> selection, Consumer<EmailParticipantsArgs> options) {
        return $_field("emailParticipants", new EmailParticipantTypeConnectionCgBuilder(), selection, new EmailParticipantsArgs(), options);
    }

    /**
     * Collection of email participants associated with the work item.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder emailParticipants(EmailParticipantTypeConnectionCgBuilder selection, Consumer<EmailParticipantsArgs> options) {
        return $_field("emailParticipants", selection, new EmailParticipantsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEmailParticipantsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>emailParticipants</code>. The required ones are always parameters of the method.
     */
    public static class EmailParticipantsArgs extends CgFieldBuilder<EmailParticipantsArgs> {

        public EmailParticipantsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EmailParticipantsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EmailParticipantsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EmailParticipantsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EmailParticipantsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EmailParticipantsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EmailParticipantsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EmailParticipantsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EmailParticipantsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
