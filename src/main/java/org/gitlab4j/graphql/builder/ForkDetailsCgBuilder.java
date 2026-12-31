package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of the fork project compared to its upstream project.
 */
public class ForkDetailsCgBuilder extends CgTypeBuilder<ForkDetailsCgBuilder> {

    public ForkDetailsCgBuilder() {
        super("ForkDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ForkDetailsCgBuilder $_addAllFields() {
        $_field("ahead");
        $_field("behind");
        $_field("hasConflicts");
        $_field("isSyncing");
        return this;
    }

    /**
     * Number of commits ahead of upstream.
     */
    public ForkDetailsCgBuilder ahead() {
        return $_field("ahead");
    }

    /**
     * Number of commits ahead of upstream.
     */
    public ForkDetailsCgBuilder ahead(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ahead", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of commits behind upstream.
     */
    public ForkDetailsCgBuilder behind() {
        return $_field("behind");
    }

    /**
     * Number of commits behind upstream.
     */
    public ForkDetailsCgBuilder behind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("behind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the fork conflicts with its upstream project.
     */
    public ForkDetailsCgBuilder hasConflicts() {
        return $_field("hasConflicts");
    }

    /**
     * Indicates if the fork conflicts with its upstream project.
     */
    public ForkDetailsCgBuilder hasConflicts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasConflicts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if there is a synchronization in progress.
     */
    public ForkDetailsCgBuilder isSyncing() {
        return $_field("isSyncing");
    }

    /**
     * Indicates if there is a synchronization in progress.
     */
    public ForkDetailsCgBuilder isSyncing(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSyncing", new CgFieldBuilder.WithoutArgs(), options);
    }
}
