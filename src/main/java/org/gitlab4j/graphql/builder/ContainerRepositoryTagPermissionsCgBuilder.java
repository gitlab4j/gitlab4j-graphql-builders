package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ContainerRepositoryTagPermissionsCgBuilder extends CgTypeBuilder<ContainerRepositoryTagPermissionsCgBuilder> {

    public ContainerRepositoryTagPermissionsCgBuilder() {
        super("ContainerRepositoryTagPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryTagPermissionsCgBuilder $_addAllFields() {
        $_field("destroyContainerRepositoryTag");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_container_image_tag` on this resource
     */
    public ContainerRepositoryTagPermissionsCgBuilder destroyContainerRepositoryTag() {
        return $_field("destroyContainerRepositoryTag");
    }

    /**
     * If `true`, the user can perform `destroy_container_image_tag` on this resource
     */
    public ContainerRepositoryTagPermissionsCgBuilder destroyContainerRepositoryTag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyContainerRepositoryTag", new CgFieldBuilder.WithoutArgs(), options);
    }
}
