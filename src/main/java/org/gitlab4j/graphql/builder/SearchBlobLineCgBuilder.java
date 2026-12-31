package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * JSON structure of each line in a matched chunk
 */
public class SearchBlobLineCgBuilder extends CgTypeBuilder<SearchBlobLineCgBuilder> {

    public SearchBlobLineCgBuilder() {
        super("SearchBlobLine");
    }

    /**
     * Column numbers of the first and last highlighted characters on a line. Introduced in GitLab 17.8: Status: Experiment.
     */
    public SearchBlobLineCgBuilder highlights() {
        return $_field("highlights");
    }

    /**
     * Column numbers of the first and last highlighted characters on a line. Introduced in GitLab 17.8: Status: Experiment.
     */
    public SearchBlobLineCgBuilder highlights(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("highlights", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number of the blob. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobLineCgBuilder lineNumber() {
        return $_field("lineNumber");
    }

    /**
     * Line number of the blob. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobLineCgBuilder lineNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lineNumber", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text content of the blob. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobLineCgBuilder text() {
        return $_field("text");
    }

    /**
     * Text content of the blob. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobLineCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }
}
