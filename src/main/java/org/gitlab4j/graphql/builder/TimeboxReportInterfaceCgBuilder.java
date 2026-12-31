package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TimeboxReportInterfaceCgBuilder extends CgTypeBuilder<TimeboxReportInterfaceCgBuilder> {

    public TimeboxReportInterfaceCgBuilder() {
        super("TimeboxReportInterface");
    }

    /**
     * Historically accurate report about the timebox.
     */
    public TimeboxReportInterfaceCgBuilder report(Consumer<TimeboxReportCgBuilder> selection) {
        return $_field("report", new TimeboxReportCgBuilder(), selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public TimeboxReportInterfaceCgBuilder report(TimeboxReportCgBuilder selection) {
        return $_field("report", selection);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public TimeboxReportInterfaceCgBuilder report(Consumer<TimeboxReportCgBuilder> selection, Consumer<ReportArgs> options) {
        return $_field("report", new TimeboxReportCgBuilder(), selection, new ReportArgs(), options);
    }

    /**
     * Historically accurate report about the timebox.
     */
    public TimeboxReportInterfaceCgBuilder report(TimeboxReportCgBuilder selection, Consumer<ReportArgs> options) {
        return $_field("report", selection, new ReportArgs(), options);
    }

    public TimeboxReportInterfaceCgBuilder $_onIteration(Consumer<IterationCgBuilder> selection) {
        return $_on(new IterationCgBuilder(), selection);
    }

    public TimeboxReportInterfaceCgBuilder $_onIteration(IterationCgBuilder selection) {
        return $_on(selection);
    }

    public TimeboxReportInterfaceCgBuilder $_onMilestone(Consumer<MilestoneCgBuilder> selection) {
        return $_on(new MilestoneCgBuilder(), selection);
    }

    public TimeboxReportInterfaceCgBuilder $_onMilestone(MilestoneCgBuilder selection) {
        return $_on(selection);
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
