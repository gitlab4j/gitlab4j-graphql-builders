package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an iteration object
 */
public class IterationCgBuilder extends CgTypeBuilder<IterationCgBuilder> {

    public IterationCgBuilder() {
        super("Iteration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IterationCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("dueDate");
        $_field("id");
        $_field("iid");
        $_field("scopedPath");
        $_field("scopedUrl");
        $_field("sequence");
        $_field("startDate");
        $_field("state");
        $_field("title");
        $_field("updatedAt");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Timestamp of iteration creation.
     */
    public IterationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of iteration creation.
     */
    public IterationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the iteration.
     */
    public IterationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the iteration.
     */
    public IterationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public IterationCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public IterationCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the iteration due date.
     */
    public IterationCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Timestamp of the iteration due date.
     */
    public IterationCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the iteration.
     */
    public IterationCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group of the iteration.
     */
    public IterationCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group of the iteration.
     */
    public IterationCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the iteration.
     */
    public IterationCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the iteration.
     */
    public IterationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the iteration.
     */
    public IterationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the iteration.
     */
    public IterationCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the iteration.
     */
    public IterationCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cadence of the iteration.
     */
    public IterationCgBuilder iterationCadence(Consumer<IterationCadenceCgBuilder> selection) {
        return $_field("iterationCadence", new IterationCadenceCgBuilder(), selection);
    }

    /**
     * Cadence of the iteration.
     */
    public IterationCgBuilder iterationCadence(IterationCadenceCgBuilder selection) {
        return $_field("iterationCadence", selection);
    }

    /**
     * Cadence of the iteration.
     */
    public IterationCgBuilder iterationCadence(Consumer<IterationCadenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iterationCadence", new IterationCadenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cadence of the iteration.
     */
    public IterationCgBuilder iterationCadence(IterationCadenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iterationCadence", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public IterationCgBuilder report(Consumer<TimeboxReportCgBuilder> selection) {
        return $_field("report", new TimeboxReportCgBuilder(), selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public IterationCgBuilder report(TimeboxReportCgBuilder selection) {
        return $_field("report", selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public IterationCgBuilder report(Consumer<TimeboxReportCgBuilder> selection, Consumer<ReportArgs> options) {
        return $_field("report", new TimeboxReportCgBuilder(), selection, new ReportArgs(), options);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public IterationCgBuilder report(TimeboxReportCgBuilder selection, Consumer<ReportArgs> options) {
        return $_field("report", selection, new ReportArgs(), options);
    }

    /**
     * Web path of the iteration, scoped to the query parent. Only valid for Project parents. Returns null in other contexts.
     */
    public IterationCgBuilder scopedPath() {
        return $_field("scopedPath");
    }

    /**
     * Web path of the iteration, scoped to the query parent. Only valid for Project parents. Returns null in other contexts.
     */
    public IterationCgBuilder scopedPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopedPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the iteration, scoped to the query parent. Only valid for Project parents. Returns null in other contexts.
     */
    public IterationCgBuilder scopedUrl() {
        return $_field("scopedUrl");
    }

    /**
     * Web URL of the iteration, scoped to the query parent. Only valid for Project parents. Returns null in other contexts.
     */
    public IterationCgBuilder scopedUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scopedUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sequence number for the iteration when you sort the containing cadence's iterations by the start and end date. The earliest starting and ending iteration is assigned 1.
     */
    public IterationCgBuilder sequence() {
        return $_field("sequence");
    }

    /**
     * Sequence number for the iteration when you sort the containing cadence's iterations by the start and end date. The earliest starting and ending iteration is assigned 1.
     */
    public IterationCgBuilder sequence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sequence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the iteration start date.
     */
    public IterationCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Timestamp of the iteration start date.
     */
    public IterationCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the iteration.
     */
    public IterationCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the iteration.
     */
    public IterationCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the iteration.
     */
    public IterationCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the iteration.
     */
    public IterationCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last iteration update.
     */
    public IterationCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of last iteration update.
     */
    public IterationCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the iteration.
     */
    public IterationCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the iteration.
     */
    public IterationCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the iteration.
     */
    public IterationCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the iteration.
     */
    public IterationCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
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
