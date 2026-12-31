package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment environment driver binding.
 */
public class CdEnvironmentDriverBindingCgBuilder extends CgTypeBuilder<CdEnvironmentDriverBindingCgBuilder> {

    public CdEnvironmentDriverBindingCgBuilder() {
        super("CdEnvironmentDriverBinding");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdEnvironmentDriverBindingCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("driverRef");
        $_field("id");
        $_field("updatedAt");
        $_field("version");
        return this;
    }

    /**
     * Timestamp of when the environment driver binding was created.
     */
    public CdEnvironmentDriverBindingCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the environment driver binding was created.
     */
    public CdEnvironmentDriverBindingCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration of the environment driver binding, defined by the driver's own schema. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentDriverBindingCgBuilder driverConfig() {
        return $_field("driverConfig");
    }

    /**
     * Configuration of the environment driver binding, defined by the driver's own schema. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentDriverBindingCgBuilder driverConfig(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("driverConfig", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference of the driver.
     */
    public CdEnvironmentDriverBindingCgBuilder driverRef() {
        return $_field("driverRef");
    }

    /**
     * Reference of the driver.
     */
    public CdEnvironmentDriverBindingCgBuilder driverRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("driverRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the driver binding belongs to.
     */
    public CdEnvironmentDriverBindingCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Environment the driver binding belongs to.
     */
    public CdEnvironmentDriverBindingCgBuilder environment(CdEnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment the driver binding belongs to.
     */
    public CdEnvironmentDriverBindingCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the driver binding belongs to.
     */
    public CdEnvironmentDriverBindingCgBuilder environment(CdEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the environment driver binding.
     */
    public CdEnvironmentDriverBindingCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the environment driver binding.
     */
    public CdEnvironmentDriverBindingCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the environment driver binding was last updated.
     */
    public CdEnvironmentDriverBindingCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the environment driver binding was last updated.
     */
    public CdEnvironmentDriverBindingCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the environment driver binding.
     */
    public CdEnvironmentDriverBindingCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the environment driver binding.
     */
    public CdEnvironmentDriverBindingCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
