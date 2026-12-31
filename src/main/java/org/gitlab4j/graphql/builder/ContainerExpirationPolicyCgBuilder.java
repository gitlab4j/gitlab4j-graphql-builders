package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A tag expiration policy designed to keep only the images that matter most
 */
public class ContainerExpirationPolicyCgBuilder extends CgTypeBuilder<ContainerExpirationPolicyCgBuilder> {

    public ContainerExpirationPolicyCgBuilder() {
        super("ContainerExpirationPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerExpirationPolicyCgBuilder $_addAllFields() {
        $_field("cadence");
        $_field("createdAt");
        $_field("enabled");
        $_field("keepN");
        $_field("nameRegex");
        $_field("nameRegexKeep");
        $_field("nextRunAt");
        $_field("olderThan");
        $_field("updatedAt");
        return this;
    }

    /**
     * This container expiration policy schedule.
     */
    public ContainerExpirationPolicyCgBuilder cadence() {
        return $_field("cadence");
    }

    /**
     * This container expiration policy schedule.
     */
    public ContainerExpirationPolicyCgBuilder cadence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cadence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the container expiration policy was created.
     */
    public ContainerExpirationPolicyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the container expiration policy was created.
     */
    public ContainerExpirationPolicyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the container expiration policy is enabled.
     */
    public ContainerExpirationPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the container expiration policy is enabled.
     */
    public ContainerExpirationPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags to retain.
     */
    public ContainerExpirationPolicyCgBuilder keepN() {
        return $_field("keepN");
    }

    /**
     * Number of tags to retain.
     */
    public ContainerExpirationPolicyCgBuilder keepN(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepN", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags with names matching the regex pattern will expire.
     */
    public ContainerExpirationPolicyCgBuilder nameRegex() {
        return $_field("nameRegex");
    }

    /**
     * Tags with names matching the regex pattern will expire.
     */
    public ContainerExpirationPolicyCgBuilder nameRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags with names matching the regex pattern will be preserved.
     */
    public ContainerExpirationPolicyCgBuilder nameRegexKeep() {
        return $_field("nameRegexKeep");
    }

    /**
     * Tags with names matching the regex pattern will be preserved.
     */
    public ContainerExpirationPolicyCgBuilder nameRegexKeep(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameRegexKeep", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Next time that the container expiration policy will get executed.
     */
    public ContainerExpirationPolicyCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Next time that the container expiration policy will get executed.
     */
    public ContainerExpirationPolicyCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags older than the given age will expire.
     */
    public ContainerExpirationPolicyCgBuilder olderThan() {
        return $_field("olderThan");
    }

    /**
     * Tags older than the given age will expire.
     */
    public ContainerExpirationPolicyCgBuilder olderThan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("olderThan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the container expiration policy was updated.
     */
    public ContainerExpirationPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the container expiration policy was updated.
     */
    public ContainerExpirationPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
