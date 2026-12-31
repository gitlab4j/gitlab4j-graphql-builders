package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the code coverage activity for a group
 */
public class CodeCoverageActivityCgBuilder extends CgTypeBuilder<CodeCoverageActivityCgBuilder> {

    public CodeCoverageActivityCgBuilder() {
        super("CodeCoverageActivity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeCoverageActivityCgBuilder $_addAllFields() {
        $_field("averageCoverage");
        $_field("coverageCount");
        $_field("date");
        $_field("projectCount");
        return this;
    }

    /**
     * Average percentage of the different code coverage results available for the group.
     */
    public CodeCoverageActivityCgBuilder averageCoverage() {
        return $_field("averageCoverage");
    }

    /**
     * Average percentage of the different code coverage results available for the group.
     */
    public CodeCoverageActivityCgBuilder averageCoverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("averageCoverage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of different code coverage results available for the group.
     */
    public CodeCoverageActivityCgBuilder coverageCount() {
        return $_field("coverageCount");
    }

    /**
     * Number of different code coverage results available for the group.
     */
    public CodeCoverageActivityCgBuilder coverageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the code coverage was created.
     */
    public CodeCoverageActivityCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date when the code coverage was created.
     */
    public CodeCoverageActivityCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects with code coverage results for the group.
     */
    public CodeCoverageActivityCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Number of projects with code coverage results for the group.
     */
    public CodeCoverageActivityCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
