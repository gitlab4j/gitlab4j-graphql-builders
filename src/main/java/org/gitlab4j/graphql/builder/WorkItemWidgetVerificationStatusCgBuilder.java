package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a verification status widget
 */
public class WorkItemWidgetVerificationStatusCgBuilder extends CgTypeBuilder<WorkItemWidgetVerificationStatusCgBuilder> {

    public WorkItemWidgetVerificationStatusCgBuilder() {
        super("WorkItemWidgetVerificationStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetVerificationStatusCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetVerificationStatusCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetVerificationStatusCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification status of the work item. Introduced in GitLab 15.5: Status: Experiment.
     */
    public WorkItemWidgetVerificationStatusCgBuilder verificationStatus() {
        return $_field("verificationStatus");
    }

    /**
     * Verification status of the work item. Introduced in GitLab 15.5: Status: Experiment.
     */
    public WorkItemWidgetVerificationStatusCgBuilder verificationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}
