package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Description of the target platform for an image.
 */
public class ContainerRepositoryImagePlatformCgBuilder extends CgTypeBuilder<ContainerRepositoryImagePlatformCgBuilder> {

    public ContainerRepositoryImagePlatformCgBuilder() {
        super("ContainerRepositoryImagePlatform");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryImagePlatformCgBuilder $_addAllFields() {
        $_field("architecture");
        $_field("os");
        $_field("osVersion");
        $_field("variant");
        return this;
    }

    /**
     * CPU architecture of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder architecture() {
        return $_field("architecture");
    }

    /**
     * CPU architecture of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder architecture(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("architecture", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operating system of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder os() {
        return $_field("os");
    }

    /**
     * Operating system of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder os(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("os", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operating system version, typically used for Windows images.
     */
    public ContainerRepositoryImagePlatformCgBuilder osVersion() {
        return $_field("osVersion");
    }

    /**
     * Operating system version, typically used for Windows images.
     */
    public ContainerRepositoryImagePlatformCgBuilder osVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("osVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CPU variant of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder variant() {
        return $_field("variant");
    }

    /**
     * CPU variant of the platform.
     */
    public ContainerRepositoryImagePlatformCgBuilder variant(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variant", new CgFieldBuilder.WithoutArgs(), options);
    }
}
