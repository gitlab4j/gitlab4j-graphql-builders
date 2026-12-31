package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemSavedViewFilterWarningTypeCgBuilder extends CgTypeBuilder<WorkItemSavedViewFilterWarningTypeCgBuilder> {

    public WorkItemSavedViewFilterWarningTypeCgBuilder() {
        super("WorkItemSavedViewFilterWarningType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemSavedViewFilterWarningTypeCgBuilder $_addAllFields() {
        $_field("field");
        $_field("message");
        return this;
    }

    /**
     * Name of the field associated with the warning.
     */
    public WorkItemSavedViewFilterWarningTypeCgBuilder field() {
        return $_field("field");
    }

    /**
     * Name of the field associated with the warning.
     */
    public WorkItemSavedViewFilterWarningTypeCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message associated with the warning.
     */
    public WorkItemSavedViewFilterWarningTypeCgBuilder message() {
        return $_field("message");
    }

    /**
     * Message associated with the warning.
     */
    public WorkItemSavedViewFilterWarningTypeCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }
}
