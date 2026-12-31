package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The rotation participant and color palette
 */
public class OncallParticipantTypeCgBuilder extends CgTypeBuilder<OncallParticipantTypeCgBuilder> {

    public OncallParticipantTypeCgBuilder() {
        super("OncallParticipantType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OncallParticipantTypeCgBuilder $_addAllFields() {
        $_field("colorPalette");
        $_field("colorWeight");
        $_field("id");
        return this;
    }

    /**
     * Color palette to assign to the on-call user. For example "blue".
     */
    public OncallParticipantTypeCgBuilder colorPalette() {
        return $_field("colorPalette");
    }

    /**
     * Color palette to assign to the on-call user. For example "blue".
     */
    public OncallParticipantTypeCgBuilder colorPalette(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("colorPalette", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color weight to assign to for the on-call user, for example "500". Max 4 chars. For easy identification of the user.
     */
    public OncallParticipantTypeCgBuilder colorWeight() {
        return $_field("colorWeight");
    }

    /**
     * Color weight to assign to for the on-call user, for example "500". Max 4 chars. For easy identification of the user.
     */
    public OncallParticipantTypeCgBuilder colorWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("colorWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the on-call participant.
     */
    public OncallParticipantTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the on-call participant.
     */
    public OncallParticipantTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who is participating.
     */
    public OncallParticipantTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who is participating.
     */
    public OncallParticipantTypeCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who is participating.
     */
    public OncallParticipantTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who is participating.
     */
    public OncallParticipantTypeCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
