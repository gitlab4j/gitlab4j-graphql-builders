package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an escalation policy
 */
public class EscalationPolicyTypeCgBuilder extends CgTypeBuilder<EscalationPolicyTypeCgBuilder> {

    public EscalationPolicyTypeCgBuilder() {
        super("EscalationPolicyType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EscalationPolicyTypeCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Description of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Steps of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder rules(Consumer<EscalationRuleTypeCgBuilder> selection) {
        return $_field("rules", new EscalationRuleTypeCgBuilder(), selection);
    }

    /**
     * Steps of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder rules(EscalationRuleTypeCgBuilder selection) {
        return $_field("rules", selection);
    }

    /**
     * Steps of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder rules(Consumer<EscalationRuleTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new EscalationRuleTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Steps of the escalation policy.
     */
    public EscalationPolicyTypeCgBuilder rules(EscalationRuleTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
