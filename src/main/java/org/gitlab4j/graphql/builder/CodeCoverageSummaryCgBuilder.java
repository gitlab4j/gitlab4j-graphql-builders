package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the code coverage summary for a project
 */
public class CodeCoverageSummaryCgBuilder extends CgTypeBuilder<CodeCoverageSummaryCgBuilder> {

    public CodeCoverageSummaryCgBuilder() {
        super("CodeCoverageSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeCoverageSummaryCgBuilder $_addAllFields() {
        $_field("averageCoverage");
        $_field("coverageCount");
        $_field("lastUpdatedOn");
        return this;
    }

    /**
     * Average percentage of the different code coverage results available for the project.
     */
    public CodeCoverageSummaryCgBuilder averageCoverage() {
        return $_field("averageCoverage");
    }

    /**
     * Average percentage of the different code coverage results available for the project.
     */
    public CodeCoverageSummaryCgBuilder averageCoverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("averageCoverage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of different code coverage results available.
     */
    public CodeCoverageSummaryCgBuilder coverageCount() {
        return $_field("coverageCount");
    }

    /**
     * Number of different code coverage results available.
     */
    public CodeCoverageSummaryCgBuilder coverageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest date when the code coverage was created for the project.
     */
    public CodeCoverageSummaryCgBuilder lastUpdatedOn() {
        return $_field("lastUpdatedOn");
    }

    /**
     * Latest date when the code coverage was created for the project.
     */
    public CodeCoverageSummaryCgBuilder lastUpdatedOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedOn", new CgFieldBuilder.WithoutArgs(), options);
    }
}
