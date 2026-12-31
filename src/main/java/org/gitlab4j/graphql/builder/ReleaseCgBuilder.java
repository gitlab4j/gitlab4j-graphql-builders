package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a release
 */
public class ReleaseCgBuilder extends CgTypeBuilder<ReleaseCgBuilder> {

    public ReleaseCgBuilder() {
        super("Release");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("historicalRelease");
        $_field("id");
        $_field("name");
        $_field("releasedAt");
        $_field("tagName");
        $_field("tagPath");
        $_field("upcomingRelease");
        return this;
    }

    /**
     * Assets of the release.
     */
    public ReleaseCgBuilder assets(Consumer<ReleaseAssetsCgBuilder> selection) {
        return $_field("assets", new ReleaseAssetsCgBuilder(), selection);
    }

    /**
     * Assets of the release.
     */
    public ReleaseCgBuilder assets(ReleaseAssetsCgBuilder selection) {
        return $_field("assets", selection);
    }

    /**
     * Assets of the release.
     */
    public ReleaseCgBuilder assets(Consumer<ReleaseAssetsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assets", new ReleaseAssetsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assets of the release.
     */
    public ReleaseCgBuilder assets(ReleaseAssetsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assets", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the release.
     */
    public ReleaseCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the release.
     */
    public ReleaseCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the release.
     */
    public ReleaseCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the release.
     */
    public ReleaseCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit associated with the release.
     */
    public ReleaseCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit associated with the release.
     */
    public ReleaseCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit associated with the release.
     */
    public ReleaseCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit associated with the release.
     */
    public ReleaseCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the release was created.
     */
    public ReleaseCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the release was created.
     */
    public ReleaseCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description (also known as "release notes") of the release.
     */
    public ReleaseCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description (also known as "release notes") of the release.
     */
    public ReleaseCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public ReleaseCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public ReleaseCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Evidence for the release.
     */
    public ReleaseCgBuilder evidences(Consumer<ReleaseEvidenceConnectionCgBuilder> selection) {
        return $_field("evidences", new ReleaseEvidenceConnectionCgBuilder(), selection);
    }

    /**
     * Evidence for the release.
     */
    public ReleaseCgBuilder evidences(ReleaseEvidenceConnectionCgBuilder selection) {
        return $_field("evidences", selection);
    }

    /**
     * Evidence for the release.
     */
    public ReleaseCgBuilder evidences(Consumer<ReleaseEvidenceConnectionCgBuilder> selection, Consumer<EvidencesArgs> options) {
        return $_field("evidences", new ReleaseEvidenceConnectionCgBuilder(), selection, new EvidencesArgs(), options);
    }

    /**
     * Evidence for the release.
     */
    public ReleaseCgBuilder evidences(ReleaseEvidenceConnectionCgBuilder selection, Consumer<EvidencesArgs> options) {
        return $_field("evidences", selection, new EvidencesArgs(), options);
    }

    /**
     * Indicates the release is a historical release.
     */
    public ReleaseCgBuilder historicalRelease() {
        return $_field("historicalRelease");
    }

    /**
     * Indicates the release is a historical release.
     */
    public ReleaseCgBuilder historicalRelease(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("historicalRelease", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the release.
     */
    public ReleaseCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the release.
     */
    public ReleaseCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Links of the release.
     */
    public ReleaseCgBuilder links(Consumer<ReleaseLinksCgBuilder> selection) {
        return $_field("links", new ReleaseLinksCgBuilder(), selection);
    }

    /**
     * Links of the release.
     */
    public ReleaseCgBuilder links(ReleaseLinksCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * Links of the release.
     */
    public ReleaseCgBuilder links(Consumer<ReleaseLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", new ReleaseLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Links of the release.
     */
    public ReleaseCgBuilder links(ReleaseLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestones associated to the release.
     */
    public ReleaseCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection);
    }

    /**
     * Milestones associated to the release.
     */
    public ReleaseCgBuilder milestones(MilestoneConnectionCgBuilder selection) {
        return $_field("milestones", selection);
    }

    /**
     * Milestones associated to the release.
     */
    public ReleaseCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection, new MilestonesArgs(), options);
    }

    /**
     * Milestones associated to the release.
     */
    public ReleaseCgBuilder milestones(MilestoneConnectionCgBuilder selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", selection, new MilestonesArgs(), options);
    }

    /**
     * Name of the release.
     */
    public ReleaseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the release.
     */
    public ReleaseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the release was released.
     */
    public ReleaseCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the release was released.
     */
    public ReleaseCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tag associated with the release.
     */
    public ReleaseCgBuilder tagName() {
        return $_field("tagName");
    }

    /**
     * Name of the tag associated with the release.
     */
    public ReleaseCgBuilder tagName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative web path to the tag associated with the release.
     */
    public ReleaseCgBuilder tagPath() {
        return $_field("tagPath");
    }

    /**
     * Relative web path to the tag associated with the release.
     */
    public ReleaseCgBuilder tagPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the release is an upcoming release.
     */
    public ReleaseCgBuilder upcomingRelease() {
        return $_field("upcomingRelease");
    }

    /**
     * Indicates the release is an upcoming release.
     */
    public ReleaseCgBuilder upcomingRelease(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upcomingRelease", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>evidences</code>. The required ones are always parameters of the method.
     */
    public static class EvidencesArgs extends CgFieldBuilder<EvidencesArgs> {

        public EvidencesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EvidencesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EvidencesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EvidencesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EvidencesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EvidencesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EvidencesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EvidencesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EvidencesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>milestones</code>. The required ones are always parameters of the method.
     */
    public static class MilestonesArgs extends CgFieldBuilder<MilestonesArgs> {

        public MilestonesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MilestonesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MilestonesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MilestonesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MilestonesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MilestonesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MilestonesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MilestonesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MilestonesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
