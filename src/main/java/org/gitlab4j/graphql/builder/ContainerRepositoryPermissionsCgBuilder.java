package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ContainerRepositoryPermissionsCgBuilder extends CgTypeBuilder<ContainerRepositoryPermissionsCgBuilder> {

    public ContainerRepositoryPermissionsCgBuilder() {
        super("ContainerRepositoryPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryPermissionsCgBuilder $_addAllFields() {
        $_field("destroyContainerRepository");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_container_image` on this resource
     */
    public ContainerRepositoryPermissionsCgBuilder destroyContainerRepository() {
        return $_field("destroyContainerRepository");
    }

    /**
     * If `true`, the user can perform `destroy_container_image` on this resource
     */
    public ContainerRepositoryPermissionsCgBuilder destroyContainerRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyContainerRepository", new CgFieldBuilder.WithoutArgs(), options);
    }
}
