package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an escalation rule for an escalation policy
 */
public class EscalationRuleTypeCgBuilder extends CgTypeBuilder<EscalationRuleTypeCgBuilder> {

    public EscalationRuleTypeCgBuilder() {
        super("EscalationRuleType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EscalationRuleTypeCgBuilder $_addAllFields() {
        $_field("elapsedTimeSeconds");
        $_field("id");
        $_field("status");
        return this;
    }

    /**
     * Time in seconds before the rule is activated.
     */
    public EscalationRuleTypeCgBuilder elapsedTimeSeconds() {
        return $_field("elapsedTimeSeconds");
    }

    /**
     * Time in seconds before the rule is activated.
     */
    public EscalationRuleTypeCgBuilder elapsedTimeSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("elapsedTimeSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the escalation policy.
     */
    public EscalationRuleTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the escalation policy.
     */
    public EscalationRuleTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleTypeCgBuilder oncallSchedule(Consumer<IncidentManagementOncallScheduleCgBuilder> selection) {
        return $_field("oncallSchedule", new IncidentManagementOncallScheduleCgBuilder(), selection);
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleTypeCgBuilder oncallSchedule(IncidentManagementOncallScheduleCgBuilder selection) {
        return $_field("oncallSchedule", selection);
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleTypeCgBuilder oncallSchedule(Consumer<IncidentManagementOncallScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oncallSchedule", new IncidentManagementOncallScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleTypeCgBuilder oncallSchedule(IncidentManagementOncallScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oncallSchedule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status required to prevent the rule from activating.
     */
    public EscalationRuleTypeCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status required to prevent the rule from activating.
     */
    public EscalationRuleTypeCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to notify.
     */
    public EscalationRuleTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User to notify.
     */
    public EscalationRuleTypeCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User to notify.
     */
    public EscalationRuleTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to notify.
     */
    public EscalationRuleTypeCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
