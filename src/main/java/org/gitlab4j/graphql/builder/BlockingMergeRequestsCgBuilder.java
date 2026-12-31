package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information about the rules that must be satisfied to merge this merge request.
 */
public class BlockingMergeRequestsCgBuilder extends CgTypeBuilder<BlockingMergeRequestsCgBuilder> {

    public BlockingMergeRequestsCgBuilder() {
        super("BlockingMergeRequests");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BlockingMergeRequestsCgBuilder $_addAllFields() {
        $_field("hiddenCount");
        $_field("totalCount");
        return this;
    }

    /**
     * Blocking merge requests not visible to the user.
     */
    public BlockingMergeRequestsCgBuilder hiddenCount() {
        return $_field("hiddenCount");
    }

    /**
     * Blocking merge requests not visible to the user.
     */
    public BlockingMergeRequestsCgBuilder hiddenCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hiddenCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of blocking merge requests.
     */
    public BlockingMergeRequestsCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of blocking merge requests.
     */
    public BlockingMergeRequestsCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blocking merge requests visible to the user.
     */
    public BlockingMergeRequestsCgBuilder visibleMergeRequests(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("visibleMergeRequests", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Blocking merge requests visible to the user.
     */
    public BlockingMergeRequestsCgBuilder visibleMergeRequests(MergeRequestCgBuilder selection) {
        return $_field("visibleMergeRequests", selection);
    }

    /**
     * Blocking merge requests visible to the user.
     */
    public BlockingMergeRequestsCgBuilder visibleMergeRequests(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibleMergeRequests", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blocking merge requests visible to the user.
     */
    public BlockingMergeRequestsCgBuilder visibleMergeRequests(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibleMergeRequests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
