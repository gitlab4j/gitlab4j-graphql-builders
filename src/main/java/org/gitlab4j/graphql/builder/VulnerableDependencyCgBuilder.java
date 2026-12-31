package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerable dependency. Used in vulnerability location data
 */
public class VulnerableDependencyCgBuilder extends CgTypeBuilder<VulnerableDependencyCgBuilder> {

    public VulnerableDependencyCgBuilder() {
        super("VulnerableDependency");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerableDependencyCgBuilder $_addAllFields() {
        $_field("version");
        return this;
    }

    /**
     * Package associated with the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder package_(Consumer<VulnerablePackageCgBuilder> selection) {
        return $_field("package", new VulnerablePackageCgBuilder(), selection);
    }

    /**
     * Package associated with the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder package_(VulnerablePackageCgBuilder selection) {
        return $_field("package", selection);
    }

    /**
     * Package associated with the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder package_(Consumer<VulnerablePackageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("package", new VulnerablePackageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package associated with the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder package_(VulnerablePackageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("package", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the vulnerable dependency.
     */
    public VulnerableDependencyCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
