package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for a continuous deployment environment driver binding.
 */
public class CdEnvironmentDriverBindingInputCgBuilder extends CgInputBuilder<CdEnvironmentDriverBindingInputCgBuilder> {

    public CdEnvironmentDriverBindingInputCgBuilder() {
        super("CdEnvironmentDriverBindingInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CdEnvironmentDriverBindingInputCgBuilder $_addAllFields() {
        $_field("driverRef");
        $_field("driverConfig");
        return this;
    }

    /**
     * Reference of the driver.
     */
    public CdEnvironmentDriverBindingInputCgBuilder driverRef() {
        return $_field("driverRef");
    }

    /**
     * Reference of the driver.
     */
    public CdEnvironmentDriverBindingInputCgBuilder driverRef(Consumer<CgInputFieldBuilder> options) {
        return $_field("driverRef", options);
    }

    /**
     * Configuration of the environment driver binding, defined by the driver's own schema.
     */
    public CdEnvironmentDriverBindingInputCgBuilder driverConfig() {
        return $_field("driverConfig");
    }

    /**
     * Configuration of the environment driver binding, defined by the driver's own schema.
     */
    public CdEnvironmentDriverBindingInputCgBuilder driverConfig(Consumer<CgInputFieldBuilder> options) {
        return $_field("driverConfig", options);
    }
}
