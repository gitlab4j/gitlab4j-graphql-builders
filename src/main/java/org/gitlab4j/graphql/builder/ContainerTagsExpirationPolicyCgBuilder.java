package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A tag expiration policy using regex patterns to control which images to keep or expire.
 */
public class ContainerTagsExpirationPolicyCgBuilder extends CgTypeBuilder<ContainerTagsExpirationPolicyCgBuilder> {

    public ContainerTagsExpirationPolicyCgBuilder() {
        super("ContainerTagsExpirationPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerTagsExpirationPolicyCgBuilder $_addAllFields() {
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
     * Schedule of the container expiration policy.
     */
    public ContainerTagsExpirationPolicyCgBuilder cadence() {
        return $_field("cadence");
    }

    /**
     * Schedule of the container expiration policy.
     */
    public ContainerTagsExpirationPolicyCgBuilder cadence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cadence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the container expiration policy was created.
     */
    public ContainerTagsExpirationPolicyCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the container expiration policy was created.
     */
    public ContainerTagsExpirationPolicyCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the container expiration policy is enabled.
     */
    public ContainerTagsExpirationPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the container expiration policy is enabled.
     */
    public ContainerTagsExpirationPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags to retain.
     */
    public ContainerTagsExpirationPolicyCgBuilder keepN() {
        return $_field("keepN");
    }

    /**
     * Number of tags to retain.
     */
    public ContainerTagsExpirationPolicyCgBuilder keepN(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepN", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags with names matching the regex pattern will expire.
     */
    public ContainerTagsExpirationPolicyCgBuilder nameRegex() {
        return $_field("nameRegex");
    }

    /**
     * Tags with names matching the regex pattern will expire.
     */
    public ContainerTagsExpirationPolicyCgBuilder nameRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags with names matching the regex pattern will be preserved.
     */
    public ContainerTagsExpirationPolicyCgBuilder nameRegexKeep() {
        return $_field("nameRegexKeep");
    }

    /**
     * Tags with names matching the regex pattern will be preserved.
     */
    public ContainerTagsExpirationPolicyCgBuilder nameRegexKeep(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameRegexKeep", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Next time that the container expiration policy will get executed.
     */
    public ContainerTagsExpirationPolicyCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Next time that the container expiration policy will get executed.
     */
    public ContainerTagsExpirationPolicyCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags older than the given age will expire.
     */
    public ContainerTagsExpirationPolicyCgBuilder olderThan() {
        return $_field("olderThan");
    }

    /**
     * Tags older than the given age will expire.
     */
    public ContainerTagsExpirationPolicyCgBuilder olderThan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("olderThan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the container expiration policy was updated.
     */
    public ContainerTagsExpirationPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the container expiration policy was updated.
     */
    public ContainerTagsExpirationPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
