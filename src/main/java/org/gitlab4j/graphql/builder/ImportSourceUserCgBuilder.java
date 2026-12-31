package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ImportSourceUserCgBuilder extends CgTypeBuilder<ImportSourceUserCgBuilder> {

    public ImportSourceUserCgBuilder() {
        super("ImportSourceUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ImportSourceUserCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("importType");
        $_field("reassignmentError");
        $_field("sourceHostname");
        $_field("sourceName");
        $_field("sourceUserIdentifier");
        $_field("sourceUsername");
        $_field("status");
        return this;
    }

    /**
     * Timestamp of when the source user was created.
     */
    public ImportSourceUserCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the source user was created.
     */
    public ImportSourceUserCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the mapping of a user on source instance to a user on destination instance.
     */
    public ImportSourceUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the mapping of a user on source instance to a user on destination instance.
     */
    public ImportSourceUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the importer.
     */
    public ImportSourceUserCgBuilder importType() {
        return $_field("importType");
    }

    /**
     * Name of the importer.
     */
    public ImportSourceUserCgBuilder importType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the contributions were imported to.
     */
    public ImportSourceUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace the contributions were imported to.
     */
    public ImportSourceUserCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace the contributions were imported to.
     */
    public ImportSourceUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the contributions were imported to.
     */
    public ImportSourceUserCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Placeholder user associated with the import source user.
     */
    public ImportSourceUserCgBuilder placeholderUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("placeholderUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * Placeholder user associated with the import source user.
     */
    public ImportSourceUserCgBuilder placeholderUser(UserCoreCgBuilder selection) {
        return $_field("placeholderUser", selection);
    }

    /**
     * Placeholder user associated with the import source user.
     */
    public ImportSourceUserCgBuilder placeholderUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("placeholderUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Placeholder user associated with the import source user.
     */
    public ImportSourceUserCgBuilder placeholderUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("placeholderUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that contributions are reassigned to.
     */
    public ImportSourceUserCgBuilder reassignToUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("reassignToUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that contributions are reassigned to.
     */
    public ImportSourceUserCgBuilder reassignToUser(UserCoreCgBuilder selection) {
        return $_field("reassignToUser", selection);
    }

    /**
     * User that contributions are reassigned to.
     */
    public ImportSourceUserCgBuilder reassignToUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reassignToUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that contributions are reassigned to.
     */
    public ImportSourceUserCgBuilder reassignToUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reassignToUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that did the reassignment.
     */
    public ImportSourceUserCgBuilder reassignedByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("reassignedByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that did the reassignment.
     */
    public ImportSourceUserCgBuilder reassignedByUser(UserCoreCgBuilder selection) {
        return $_field("reassignedByUser", selection);
    }

    /**
     * User that did the reassignment.
     */
    public ImportSourceUserCgBuilder reassignedByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reassignedByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that did the reassignment.
     */
    public ImportSourceUserCgBuilder reassignedByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reassignedByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message if reassignment failed.
     */
    public ImportSourceUserCgBuilder reassignmentError() {
        return $_field("reassignmentError");
    }

    /**
     * Error message if reassignment failed.
     */
    public ImportSourceUserCgBuilder reassignmentError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reassignmentError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source instance hostname.
     */
    public ImportSourceUserCgBuilder sourceHostname() {
        return $_field("sourceHostname");
    }

    /**
     * Source instance hostname.
     */
    public ImportSourceUserCgBuilder sourceHostname(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceHostname", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceName() {
        return $_field("sourceName");
    }

    /**
     * Name of user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceUserIdentifier() {
        return $_field("sourceUserIdentifier");
    }

    /**
     * ID of the user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceUserIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceUserIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceUsername() {
        return $_field("sourceUsername");
    }

    /**
     * Username of user in the source instance.
     */
    public ImportSourceUserCgBuilder sourceUsername(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceUsername", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the mapping.
     */
    public ImportSourceUserCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the mapping.
     */
    public ImportSourceUserCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
