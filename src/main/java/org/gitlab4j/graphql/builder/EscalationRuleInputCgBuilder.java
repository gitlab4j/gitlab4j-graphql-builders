package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents an escalation rule
 */
public class EscalationRuleInputCgBuilder extends CgInputBuilder<EscalationRuleInputCgBuilder> {

    public EscalationRuleInputCgBuilder() {
        super("EscalationRuleInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public EscalationRuleInputCgBuilder $_addAllFields() {
        $_field("oncallScheduleIid");
        $_field("username");
        $_field("elapsedTimeSeconds");
        $_field("status");
        return this;
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleInputCgBuilder oncallScheduleIid() {
        return $_field("oncallScheduleIid");
    }

    /**
     * On-call schedule to notify.
     */
    public EscalationRuleInputCgBuilder oncallScheduleIid(Consumer<CgInputFieldBuilder> options) {
        return $_field("oncallScheduleIid", options);
    }

    /**
     * Username of the user to notify.
     */
    public EscalationRuleInputCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user to notify.
     */
    public EscalationRuleInputCgBuilder username(Consumer<CgInputFieldBuilder> options) {
        return $_field("username", options);
    }

    /**
     * Time in seconds before the rule is activated.
     */
    public EscalationRuleInputCgBuilder elapsedTimeSeconds() {
        return $_field("elapsedTimeSeconds");
    }

    /**
     * Time in seconds before the rule is activated.
     */
    public EscalationRuleInputCgBuilder elapsedTimeSeconds(Consumer<CgInputFieldBuilder> options) {
        return $_field("elapsedTimeSeconds", options);
    }

    /**
     * Status required to prevent the rule from activating.
     */
    public EscalationRuleInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status required to prevent the rule from activating.
     */
    public EscalationRuleInputCgBuilder status(Consumer<CgInputFieldBuilder> options) {
        return $_field("status", options);
    }
}
