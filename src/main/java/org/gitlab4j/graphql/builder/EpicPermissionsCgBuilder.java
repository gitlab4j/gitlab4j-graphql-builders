package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on an epic
 */
public class EpicPermissionsCgBuilder extends CgTypeBuilder<EpicPermissionsCgBuilder> {

    public EpicPermissionsCgBuilder() {
        super("EpicPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicPermissionsCgBuilder $_addAllFields() {
        $_field("adminEpic");
        $_field("adminEpicRelation");
        $_field("awardEmoji");
        $_field("createEpic");
        $_field("createNote");
        $_field("destroyEpic");
        $_field("readEpic");
        $_field("readEpicIid");
        $_field("updateEpic");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_epic` on this resource
     */
    public EpicPermissionsCgBuilder adminEpic() {
        return $_field("adminEpic");
    }

    /**
     * If `true`, the user can perform `admin_epic` on this resource
     */
    public EpicPermissionsCgBuilder adminEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_epic_relation` on this resource
     */
    public EpicPermissionsCgBuilder adminEpicRelation() {
        return $_field("adminEpicRelation");
    }

    /**
     * If `true`, the user can perform `admin_epic_relation` on this resource
     */
    public EpicPermissionsCgBuilder adminEpicRelation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminEpicRelation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public EpicPermissionsCgBuilder awardEmoji() {
        return $_field("awardEmoji");
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public EpicPermissionsCgBuilder awardEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_epic` on this resource
     */
    public EpicPermissionsCgBuilder createEpic() {
        return $_field("createEpic");
    }

    /**
     * If `true`, the user can perform `create_epic` on this resource
     */
    public EpicPermissionsCgBuilder createEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public EpicPermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public EpicPermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_epic` on this resource
     */
    public EpicPermissionsCgBuilder destroyEpic() {
        return $_field("destroyEpic");
    }

    /**
     * If `true`, the user can perform `destroy_epic` on this resource
     */
    public EpicPermissionsCgBuilder destroyEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_epic` on this resource
     */
    public EpicPermissionsCgBuilder readEpic() {
        return $_field("readEpic");
    }

    /**
     * If `true`, the user can perform `read_epic` on this resource
     */
    public EpicPermissionsCgBuilder readEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_epic_iid` on this resource
     */
    public EpicPermissionsCgBuilder readEpicIid() {
        return $_field("readEpicIid");
    }

    /**
     * If `true`, the user can perform `read_epic_iid` on this resource
     */
    public EpicPermissionsCgBuilder readEpicIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readEpicIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_epic` on this resource
     */
    public EpicPermissionsCgBuilder updateEpic() {
        return $_field("updateEpic");
    }

    /**
     * If `true`, the user can perform `update_epic` on this resource
     */
    public EpicPermissionsCgBuilder updateEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateEpic", new CgFieldBuilder.WithoutArgs(), options);
    }
}
