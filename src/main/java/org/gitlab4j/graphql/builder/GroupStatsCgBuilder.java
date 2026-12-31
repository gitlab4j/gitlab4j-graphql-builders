package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Contains statistics about a group
 */
public class GroupStatsCgBuilder extends CgTypeBuilder<GroupStatsCgBuilder> {

    public GroupStatsCgBuilder() {
        super("GroupStats");
    }

    /**
     * Statistics related to releases within the group.
     */
    public GroupStatsCgBuilder releaseStats(Consumer<GroupReleaseStatsCgBuilder> selection) {
        return $_field("releaseStats", new GroupReleaseStatsCgBuilder(), selection);
    }

    /**
     * Statistics related to releases within the group.
     */
    public GroupStatsCgBuilder releaseStats(GroupReleaseStatsCgBuilder selection) {
        return $_field("releaseStats", selection);
    }

    /**
     * Statistics related to releases within the group.
     */
    public GroupStatsCgBuilder releaseStats(Consumer<GroupReleaseStatsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releaseStats", new GroupReleaseStatsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics related to releases within the group.
     */
    public GroupStatsCgBuilder releaseStats(GroupReleaseStatsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releaseStats", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
