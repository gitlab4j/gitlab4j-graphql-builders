package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectSecurityTrainingCgBuilder extends CgTypeBuilder<ProjectSecurityTrainingCgBuilder> {

    public ProjectSecurityTrainingCgBuilder() {
        super("ProjectSecurityTraining");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecurityTrainingCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("isEnabled");
        $_field("isPrimary");
        $_field("logoUrl");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Description of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents whether the provider is enabled or not.
     */
    public ProjectSecurityTrainingCgBuilder isEnabled() {
        return $_field("isEnabled");
    }

    /**
     * Represents whether the provider is enabled or not.
     */
    public ProjectSecurityTrainingCgBuilder isEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents whether the provider is set as primary or not.
     */
    public ProjectSecurityTrainingCgBuilder isPrimary() {
        return $_field("isPrimary");
    }

    /**
     * Represents whether the provider is set as primary or not.
     */
    public ProjectSecurityTrainingCgBuilder isPrimary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isPrimary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Logo URL of the provider.
     */
    public ProjectSecurityTrainingCgBuilder logoUrl() {
        return $_field("logoUrl");
    }

    /**
     * Logo URL of the provider.
     */
    public ProjectSecurityTrainingCgBuilder logoUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logoUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the training provider.
     */
    public ProjectSecurityTrainingCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the provider.
     */
    public ProjectSecurityTrainingCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the provider.
     */
    public ProjectSecurityTrainingCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
