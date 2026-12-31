package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an entry from the Cloud License history
 */
public class LicenseHistoryEntryCgBuilder extends CgTypeBuilder<LicenseHistoryEntryCgBuilder> {

    public LicenseHistoryEntryCgBuilder() {
        super("LicenseHistoryEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LicenseHistoryEntryCgBuilder $_addAllFields() {
        $_field("activatedAt");
        $_field("blockChangesAt");
        $_field("company");
        $_field("createdAt");
        $_field("email");
        $_field("expiresAt");
        $_field("id");
        $_field("name");
        $_field("plan");
        $_field("startsAt");
        $_field("type");
        $_field("usersInLicenseCount");
        return this;
    }

    /**
     * Date when the license was activated.
     */
    public LicenseHistoryEntryCgBuilder activatedAt() {
        return $_field("activatedAt");
    }

    /**
     * Date when the license was activated.
     */
    public LicenseHistoryEntryCgBuilder activatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when licensed features will be blocked.
     */
    public LicenseHistoryEntryCgBuilder blockChangesAt() {
        return $_field("blockChangesAt");
    }

    /**
     * Date when licensed features will be blocked.
     */
    public LicenseHistoryEntryCgBuilder blockChangesAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockChangesAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Company of the licensee.
     */
    public LicenseHistoryEntryCgBuilder company() {
        return $_field("company");
    }

    /**
     * Company of the licensee.
     */
    public LicenseHistoryEntryCgBuilder company(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("company", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license was added.
     */
    public LicenseHistoryEntryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date when the license was added.
     */
    public LicenseHistoryEntryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email of the licensee.
     */
    public LicenseHistoryEntryCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email of the licensee.
     */
    public LicenseHistoryEntryCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license expires.
     */
    public LicenseHistoryEntryCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date when the license expires.
     */
    public LicenseHistoryEntryCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the license extracted from the license data.
     */
    public LicenseHistoryEntryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the license extracted from the license data.
     */
    public LicenseHistoryEntryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the licensee.
     */
    public LicenseHistoryEntryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the licensee.
     */
    public LicenseHistoryEntryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the subscription plan.
     */
    public LicenseHistoryEntryCgBuilder plan() {
        return $_field("plan");
    }

    /**
     * Name of the subscription plan.
     */
    public LicenseHistoryEntryCgBuilder plan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license started.
     */
    public LicenseHistoryEntryCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Date when the license started.
     */
    public LicenseHistoryEntryCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the license.
     */
    public LicenseHistoryEntryCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the license.
     */
    public LicenseHistoryEntryCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of paid users in the license.
     */
    public LicenseHistoryEntryCgBuilder usersInLicenseCount() {
        return $_field("usersInLicenseCount");
    }

    /**
     * Number of paid users in the license.
     */
    public LicenseHistoryEntryCgBuilder usersInLicenseCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersInLicenseCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
