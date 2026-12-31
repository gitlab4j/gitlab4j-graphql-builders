package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * JSON structure of a matched chunk
 */
public class SearchBlobChunkCgBuilder extends CgTypeBuilder<SearchBlobChunkCgBuilder> {

    public SearchBlobChunkCgBuilder() {
        super("SearchBlobChunk");
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder lines(Consumer<SearchBlobLineCgBuilder> selection) {
        return $_field("lines", new SearchBlobLineCgBuilder(), selection);
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder lines(SearchBlobLineCgBuilder selection) {
        return $_field("lines", selection);
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder lines(Consumer<SearchBlobLineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lines", new SearchBlobLineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the file. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder lines(SearchBlobLineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lines", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of matches in the chunk. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder matchCountInChunk() {
        return $_field("matchCountInChunk");
    }

    /**
     * Number of matches in the chunk. Introduced in GitLab 17.2: Status: Experiment.
     */
    public SearchBlobChunkCgBuilder matchCountInChunk(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchCountInChunk", new CgFieldBuilder.WithoutArgs(), options);
    }
}
