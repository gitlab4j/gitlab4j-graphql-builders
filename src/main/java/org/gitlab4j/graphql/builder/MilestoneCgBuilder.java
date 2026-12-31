package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a milestone
 */
public class MilestoneCgBuilder extends CgTypeBuilder<MilestoneCgBuilder> {

    public MilestoneCgBuilder() {
        super("Milestone");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MilestoneCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("dueDate");
        $_field("expired");
        $_field("groupMilestone");
        $_field("id");
        $_field("iid");
        $_field("projectMilestone");
        $_field("startDate");
        $_field("state");
        $_field("subgroupMilestone");
        $_field("title");
        $_field("upcoming");
        $_field("updatedAt");
        $_field("webPath");
        return this;
    }

    /**
     * Timestamp of milestone creation.
     */
    public MilestoneCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of milestone creation.
     */
    public MilestoneCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the milestone.
     */
    public MilestoneCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the milestone.
     */
    public MilestoneCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the milestone due date.
     */
    public MilestoneCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Timestamp of the milestone due date.
     */
    public MilestoneCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expired state of the milestone (a milestone is expired when the due date is past the current date). Defaults to `false` when due date has not been set.
     */
    public MilestoneCgBuilder expired() {
        return $_field("expired");
    }

    /**
     * Expired state of the milestone (a milestone is expired when the due date is past the current date). Defaults to `false` when due date has not been set.
     */
    public MilestoneCgBuilder expired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the milestone.
     */
    public MilestoneCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group of the milestone.
     */
    public MilestoneCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group of the milestone.
     */
    public MilestoneCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the milestone.
     */
    public MilestoneCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if milestone is at group level.
     */
    public MilestoneCgBuilder groupMilestone() {
        return $_field("groupMilestone");
    }

    /**
     * Indicates if milestone is at group level.
     */
    public MilestoneCgBuilder groupMilestone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupMilestone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the milestone.
     */
    public MilestoneCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the milestone.
     */
    public MilestoneCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the milestone.
     */
    public MilestoneCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the milestone.
     */
    public MilestoneCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the milestone.
     */
    public MilestoneCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the milestone.
     */
    public MilestoneCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the milestone.
     */
    public MilestoneCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the milestone.
     */
    public MilestoneCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if milestone is at project level.
     */
    public MilestoneCgBuilder projectMilestone() {
        return $_field("projectMilestone");
    }

    /**
     * Indicates if milestone is at project level.
     */
    public MilestoneCgBuilder projectMilestone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectMilestone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Releases associated with the milestone.
     */
    public MilestoneCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection);
    }

    /**
     * Releases associated with the milestone.
     */
    public MilestoneCgBuilder releases(ReleaseConnectionCgBuilder selection) {
        return $_field("releases", selection);
    }

    /**
     * Releases associated with the milestone.
     */
    public MilestoneCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection, new ReleasesArgs(), options);
    }

    /**
     * Releases associated with the milestone.
     */
    public MilestoneCgBuilder releases(ReleaseConnectionCgBuilder selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", selection, new ReleasesArgs(), options);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public MilestoneCgBuilder report(Consumer<TimeboxReportCgBuilder> selection) {
        return $_field("report", new TimeboxReportCgBuilder(), selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public MilestoneCgBuilder report(TimeboxReportCgBuilder selection) {
        return $_field("report", selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public MilestoneCgBuilder report(Consumer<TimeboxReportCgBuilder> selection, Consumer<ReportArgs> options) {
        return $_field("report", new TimeboxReportCgBuilder(), selection, new ReportArgs(), options);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public MilestoneCgBuilder report(TimeboxReportCgBuilder selection, Consumer<ReportArgs> options) {
        return $_field("report", selection, new ReportArgs(), options);
    }

    /**
     * Timestamp of the milestone start date.
     */
    public MilestoneCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Timestamp of the milestone start date.
     */
    public MilestoneCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the milestone.
     */
    public MilestoneCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the milestone.
     */
    public MilestoneCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone statistics.
     */
    public MilestoneCgBuilder stats(Consumer<MilestoneStatsCgBuilder> selection) {
        return $_field("stats", new MilestoneStatsCgBuilder(), selection);
    }

    /**
     * Milestone statistics.
     */
    public MilestoneCgBuilder stats(MilestoneStatsCgBuilder selection) {
        return $_field("stats", selection);
    }

    /**
     * Milestone statistics.
     */
    public MilestoneCgBuilder stats(Consumer<MilestoneStatsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", new MilestoneStatsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone statistics.
     */
    public MilestoneCgBuilder stats(MilestoneStatsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if milestone is at subgroup level.
     */
    public MilestoneCgBuilder subgroupMilestone() {
        return $_field("subgroupMilestone");
    }

    /**
     * Indicates if milestone is at subgroup level.
     */
    public MilestoneCgBuilder subgroupMilestone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subgroupMilestone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the milestone.
     */
    public MilestoneCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the milestone.
     */
    public MilestoneCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upcoming state of the milestone (a milestone is upcoming when the start date is in the future). Defaults to `false` when start date has not been set.
     */
    public MilestoneCgBuilder upcoming() {
        return $_field("upcoming");
    }

    /**
     * Upcoming state of the milestone (a milestone is upcoming when the start date is in the future). Defaults to `false` when start date has not been set.
     */
    public MilestoneCgBuilder upcoming(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upcoming", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last milestone update.
     */
    public MilestoneCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of last milestone update.
     */
    public MilestoneCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the milestone.
     */
    public MilestoneCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the milestone.
     */
    public MilestoneCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>releases</code>. The required ones are always parameters of the method.
     */
    public static class ReleasesArgs extends CgFieldBuilder<ReleasesArgs> {

        public ReleasesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReleasesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReleasesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReleasesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReleasesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReleasesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReleasesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReleasesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReleasesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>report</code>. The required ones are always parameters of the method.
     */
    public static class ReportArgs extends CgFieldBuilder<ReportArgs> {

        public ReportArgs $_addAllArgs() {
            $_arg("fullPath");
            return this;
        }

        /**
         * Full path of the project or group used as a scope for report. For example, `gitlab-org` or `gitlab-org/gitlab`.
         */
        public ReportArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the project or group used as a scope for report. For example, `gitlab-org` or `gitlab-org/gitlab`.
         */
        public ReportArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }
}
