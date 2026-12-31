package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryRepository.
 */
public class ArtifactRegistryRepositoryConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryConnectionCgBuilder> {

    public ArtifactRegistryRepositoryConnectionCgBuilder() {
        super("ArtifactRegistryRepositoryConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder edges(Consumer<ArtifactRegistryRepositoryEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryRepositoryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder edges(ArtifactRegistryRepositoryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder edges(Consumer<ArtifactRegistryRepositoryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryRepositoryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder edges(ArtifactRegistryRepositoryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder nodes(Consumer<ArtifactRegistryRepositoryCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryRepositoryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder nodes(ArtifactRegistryRepositoryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder nodes(Consumer<ArtifactRegistryRepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryRepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder nodes(ArtifactRegistryRepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace the repositories belong to. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder userPermissions(Consumer<ArtifactRegistryNamespacePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ArtifactRegistryNamespacePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace the repositories belong to. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder userPermissions(ArtifactRegistryNamespacePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace the repositories belong to. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder userPermissions(Consumer<ArtifactRegistryNamespacePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ArtifactRegistryNamespacePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace the repositories belong to. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryConnectionCgBuilder userPermissions(ArtifactRegistryNamespacePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
