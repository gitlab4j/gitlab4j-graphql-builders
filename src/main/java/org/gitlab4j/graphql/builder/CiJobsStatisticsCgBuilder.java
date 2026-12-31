package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Statistics for a group of CI jobs.
 */
public class CiJobsStatisticsCgBuilder extends CgTypeBuilder<CiJobsStatisticsCgBuilder> {

    public CiJobsStatisticsCgBuilder() {
        super("CiJobsStatistics");
    }

    /**
     * Statistics for the amount of time that jobs were waiting to be picked up. The calculation is based on the 100 most recent jobs run by the 5000 most recently created runners in context. If no filter is applied to runners, the calculation uses the 100 most recent jobs globally.
     */
    public CiJobsStatisticsCgBuilder queuedDuration(Consumer<CiDurationStatisticsCgBuilder> selection) {
        return $_field("queuedDuration", new CiDurationStatisticsCgBuilder(), selection);
    }

    /**
     * Statistics for the amount of time that jobs were waiting to be picked up. The calculation is based on the 100 most recent jobs run by the 5000 most recently created runners in context. If no filter is applied to runners, the calculation uses the 100 most recent jobs globally.
     */
    public CiJobsStatisticsCgBuilder queuedDuration(CiDurationStatisticsCgBuilder selection) {
        return $_field("queuedDuration", selection);
    }

    /**
     * Statistics for the amount of time that jobs were waiting to be picked up. The calculation is based on the 100 most recent jobs run by the 5000 most recently created runners in context. If no filter is applied to runners, the calculation uses the 100 most recent jobs globally.
     */
    public CiJobsStatisticsCgBuilder queuedDuration(Consumer<CiDurationStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queuedDuration", new CiDurationStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics for the amount of time that jobs were waiting to be picked up. The calculation is based on the 100 most recent jobs run by the 5000 most recently created runners in context. If no filter is applied to runners, the calculation uses the 100 most recent jobs globally.
     */
    public CiJobsStatisticsCgBuilder queuedDuration(CiDurationStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queuedDuration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
