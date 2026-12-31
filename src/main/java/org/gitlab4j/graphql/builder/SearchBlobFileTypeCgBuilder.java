package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * JSON structure of a file with matches
 */
public class SearchBlobFileTypeCgBuilder extends CgTypeBuilder<SearchBlobFileTypeCgBuilder> {

    public SearchBlobFileTypeCgBuilder() {
        super("SearchBlobFileType");
    }

    /**
     * Blame URL of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder blameUrl() {
        return $_field("blameUrl");
    }

    /**
     * Blame URL of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder blameUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blameUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder chunks(Consumer<SearchBlobChunkCgBuilder> selection) {
        return $_field("chunks", new SearchBlobChunkCgBuilder(), selection);
    }

    /**
     * Maximum matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder chunks(SearchBlobChunkCgBuilder selection) {
        return $_field("chunks", selection);
    }

    /**
     * Maximum matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder chunks(Consumer<SearchBlobChunkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chunks", new SearchBlobChunkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder chunks(SearchBlobChunkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chunks", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder fileUrl() {
        return $_field("fileUrl");
    }

    /**
     * URL of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder fileUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Language of the file. Introduced in GitLab 17.8: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder language() {
        return $_field("language");
    }

    /**
     * Language of the file. Introduced in GitLab 17.8: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder language(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("language", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Matches per file up to a max of 50 chunks.             Default is 3 Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder matchCount() {
        return $_field("matchCount");
    }

    /**
     * Matches per file up to a max of 50 chunks.             Default is 3 Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder matchCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder matchCountTotal() {
        return $_field("matchCountTotal");
    }

    /**
     * Total number of matches per file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder matchCountTotal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchCountTotal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder projectPath() {
        return $_field("projectPath");
    }

    /**
     * Full path of the project. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobFileTypeCgBuilder projectPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
