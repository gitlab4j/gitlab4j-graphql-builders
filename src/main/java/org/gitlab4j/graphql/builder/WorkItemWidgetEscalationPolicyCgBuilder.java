package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the escalation policy widget
 */
public class WorkItemWidgetEscalationPolicyCgBuilder extends CgTypeBuilder<WorkItemWidgetEscalationPolicyCgBuilder> {

    public WorkItemWidgetEscalationPolicyCgBuilder() {
        super("WorkItemWidgetEscalationPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Escalation policy of the work item.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * Escalation policy of the work item.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection) {
        return $_field("escalationPolicy", selection);
    }

    /**
     * Escalation policy of the work item.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy of the work item.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEscalationPolicyCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
