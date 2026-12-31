package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Rotation configuration and status for a secret.
 */
public class SecretRotationInfoCgBuilder extends CgTypeBuilder<SecretRotationInfoCgBuilder> {

    public SecretRotationInfoCgBuilder() {
        super("SecretRotationInfo");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecretRotationInfoCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("lastReminderAt");
        $_field("nextReminderAt");
        $_field("rotationIntervalDays");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * When the rotation configuration was created.
     */
    public SecretRotationInfoCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the rotation configuration was created.
     */
    public SecretRotationInfoCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the last rotation reminder was sent.
     */
    public SecretRotationInfoCgBuilder lastReminderAt() {
        return $_field("lastReminderAt");
    }

    /**
     * When the last rotation reminder was sent.
     */
    public SecretRotationInfoCgBuilder lastReminderAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastReminderAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the next rotation reminder will be sent.
     */
    public SecretRotationInfoCgBuilder nextReminderAt() {
        return $_field("nextReminderAt");
    }

    /**
     * When the next rotation reminder will be sent.
     */
    public SecretRotationInfoCgBuilder nextReminderAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextReminderAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of days between rotation reminders.
     */
    public SecretRotationInfoCgBuilder rotationIntervalDays() {
        return $_field("rotationIntervalDays");
    }

    /**
     * Number of days between rotation reminders.
     */
    public SecretRotationInfoCgBuilder rotationIntervalDays(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rotationIntervalDays", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current rotation status.
     */
    public SecretRotationInfoCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current rotation status.
     */
    public SecretRotationInfoCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the rotation configuration was last updated.
     */
    public SecretRotationInfoCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the rotation configuration was last updated.
     */
    public SecretRotationInfoCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
