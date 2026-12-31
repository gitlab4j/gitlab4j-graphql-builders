package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents metadata associated with a dependency link
 */
public class DependencyLinkMetadataCgBuilder extends CgTypeBuilder<DependencyLinkMetadataCgBuilder> {

    public DependencyLinkMetadataCgBuilder() {
        super("DependencyLinkMetadata");
    }

    public DependencyLinkMetadataCgBuilder $_onNugetDependencyLinkMetadata(Consumer<NugetDependencyLinkMetadataCgBuilder> selection) {
        return $_on(new NugetDependencyLinkMetadataCgBuilder(), selection);
    }

    public DependencyLinkMetadataCgBuilder $_onNugetDependencyLinkMetadata(NugetDependencyLinkMetadataCgBuilder selection) {
        return $_on(selection);
    }
}
