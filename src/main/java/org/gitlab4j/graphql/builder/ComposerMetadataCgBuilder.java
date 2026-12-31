package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Composer metadata
 */
public class ComposerMetadataCgBuilder extends CgTypeBuilder<ComposerMetadataCgBuilder> {

    public ComposerMetadataCgBuilder() {
        super("ComposerMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComposerMetadataCgBuilder $_addAllFields() {
        $_field("targetSha");
        return this;
    }

    /**
     * Data of the Composer JSON file.
     */
    public ComposerMetadataCgBuilder composerJson(Consumer<PackageComposerJsonTypeCgBuilder> selection) {
        return $_field("composerJson", new PackageComposerJsonTypeCgBuilder(), selection);
    }

    /**
     * Data of the Composer JSON file.
     */
    public ComposerMetadataCgBuilder composerJson(PackageComposerJsonTypeCgBuilder selection) {
        return $_field("composerJson", selection);
    }

    /**
     * Data of the Composer JSON file.
     */
    public ComposerMetadataCgBuilder composerJson(Consumer<PackageComposerJsonTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("composerJson", new PackageComposerJsonTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data of the Composer JSON file.
     */
    public ComposerMetadataCgBuilder composerJson(PackageComposerJsonTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("composerJson", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target SHA of the package.
     */
    public ComposerMetadataCgBuilder targetSha() {
        return $_field("targetSha");
    }

    /**
     * Target SHA of the package.
     */
    public ComposerMetadataCgBuilder targetSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetSha", new CgFieldBuilder.WithoutArgs(), options);
    }
}
