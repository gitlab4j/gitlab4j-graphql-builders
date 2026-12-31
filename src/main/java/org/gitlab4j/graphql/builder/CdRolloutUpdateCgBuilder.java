package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Live rollout update pushed to the client: new deployment status, and a Duo session to open when one applies.
 */
public class CdRolloutUpdateCgBuilder extends CgTypeBuilder<CdRolloutUpdateCgBuilder> {

    public CdRolloutUpdateCgBuilder() {
        super("CdRolloutUpdate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutUpdateCgBuilder $_addAllFields() {
        $_field("reason");
        return this;
    }

    /**
     * Why Duo should engage for the update (failed or created); null for a plain status update.
     */
    public CdRolloutUpdateCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Why Duo should engage for the update (failed or created); null for a plain status update.
     */
    public CdRolloutUpdateCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout the update is for.
     */
    public CdRolloutUpdateCgBuilder rollout(Consumer<CdRolloutCgBuilder> selection) {
        return $_field("rollout", new CdRolloutCgBuilder(), selection);
    }

    /**
     * Rollout the update is for.
     */
    public CdRolloutUpdateCgBuilder rollout(CdRolloutCgBuilder selection) {
        return $_field("rollout", selection);
    }

    /**
     * Rollout the update is for.
     */
    public CdRolloutUpdateCgBuilder rollout(Consumer<CdRolloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollout", new CdRolloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout the update is for.
     */
    public CdRolloutUpdateCgBuilder rollout(CdRolloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollout", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environment whose state changed. Read its state and environment.tier to color the stage dot.
     */
    public CdRolloutUpdateCgBuilder rolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection) {
        return $_field("rolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection);
    }

    /**
     * Rollout environment whose state changed. Read its state and environment.tier to color the stage dot.
     */
    public CdRolloutUpdateCgBuilder rolloutEnvironment(CdRolloutEnvironmentCgBuilder selection) {
        return $_field("rolloutEnvironment", selection);
    }

    /**
     * Rollout environment whose state changed. Read its state and environment.tier to color the stage dot.
     */
    public CdRolloutUpdateCgBuilder rolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environment whose state changed. Read its state and environment.tier to color the stage dot.
     */
    public CdRolloutUpdateCgBuilder rolloutEnvironment(CdRolloutEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutEnvironment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo session to open in the sidebar for the update, when one applies.
     */
    public CdRolloutUpdateCgBuilder thread(Consumer<AiConversationsThreadCgBuilder> selection) {
        return $_field("thread", new AiConversationsThreadCgBuilder(), selection);
    }

    /**
     * Duo session to open in the sidebar for the update, when one applies.
     */
    public CdRolloutUpdateCgBuilder thread(AiConversationsThreadCgBuilder selection) {
        return $_field("thread", selection);
    }

    /**
     * Duo session to open in the sidebar for the update, when one applies.
     */
    public CdRolloutUpdateCgBuilder thread(Consumer<AiConversationsThreadCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("thread", new AiConversationsThreadCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo session to open in the sidebar for the update, when one applies.
     */
    public CdRolloutUpdateCgBuilder thread(AiConversationsThreadCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("thread", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
