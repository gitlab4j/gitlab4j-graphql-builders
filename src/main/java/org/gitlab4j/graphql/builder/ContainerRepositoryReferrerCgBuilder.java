package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A referrer for a container repository tag
 */
public class ContainerRepositoryReferrerCgBuilder extends CgTypeBuilder<ContainerRepositoryReferrerCgBuilder> {

    public ContainerRepositoryReferrerCgBuilder() {
        super("ContainerRepositoryReferrer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryReferrerCgBuilder $_addAllFields() {
        $_field("artifactType");
        $_field("digest");
        return this;
    }

    /**
     * Artifact type of the referrer.
     */
    public ContainerRepositoryReferrerCgBuilder artifactType() {
        return $_field("artifactType");
    }

    /**
     * Artifact type of the referrer.
     */
    public ContainerRepositoryReferrerCgBuilder artifactType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the referrer.
     */
    public ContainerRepositoryReferrerCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the referrer.
     */
    public ContainerRepositoryReferrerCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryReferrerCgBuilder userPermissions(Consumer<ContainerRepositoryTagPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ContainerRepositoryTagPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryReferrerCgBuilder userPermissions(ContainerRepositoryTagPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryReferrerCgBuilder userPermissions(Consumer<ContainerRepositoryTagPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ContainerRepositoryTagPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryReferrerCgBuilder userPermissions(ContainerRepositoryTagPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
