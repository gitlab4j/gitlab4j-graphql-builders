package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a project-level security scanner exclusion
 */
public class ProjectSecurityExclusionCgBuilder extends CgTypeBuilder<ProjectSecurityExclusionCgBuilder> {

    public ProjectSecurityExclusionCgBuilder() {
        super("ProjectSecurityExclusion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecurityExclusionCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("scanner");
        $_field("type");
        $_field("updatedAt");
        $_field("value");
        return this;
    }

    /**
     * Whether the exclusion is active.
     */
    public ProjectSecurityExclusionCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the exclusion is active.
     */
    public ProjectSecurityExclusionCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the exclusion was created.
     */
    public ProjectSecurityExclusionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the exclusion was created.
     */
    public ProjectSecurityExclusionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional description for the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Optional description for the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security scanner the exclusion will be used for.
     */
    public ProjectSecurityExclusionCgBuilder scanner() {
        return $_field("scanner");
    }

    /**
     * Security scanner the exclusion will be used for.
     */
    public ProjectSecurityExclusionCgBuilder scanner(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanner", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the exclusion was updated.
     */
    public ProjectSecurityExclusionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the exclusion was updated.
     */
    public ProjectSecurityExclusionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the exclusion.
     */
    public ProjectSecurityExclusionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
