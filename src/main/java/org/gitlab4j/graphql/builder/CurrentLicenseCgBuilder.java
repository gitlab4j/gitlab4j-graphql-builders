package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the current license
 */
public class CurrentLicenseCgBuilder extends CgTypeBuilder<CurrentLicenseCgBuilder> {

    public CurrentLicenseCgBuilder() {
        super("CurrentLicense");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CurrentLicenseCgBuilder $_addAllFields() {
        $_field("activatedAt");
        $_field("billableUsersCount");
        $_field("blockChangesAt");
        $_field("company");
        $_field("createdAt");
        $_field("email");
        $_field("expiresAt");
        $_field("hasGitlabCreditsAddOn");
        $_field("id");
        $_field("lastSync");
        $_field("maximumUserCount");
        $_field("name");
        $_field("plan");
        $_field("startsAt");
        $_field("subscriptionName");
        $_field("trial");
        $_field("type");
        $_field("usersInLicenseCount");
        $_field("usersOverLicenseCount");
        return this;
    }

    /**
     * Date when the license was activated.
     */
    public CurrentLicenseCgBuilder activatedAt() {
        return $_field("activatedAt");
    }

    /**
     * Date when the license was activated.
     */
    public CurrentLicenseCgBuilder activatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of billable users on the system.
     */
    public CurrentLicenseCgBuilder billableUsersCount() {
        return $_field("billableUsersCount");
    }

    /**
     * Number of billable users on the system.
     */
    public CurrentLicenseCgBuilder billableUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billableUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when licensed features will be blocked.
     */
    public CurrentLicenseCgBuilder blockChangesAt() {
        return $_field("blockChangesAt");
    }

    /**
     * Date when licensed features will be blocked.
     */
    public CurrentLicenseCgBuilder blockChangesAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockChangesAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Company of the licensee.
     */
    public CurrentLicenseCgBuilder company() {
        return $_field("company");
    }

    /**
     * Company of the licensee.
     */
    public CurrentLicenseCgBuilder company(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("company", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license was added.
     */
    public CurrentLicenseCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date when the license was added.
     */
    public CurrentLicenseCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email of the licensee.
     */
    public CurrentLicenseCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email of the licensee.
     */
    public CurrentLicenseCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license expires.
     */
    public CurrentLicenseCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date when the license expires.
     */
    public CurrentLicenseCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the license has an active GitLab Credits add-on.
     */
    public CurrentLicenseCgBuilder hasGitlabCreditsAddOn() {
        return $_field("hasGitlabCreditsAddOn");
    }

    /**
     * Whether the license has an active GitLab Credits add-on.
     */
    public CurrentLicenseCgBuilder hasGitlabCreditsAddOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasGitlabCreditsAddOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the license extracted from the license data.
     */
    public CurrentLicenseCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the license extracted from the license data.
     */
    public CurrentLicenseCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license was last synced.
     */
    public CurrentLicenseCgBuilder lastSync() {
        return $_field("lastSync");
    }

    /**
     * Date when the license was last synced.
     */
    public CurrentLicenseCgBuilder lastSync(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSync", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Highest number of billable users on the system during the term of the current license.
     */
    public CurrentLicenseCgBuilder maximumUserCount() {
        return $_field("maximumUserCount");
    }

    /**
     * Highest number of billable users on the system during the term of the current license.
     */
    public CurrentLicenseCgBuilder maximumUserCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maximumUserCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the licensee.
     */
    public CurrentLicenseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the licensee.
     */
    public CurrentLicenseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the subscription plan.
     */
    public CurrentLicenseCgBuilder plan() {
        return $_field("plan");
    }

    /**
     * Name of the subscription plan.
     */
    public CurrentLicenseCgBuilder plan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the license started.
     */
    public CurrentLicenseCgBuilder startsAt() {
        return $_field("startsAt");
    }

    /**
     * Date when the license started.
     */
    public CurrentLicenseCgBuilder startsAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startsAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the subscription in the Customers Portal.
     */
    public CurrentLicenseCgBuilder subscriptionName() {
        return $_field("subscriptionName");
    }

    /**
     * Name of the subscription in the Customers Portal.
     */
    public CurrentLicenseCgBuilder subscriptionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscriptionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the license is a trial.
     */
    public CurrentLicenseCgBuilder trial() {
        return $_field("trial");
    }

    /**
     * Indicates if the license is a trial.
     */
    public CurrentLicenseCgBuilder trial(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trial", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the license.
     */
    public CurrentLicenseCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the license.
     */
    public CurrentLicenseCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of paid users in the license.
     */
    public CurrentLicenseCgBuilder usersInLicenseCount() {
        return $_field("usersInLicenseCount");
    }

    /**
     * Number of paid users in the license.
     */
    public CurrentLicenseCgBuilder usersInLicenseCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersInLicenseCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users over the paid users in the license.
     */
    public CurrentLicenseCgBuilder usersOverLicenseCount() {
        return $_field("usersOverLicenseCount");
    }

    /**
     * Number of users over the paid users in the license.
     */
    public CurrentLicenseCgBuilder usersOverLicenseCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersOverLicenseCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
