package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AchievementUploadRegistryEdgeCgBuilder extends CgTypeBuilder<AchievementUploadRegistryEdgeCgBuilder> {

    public AchievementUploadRegistryEdgeCgBuilder() {
        super("AchievementUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AchievementUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AchievementUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AchievementUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AchievementUploadRegistryEdgeCgBuilder node(Consumer<AchievementUploadRegistryCgBuilder> selection) {
        return $_field("node", new AchievementUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AchievementUploadRegistryEdgeCgBuilder node(AchievementUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AchievementUploadRegistryEdgeCgBuilder node(Consumer<AchievementUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AchievementUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AchievementUploadRegistryEdgeCgBuilder node(AchievementUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
