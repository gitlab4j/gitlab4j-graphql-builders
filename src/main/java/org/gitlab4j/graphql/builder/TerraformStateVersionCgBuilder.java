package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TerraformStateVersionCgBuilder extends CgTypeBuilder<TerraformStateVersionCgBuilder> {

    public TerraformStateVersionCgBuilder() {
        super("TerraformStateVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("downloadPath");
        $_field("id");
        $_field("serial");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp the version was created.
     */
    public TerraformStateVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the version was created.
     */
    public TerraformStateVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the version.
     */
    public TerraformStateVersionCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the version.
     */
    public TerraformStateVersionCgBuilder createdByUser(UserCoreCgBuilder selection) {
        return $_field("createdByUser", selection);
    }

    /**
     * User that created the version.
     */
    public TerraformStateVersionCgBuilder createdByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the version.
     */
    public TerraformStateVersionCgBuilder createdByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL for downloading the version's JSON file.
     */
    public TerraformStateVersionCgBuilder downloadPath() {
        return $_field("downloadPath");
    }

    /**
     * URL for downloading the version's JSON file.
     */
    public TerraformStateVersionCgBuilder downloadPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Terraform state version.
     */
    public TerraformStateVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the Terraform state version.
     */
    public TerraformStateVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job that created the version.
     */
    public TerraformStateVersionCgBuilder job(Consumer<CiJobCgBuilder> selection) {
        return $_field("job", new CiJobCgBuilder(), selection);
    }

    /**
     * Job that created the version.
     */
    public TerraformStateVersionCgBuilder job(CiJobCgBuilder selection) {
        return $_field("job", selection);
    }

    /**
     * Job that created the version.
     */
    public TerraformStateVersionCgBuilder job(Consumer<CiJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("job", new CiJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job that created the version.
     */
    public TerraformStateVersionCgBuilder job(CiJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("job", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Serial number of the version.
     */
    public TerraformStateVersionCgBuilder serial() {
        return $_field("serial");
    }

    /**
     * Serial number of the version.
     */
    public TerraformStateVersionCgBuilder serial(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serial", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the version was updated.
     */
    public TerraformStateVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the version was updated.
     */
    public TerraformStateVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
