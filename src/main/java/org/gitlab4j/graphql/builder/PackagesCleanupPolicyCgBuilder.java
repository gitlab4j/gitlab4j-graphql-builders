package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A packages cleanup policy designed to keep only packages and packages assets that matter most
 */
public class PackagesCleanupPolicyCgBuilder extends CgTypeBuilder<PackagesCleanupPolicyCgBuilder> {

    public PackagesCleanupPolicyCgBuilder() {
        super("PackagesCleanupPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesCleanupPolicyCgBuilder $_addAllFields() {
        $_field("keepNDuplicatedPackageFiles");
        $_field("nextRunAt");
        return this;
    }

    /**
     * Number of duplicated package files to retain.
     */
    public PackagesCleanupPolicyCgBuilder keepNDuplicatedPackageFiles() {
        return $_field("keepNDuplicatedPackageFiles");
    }

    /**
     * Number of duplicated package files to retain.
     */
    public PackagesCleanupPolicyCgBuilder keepNDuplicatedPackageFiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("keepNDuplicatedPackageFiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Next time that the packages cleanup policy will be executed.
     */
    public PackagesCleanupPolicyCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Next time that the packages cleanup policy will be executed.
     */
    public PackagesCleanupPolicyCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
