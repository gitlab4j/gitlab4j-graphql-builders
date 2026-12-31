package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Commit details associated with a push event.
 */
public class PushEventCommitCgBuilder extends CgTypeBuilder<PushEventCommitCgBuilder> {

    public PushEventCommitCgBuilder() {
        super("PushEventCommit");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushEventCommitCgBuilder $_addAllFields() {
        $_field("count");
        $_field("from");
        $_field("title");
        $_field("to");
        return this;
    }

    /**
     * Number of commits in the push.
     */
    public PushEventCommitCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of commits in the push.
     */
    public PushEventCommitCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the ref tip before the push. `null` when the ref was created.
     */
    public PushEventCommitCgBuilder from() {
        return $_field("from");
    }

    /**
     * SHA of the ref tip before the push. `null` when the ref was created.
     */
    public PushEventCommitCgBuilder from(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("from", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the most recent commit in the push.
     */
    public PushEventCommitCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the most recent commit in the push.
     */
    public PushEventCommitCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the ref tip after the push. `null` when the ref was removed.
     */
    public PushEventCommitCgBuilder to() {
        return $_field("to");
    }

    /**
     * SHA of the ref tip after the push. `null` when the ref was removed.
     */
    public PushEventCommitCgBuilder to(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("to", new CgFieldBuilder.WithoutArgs(), options);
    }
}
