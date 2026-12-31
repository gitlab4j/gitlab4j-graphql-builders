package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserAchievementCgBuilder extends CgTypeBuilder<UserAchievementCgBuilder> {

    public UserAchievementCgBuilder() {
        super("UserAchievement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserAchievementCgBuilder $_addAllFields() {
        $_field("awardMessage");
        $_field("awardMessageHtml");
        $_field("createdAt");
        $_field("id");
        $_field("priority");
        $_field("revokedAt");
        $_field("showOnProfile");
        $_field("updatedAt");
        return this;
    }

    /**
     * Achievement awarded.
     */
    public UserAchievementCgBuilder achievement(Consumer<AchievementCgBuilder> selection) {
        return $_field("achievement", new AchievementCgBuilder(), selection);
    }

    /**
     * Achievement awarded.
     */
    public UserAchievementCgBuilder achievement(AchievementCgBuilder selection) {
        return $_field("achievement", selection);
    }

    /**
     * Achievement awarded.
     */
    public UserAchievementCgBuilder achievement(Consumer<AchievementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("achievement", new AchievementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Achievement awarded.
     */
    public UserAchievementCgBuilder achievement(AchievementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("achievement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message associated with the awarded achievement.
     */
    public UserAchievementCgBuilder awardMessage() {
        return $_field("awardMessage");
    }

    /**
     * Message associated with the awarded achievement.
     */
    public UserAchievementCgBuilder awardMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `award_message`
     */
    public UserAchievementCgBuilder awardMessageHtml() {
        return $_field("awardMessageHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `award_message`
     */
    public UserAchievementCgBuilder awardMessageHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardMessageHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Awarded by.
     */
    public UserAchievementCgBuilder awardedByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("awardedByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * Awarded by.
     */
    public UserAchievementCgBuilder awardedByUser(UserCoreCgBuilder selection) {
        return $_field("awardedByUser", selection);
    }

    /**
     * Awarded by.
     */
    public UserAchievementCgBuilder awardedByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardedByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Awarded by.
     */
    public UserAchievementCgBuilder awardedByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardedByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the achievement was created.
     */
    public UserAchievementCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the achievement was created.
     */
    public UserAchievementCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the user achievement.
     */
    public UserAchievementCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the user achievement.
     */
    public UserAchievementCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Priority of the user achievement.
     */
    public UserAchievementCgBuilder priority() {
        return $_field("priority");
    }

    /**
     * Priority of the user achievement.
     */
    public UserAchievementCgBuilder priority(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("priority", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the achievement was revoked.
     */
    public UserAchievementCgBuilder revokedAt() {
        return $_field("revokedAt");
    }

    /**
     * Timestamp the achievement was revoked.
     */
    public UserAchievementCgBuilder revokedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revokedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revoked by.
     */
    public UserAchievementCgBuilder revokedByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("revokedByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * Revoked by.
     */
    public UserAchievementCgBuilder revokedByUser(UserCoreCgBuilder selection) {
        return $_field("revokedByUser", selection);
    }

    /**
     * Revoked by.
     */
    public UserAchievementCgBuilder revokedByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revokedByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revoked by.
     */
    public UserAchievementCgBuilder revokedByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revokedByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether or not the achievement is shown on the profile.
     */
    public UserAchievementCgBuilder showOnProfile() {
        return $_field("showOnProfile");
    }

    /**
     * Indicates whether or not the achievement is shown on the profile.
     */
    public UserAchievementCgBuilder showOnProfile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showOnProfile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the achievement was last updated.
     */
    public UserAchievementCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the achievement was last updated.
     */
    public UserAchievementCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Achievement recipient.
     */
    public UserAchievementCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Achievement recipient.
     */
    public UserAchievementCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Achievement recipient.
     */
    public UserAchievementCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Achievement recipient.
     */
    public UserAchievementCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
