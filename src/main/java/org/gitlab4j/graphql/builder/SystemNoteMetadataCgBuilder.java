package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SystemNoteMetadataCgBuilder extends CgTypeBuilder<SystemNoteMetadataCgBuilder> {

    public SystemNoteMetadataCgBuilder() {
        super("SystemNoteMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SystemNoteMetadataCgBuilder $_addAllFields() {
        $_field("action");
        $_field("id");
        return this;
    }

    /**
     * System note metadata action.
     */
    public SystemNoteMetadataCgBuilder action() {
        return $_field("action");
    }

    /**
     * System note metadata action.
     */
    public SystemNoteMetadataCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the changed description.
     */
    public SystemNoteMetadataCgBuilder descriptionVersion(Consumer<DescriptionVersionCgBuilder> selection) {
        return $_field("descriptionVersion", new DescriptionVersionCgBuilder(), selection);
    }

    /**
     * Version of the changed description.
     */
    public SystemNoteMetadataCgBuilder descriptionVersion(DescriptionVersionCgBuilder selection) {
        return $_field("descriptionVersion", selection);
    }

    /**
     * Version of the changed description.
     */
    public SystemNoteMetadataCgBuilder descriptionVersion(Consumer<DescriptionVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionVersion", new DescriptionVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the changed description.
     */
    public SystemNoteMetadataCgBuilder descriptionVersion(DescriptionVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the specific system note metadata.
     */
    public SystemNoteMetadataCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the specific system note metadata.
     */
    public SystemNoteMetadataCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
