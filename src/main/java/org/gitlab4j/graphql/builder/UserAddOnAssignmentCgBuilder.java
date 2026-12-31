package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An assignment of an AddOnPurchase to a User.
 */
public class UserAddOnAssignmentCgBuilder extends CgTypeBuilder<UserAddOnAssignmentCgBuilder> {

    public UserAddOnAssignmentCgBuilder() {
        super("UserAddOnAssignment");
    }

    /**
     * Add-on purchase the user is assigned to.
     */
    public UserAddOnAssignmentCgBuilder addOnPurchase(Consumer<AddOnPurchaseCgBuilder> selection) {
        return $_field("addOnPurchase", new AddOnPurchaseCgBuilder(), selection);
    }

    /**
     * Add-on purchase the user is assigned to.
     */
    public UserAddOnAssignmentCgBuilder addOnPurchase(AddOnPurchaseCgBuilder selection) {
        return $_field("addOnPurchase", selection);
    }

    /**
     * Add-on purchase the user is assigned to.
     */
    public UserAddOnAssignmentCgBuilder addOnPurchase(Consumer<AddOnPurchaseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("addOnPurchase", new AddOnPurchaseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Add-on purchase the user is assigned to.
     */
    public UserAddOnAssignmentCgBuilder addOnPurchase(AddOnPurchaseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("addOnPurchase", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
