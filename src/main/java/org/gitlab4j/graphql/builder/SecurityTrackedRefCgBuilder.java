package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a ref (branch or tag) tracked for security vulnerabilities
 */
public class SecurityTrackedRefCgBuilder extends CgTypeBuilder<SecurityTrackedRefCgBuilder> {

    public SecurityTrackedRefCgBuilder() {
        super("SecurityTrackedRef");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityTrackedRefCgBuilder $_addAllFields() {
        $_field("id");
        $_field("isDefault");
        $_field("isProtected");
        $_field("name");
        $_field("refType");
        $_field("state");
        $_field("trackedAt");
        $_field("vulnerabilitiesCount");
        return this;
    }

    /**
     * Latest commit on the ref.
     */
    public SecurityTrackedRefCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Latest commit on the ref.
     */
    public SecurityTrackedRefCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Latest commit on the ref.
     */
    public SecurityTrackedRefCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest commit on the ref.
     */
    public SecurityTrackedRefCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the tracked ref.
     */
    public SecurityTrackedRefCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the tracked ref.
     */
    public SecurityTrackedRefCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the ref is the default branch.
     */
    public SecurityTrackedRefCgBuilder isDefault() {
        return $_field("isDefault");
    }

    /**
     * Whether the ref is the default branch.
     */
    public SecurityTrackedRefCgBuilder isDefault(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isDefault", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the ref is protected.
     */
    public SecurityTrackedRefCgBuilder isProtected() {
        return $_field("isProtected");
    }

    /**
     * Whether the ref is protected.
     */
    public SecurityTrackedRefCgBuilder isProtected(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isProtected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the ref (branch or tag name).
     */
    public SecurityTrackedRefCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the ref (branch or tag name).
     */
    public SecurityTrackedRefCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the ref being tracked.
     */
    public SecurityTrackedRefCgBuilder refType() {
        return $_field("refType");
    }

    /**
     * Type of the ref being tracked.
     */
    public SecurityTrackedRefCgBuilder refType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current tracking state of the ref.
     */
    public SecurityTrackedRefCgBuilder state() {
        return $_field("state");
    }

    /**
     * Current tracking state of the ref.
     */
    public SecurityTrackedRefCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When tracking was enabled for the ref.
     */
    public SecurityTrackedRefCgBuilder trackedAt() {
        return $_field("trackedAt");
    }

    /**
     * When tracking was enabled for the ref.
     */
    public SecurityTrackedRefCgBuilder trackedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trackedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of open vulnerabilities on the ref.
     */
    public SecurityTrackedRefCgBuilder vulnerabilitiesCount() {
        return $_field("vulnerabilitiesCount");
    }

    /**
     * Count of open vulnerabilities on the ref.
     */
    public SecurityTrackedRefCgBuilder vulnerabilitiesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilitiesCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
