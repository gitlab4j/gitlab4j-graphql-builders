package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a subscription plan.
 */
public class NamespacePlanCgBuilder extends CgTypeBuilder<NamespacePlanCgBuilder> {

    public NamespacePlanCgBuilder() {
        super("NamespacePlan");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespacePlanCgBuilder $_addAllFields() {
        $_field("isPaid");
        $_field("name");
        $_field("title");
        return this;
    }

    /**
     * True if plan is paid.
     */
    public NamespacePlanCgBuilder isPaid() {
        return $_field("isPaid");
    }

    /**
     * True if plan is paid.
     */
    public NamespacePlanCgBuilder isPaid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isPaid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the plan.
     */
    public NamespacePlanCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the plan.
     */
    public NamespacePlanCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the plan.
     */
    public NamespacePlanCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the plan.
     */
    public NamespacePlanCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
