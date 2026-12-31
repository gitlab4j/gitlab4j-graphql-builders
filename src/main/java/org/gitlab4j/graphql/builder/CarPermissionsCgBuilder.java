package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check user's permission for the car.
 */
public class CarPermissionsCgBuilder extends CgTypeBuilder<CarPermissionsCgBuilder> {

    public CarPermissionsCgBuilder() {
        super("CarPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CarPermissionsCgBuilder $_addAllFields() {
        $_field("deleteMergeTrainCar");
        return this;
    }

    /**
     * If `true`, the user can perform `delete_merge_train_car` on this resource
     */
    public CarPermissionsCgBuilder deleteMergeTrainCar() {
        return $_field("deleteMergeTrainCar");
    }

    /**
     * If `true`, the user can perform `delete_merge_train_car` on this resource
     */
    public CarPermissionsCgBuilder deleteMergeTrainCar(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteMergeTrainCar", new CgFieldBuilder.WithoutArgs(), options);
    }
}
