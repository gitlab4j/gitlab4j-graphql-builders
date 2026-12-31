package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Maven remote or local upstream that a registry upstream points to.
 */
public class MavenTargetUpstreamCgBuilder extends CgTypeBuilder<MavenTargetUpstreamCgBuilder> {

    public MavenTargetUpstreamCgBuilder() {
        super("MavenTargetUpstream");
    }

    public MavenTargetUpstreamCgBuilder $_onMavenLocalUpstream(Consumer<MavenLocalUpstreamCgBuilder> selection) {
        return $_on(new MavenLocalUpstreamCgBuilder(), selection);
    }

    public MavenTargetUpstreamCgBuilder $_onMavenLocalUpstream(MavenLocalUpstreamCgBuilder selection) {
        return $_on(selection);
    }

    public MavenTargetUpstreamCgBuilder $_onMavenUpstream(Consumer<MavenUpstreamCgBuilder> selection) {
        return $_on(new MavenUpstreamCgBuilder(), selection);
    }

    public MavenTargetUpstreamCgBuilder $_onMavenUpstream(MavenUpstreamCgBuilder selection) {
        return $_on(selection);
    }
}
