package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Total risk score information
 */
public class RiskScoreCgBuilder extends CgTypeBuilder<RiskScoreCgBuilder> {

    public RiskScoreCgBuilder() {
        super("RiskScore");
    }

    /**
     * Risk scores grouped by project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder byProject(Consumer<RiskScoreByProjectConnectionCgBuilder> selection) {
        return $_field("byProject", new RiskScoreByProjectConnectionCgBuilder(), selection);
    }

    /**
     * Risk scores grouped by project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder byProject(RiskScoreByProjectConnectionCgBuilder selection) {
        return $_field("byProject", selection);
    }

    /**
     * Risk scores grouped by project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder byProject(Consumer<RiskScoreByProjectConnectionCgBuilder> selection, Consumer<ByProjectArgs> options) {
        return $_field("byProject", new RiskScoreByProjectConnectionCgBuilder(), selection, new ByProjectArgs(), options);
    }

    /**
     * Risk scores grouped by project. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder byProject(RiskScoreByProjectConnectionCgBuilder selection, Consumer<ByProjectArgs> options) {
        return $_field("byProject", selection, new ByProjectArgs(), options);
    }

    /**
     * Risk factors contributing to the score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder factors(Consumer<RiskFactorsCgBuilder> selection) {
        return $_field("factors", new RiskFactorsCgBuilder(), selection);
    }

    /**
     * Risk factors contributing to the score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder factors(RiskFactorsCgBuilder selection) {
        return $_field("factors", selection);
    }

    /**
     * Risk factors contributing to the score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder factors(Consumer<RiskFactorsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("factors", new RiskFactorsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk factors contributing to the score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder factors(RiskFactorsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("factors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects with risk scores. Introduced in GitLab 18.5: Status: Experiment.
     */
    public RiskScoreCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Total number of projects with risk scores. Introduced in GitLab 18.5: Status: Experiment.
     */
    public RiskScoreCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overall risk rating. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder rating() {
        return $_field("rating");
    }

    /**
     * Overall risk rating. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder rating(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rating", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overall risk score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder score() {
        return $_field("score");
    }

    /**
     * Overall risk score. Introduced in GitLab 18.4: Status: Experiment.
     */
    public RiskScoreCgBuilder score(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("score", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>byProject</code>. The required ones are always parameters of the method.
     */
    public static class ByProjectArgs extends CgFieldBuilder<ByProjectArgs> {

        public ByProjectArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ByProjectArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ByProjectArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ByProjectArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ByProjectArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ByProjectArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ByProjectArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ByProjectArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ByProjectArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
