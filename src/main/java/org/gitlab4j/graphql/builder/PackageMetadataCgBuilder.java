package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents metadata associated with a Package
 */
public class PackageMetadataCgBuilder extends CgTypeBuilder<PackageMetadataCgBuilder> {

    public PackageMetadataCgBuilder() {
        super("PackageMetadata");
    }

    public PackageMetadataCgBuilder $_onComposerMetadata(Consumer<ComposerMetadataCgBuilder> selection) {
        return $_on(new ComposerMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onComposerMetadata(ComposerMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageMetadataCgBuilder $_onConanMetadata(Consumer<ConanMetadataCgBuilder> selection) {
        return $_on(new ConanMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onConanMetadata(ConanMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageMetadataCgBuilder $_onMavenMetadata(Consumer<MavenMetadataCgBuilder> selection) {
        return $_on(new MavenMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onMavenMetadata(MavenMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageMetadataCgBuilder $_onNugetMetadata(Consumer<NugetMetadataCgBuilder> selection) {
        return $_on(new NugetMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onNugetMetadata(NugetMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageMetadataCgBuilder $_onPypiMetadata(Consumer<PypiMetadataCgBuilder> selection) {
        return $_on(new PypiMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onPypiMetadata(PypiMetadataCgBuilder selection) {
        return $_on(selection);
    }

    public PackageMetadataCgBuilder $_onTerraformModuleMetadata(Consumer<TerraformModuleMetadataCgBuilder> selection) {
        return $_on(new TerraformModuleMetadataCgBuilder(), selection);
    }

    public PackageMetadataCgBuilder $_onTerraformModuleMetadata(TerraformModuleMetadataCgBuilder selection) {
        return $_on(selection);
    }
}
