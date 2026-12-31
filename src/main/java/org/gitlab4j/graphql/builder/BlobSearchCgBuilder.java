package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Full JSON structure of multi-match results in a single file
 */
public class BlobSearchCgBuilder extends CgTypeBuilder<BlobSearchCgBuilder> {

    public BlobSearchCgBuilder() {
        super("BlobSearch");
    }

    /**
     * Duration of the request in seconds. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BlobSearchCgBuilder durationS() {
        return $_field("durationS");
    }

    /**
     * Duration of the request in seconds. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BlobSearchCgBuilder durationS(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationS", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder fileCount() {
        return $_field("fileCount");
    }

    /**
     * Total number of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder fileCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder files(Consumer<SearchBlobFileTypeCgBuilder> selection) {
        return $_field("files", new SearchBlobFileTypeCgBuilder(), selection);
    }

    /**
     * List of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder files(SearchBlobFileTypeCgBuilder selection) {
        return $_field("files", selection);
    }

    /**
     * List of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder files(Consumer<SearchBlobFileTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("files", new SearchBlobFileTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of files with matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder files(SearchBlobFileTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("files", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder matchCount() {
        return $_field("matchCount");
    }

    /**
     * Total number of matches. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder matchCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of files per page. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder perPage() {
        return $_field("perPage");
    }

    /**
     * Total number of files per page. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder perPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("perPage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Level of search performed. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder searchLevel() {
        return $_field("searchLevel");
    }

    /**
     * Level of search performed. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder searchLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("searchLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of search performed. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder searchType() {
        return $_field("searchType");
    }

    /**
     * Type of search performed. Introduced in GitLab 17.2: Status: Experiment.
     */
    public BlobSearchCgBuilder searchType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("searchType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
