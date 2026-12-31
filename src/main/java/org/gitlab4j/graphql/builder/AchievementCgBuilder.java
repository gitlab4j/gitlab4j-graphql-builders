package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AchievementCgBuilder extends CgTypeBuilder<AchievementCgBuilder> {

    public AchievementCgBuilder() {
        super("Achievement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AchievementCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * URL to avatar of the achievement.
     */
    public AchievementCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL to avatar of the achievement.
     */
    public AchievementCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the achievement was created.
     */
    public AchievementCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the achievement was created.
     */
    public AchievementCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description or notes for the achievement.
     */
    public AchievementCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description or notes for the achievement.
     */
    public AchievementCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the achievement.
     */
    public AchievementCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the achievement.
     */
    public AchievementCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the achievement.
     */
    public AchievementCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the achievement.
     */
    public AchievementCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the achievement.
     */
    public AchievementCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace of the achievement.
     */
    public AchievementCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace of the achievement.
     */
    public AchievementCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the achievement.
     */
    public AchievementCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique users who have received the achievement.
     */
    public AchievementCgBuilder uniqueUsers(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("uniqueUsers", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Unique users who have received the achievement.
     */
    public AchievementCgBuilder uniqueUsers(UserCoreConnectionCgBuilder selection) {
        return $_field("uniqueUsers", selection);
    }

    /**
     * Unique users who have received the achievement.
     */
    public AchievementCgBuilder uniqueUsers(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<UniqueUsersArgs> options) {
        return $_field("uniqueUsers", new UserCoreConnectionCgBuilder(), selection, new UniqueUsersArgs(), options);
    }

    /**
     * Unique users who have received the achievement.
     */
    public AchievementCgBuilder uniqueUsers(UserCoreConnectionCgBuilder selection, Consumer<UniqueUsersArgs> options) {
        return $_field("uniqueUsers", selection, new UniqueUsersArgs(), options);
    }

    /**
     * Timestamp the achievement was last updated.
     */
    public AchievementCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the achievement was last updated.
     */
    public AchievementCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recipients for the achievement.
     */
    public AchievementCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection);
    }

    /**
     * Recipients for the achievement.
     */
    public AchievementCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection) {
        return $_field("userAchievements", selection);
    }

    /**
     * Recipients for the achievement.
     */
    public AchievementCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection, new UserAchievementsArgs(), options);
    }

    /**
     * Recipients for the achievement.
     */
    public AchievementCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", selection, new UserAchievementsArgs(), options);
    }

    /**
     * Arguments of <code>uniqueUsers</code>. The required ones are always parameters of the method.
     */
    public static class UniqueUsersArgs extends CgFieldBuilder<UniqueUsersArgs> {

        public UniqueUsersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UniqueUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UniqueUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UniqueUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UniqueUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UniqueUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UniqueUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UniqueUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UniqueUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>userAchievements</code>. The required ones are always parameters of the method.
     */
    public static class UserAchievementsArgs extends CgFieldBuilder<UserAchievementsArgs> {

        public UserAchievementsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAchievementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAchievementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAchievementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAchievementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAchievementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAchievementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAchievementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAchievementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
