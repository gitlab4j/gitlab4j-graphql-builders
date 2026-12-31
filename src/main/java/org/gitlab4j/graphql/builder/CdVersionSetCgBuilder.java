package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment version set.
 */
public class CdVersionSetCgBuilder extends CgTypeBuilder<CdVersionSetCgBuilder> {

    public CdVersionSetCgBuilder() {
        super("CdVersionSet");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdVersionSetCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("entriesDigest");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Application the version set belongs to.
     */
    public CdVersionSetCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application the version set belongs to.
     */
    public CdVersionSetCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application the version set belongs to.
     */
    public CdVersionSetCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application the version set belongs to.
     */
    public CdVersionSetCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the version set. Null if it was created before author tracking was added. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the version set. Null if it was created before author tracking was added. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who created the version set. Null if it was created before author tracking was added. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the version set. Null if it was created before author tracking was added. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version set was created.
     */
    public CdVersionSetCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the version set was created.
     */
    public CdVersionSetCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the version set.
     */
    public CdVersionSetCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the version set.
     */
    public CdVersionSetCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the version set entries.
     */
    public CdVersionSetCgBuilder entriesDigest() {
        return $_field("entriesDigest");
    }

    /**
     * Digest of the version set entries.
     */
    public CdVersionSetCgBuilder entriesDigest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entriesDigest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the version set.
     */
    public CdVersionSetCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the version set.
     */
    public CdVersionSetCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the version set.
     */
    public CdVersionSetCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the version set.
     */
    public CdVersionSetCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollouts of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder rollouts(Consumer<CdRolloutConnectionCgBuilder> selection) {
        return $_field("rollouts", new CdRolloutConnectionCgBuilder(), selection);
    }

    /**
     * Rollouts of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder rollouts(CdRolloutConnectionCgBuilder selection) {
        return $_field("rollouts", selection);
    }

    /**
     * Rollouts of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder rollouts(Consumer<CdRolloutConnectionCgBuilder> selection, Consumer<RolloutsArgs> options) {
        return $_field("rollouts", new CdRolloutConnectionCgBuilder(), selection, new RolloutsArgs(), options);
    }

    /**
     * Rollouts of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder rollouts(CdRolloutConnectionCgBuilder selection, Consumer<RolloutsArgs> options) {
        return $_field("rollouts", selection, new RolloutsArgs(), options);
    }

    /**
     * High-level lifecycle status of the release, or null when the release is currently live and has not been superseded or rolled back. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder status() {
        return $_field("status");
    }

    /**
     * High-level lifecycle status of the release, or null when the release is currently live and has not been superseded or rolled back. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdVersionSetCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version set was last updated.
     */
    public CdVersionSetCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the version set was last updated.
     */
    public CdVersionSetCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Entries of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder versionSetEntries(Consumer<CdVersionSetEntryConnectionCgBuilder> selection) {
        return $_field("versionSetEntries", new CdVersionSetEntryConnectionCgBuilder(), selection);
    }

    /**
     * Entries of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder versionSetEntries(CdVersionSetEntryConnectionCgBuilder selection) {
        return $_field("versionSetEntries", selection);
    }

    /**
     * Entries of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder versionSetEntries(Consumer<CdVersionSetEntryConnectionCgBuilder> selection, Consumer<VersionSetEntriesArgs> options) {
        return $_field("versionSetEntries", new CdVersionSetEntryConnectionCgBuilder(), selection, new VersionSetEntriesArgs(), options);
    }

    /**
     * Entries of the version set. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionSetCgBuilder versionSetEntries(CdVersionSetEntryConnectionCgBuilder selection, Consumer<VersionSetEntriesArgs> options) {
        return $_field("versionSetEntries", selection, new VersionSetEntriesArgs(), options);
    }

    /**
     * Arguments of <code>rollouts</code>. The required ones are always parameters of the method.
     */
    public static class RolloutsArgs extends CgFieldBuilder<RolloutsArgs> {

        public RolloutsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter rollouts by status.
         */
        public RolloutsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter rollouts by status.
         */
        public RolloutsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Search rollouts by ID (IID).
         */
        public RolloutsArgs search() {
            return $_arg("search");
        }

        /**
         * Search rollouts by ID (IID).
         */
        public RolloutsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>versionSetEntries</code>. The required ones are always parameters of the method.
     */
    public static class VersionSetEntriesArgs extends CgFieldBuilder<VersionSetEntriesArgs> {

        public VersionSetEntriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionSetEntriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionSetEntriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionSetEntriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionSetEntriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionSetEntriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionSetEntriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionSetEntriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionSetEntriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
