package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents AddOn purchase for Namespace
 */
public class AddOnPurchaseCgBuilder extends CgTypeBuilder<AddOnPurchaseCgBuilder> {

    public AddOnPurchaseCgBuilder() {
        super("AddOnPurchase");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AddOnPurchaseCgBuilder $_addAllFields() {
        $_field("assignedQuantity");
        $_field("id");
        $_field("name");
        $_field("purchasedQuantity");
        return this;
    }

    /**
     * Number of seats assigned.
     */
    public AddOnPurchaseCgBuilder assignedQuantity() {
        return $_field("assignedQuantity");
    }

    /**
     * Number of seats assigned.
     */
    public AddOnPurchaseCgBuilder assignedQuantity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignedQuantity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of AddOnPurchase.
     */
    public AddOnPurchaseCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of AddOnPurchase.
     */
    public AddOnPurchaseCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of AddOn.
     */
    public AddOnPurchaseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of AddOn.
     */
    public AddOnPurchaseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of seats purchased.
     */
    public AddOnPurchaseCgBuilder purchasedQuantity() {
        return $_field("purchasedQuantity");
    }

    /**
     * Number of seats purchased.
     */
    public AddOnPurchaseCgBuilder purchasedQuantity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("purchasedQuantity", new CgFieldBuilder.WithoutArgs(), options);
    }
}
