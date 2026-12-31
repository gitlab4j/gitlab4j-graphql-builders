package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RepositoryBlobCgBuilder extends CgTypeBuilder<RepositoryBlobCgBuilder> {

    public RepositoryBlobCgBuilder() {
        super("RepositoryBlob");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RepositoryBlobCgBuilder $_addAllFields() {
        $_field("archived");
        $_field("blamePath");
        $_field("canCurrentUserPushToBranch");
        $_field("canModifyBlob");
        $_field("canModifyBlobWithWebIde");
        $_field("codeNavigationPath");
        $_field("editBlobPath");
        $_field("environmentExternalUrlForRouteMap");
        $_field("environmentFormattedExternalUrl");
        $_field("externalStorage");
        $_field("externalStorageUrl");
        $_field("fileType");
        $_field("findFilePath");
        $_field("forkAndEditPath");
        $_field("forkAndViewPath");
        $_field("gitpodBlobUrl");
        $_field("historyPath");
        $_field("id");
        $_field("ideEditPath");
        $_field("ideForkAndEditPath");
        $_field("language");
        $_field("lfsOid");
        $_field("mode");
        $_field("name");
        $_field("oid");
        $_field("path");
        $_field("permalinkPath");
        $_field("pipelineEditorPath");
        $_field("plainData");
        $_field("projectBlobPathRoot");
        $_field("rawBlob");
        $_field("rawPath");
        $_field("rawSize");
        $_field("rawTextBlob");
        $_field("replacePath");
        $_field("showDuoWorkflowAction");
        $_field("size");
        $_field("storedExternally");
        $_field("webPath");
        return this;
    }

    /**
     * Whether the current project is archived.
     */
    public RepositoryBlobCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Whether the current project is archived.
     */
    public RepositoryBlobCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of blob is encoded base64. Returns `null` if the `unicode_escaped_data` feature flag is disabled. Introduced in GitLab 17.1: Status: Experiment.
     */
    public RepositoryBlobCgBuilder base64EncodedBlob() {
        return $_field("base64EncodedBlob");
    }

    /**
     * Content of blob is encoded base64. Returns `null` if the `unicode_escaped_data` feature flag is disabled. Introduced in GitLab 17.1: Status: Experiment.
     */
    public RepositoryBlobCgBuilder base64EncodedBlob(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("base64EncodedBlob", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob blame. Introduced in GitLab 16.3: Status: Experiment.
     */
    public RepositoryBlobCgBuilder blame(Consumer<BlameCgBuilder> selection) {
        return $_field("blame", new BlameCgBuilder(), selection);
    }

    /**
     * Blob blame. Introduced in GitLab 16.3: Status: Experiment.
     */
    public RepositoryBlobCgBuilder blame(BlameCgBuilder selection) {
        return $_field("blame", selection);
    }

    /**
     * Blob blame. Introduced in GitLab 16.3: Status: Experiment.
     */
    public RepositoryBlobCgBuilder blame(Consumer<BlameCgBuilder> selection, Consumer<BlameArgs> options) {
        return $_field("blame", new BlameCgBuilder(), selection, new BlameArgs(), options);
    }

    /**
     * Blob blame. Introduced in GitLab 16.3: Status: Experiment.
     */
    public RepositoryBlobCgBuilder blame(BlameCgBuilder selection, Consumer<BlameArgs> options) {
        return $_field("blame", selection, new BlameArgs(), options);
    }

    /**
     * Web path to blob blame page.
     */
    public RepositoryBlobCgBuilder blamePath() {
        return $_field("blamePath");
    }

    /**
     * Web path to blob blame page.
     */
    public RepositoryBlobCgBuilder blamePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blamePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can push to the branch.
     */
    public RepositoryBlobCgBuilder canCurrentUserPushToBranch() {
        return $_field("canCurrentUserPushToBranch");
    }

    /**
     * Whether the current user can push to the branch.
     */
    public RepositoryBlobCgBuilder canCurrentUserPushToBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canCurrentUserPushToBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can modify the blob.
     */
    public RepositoryBlobCgBuilder canModifyBlob() {
        return $_field("canModifyBlob");
    }

    /**
     * Whether the current user can modify the blob.
     */
    public RepositoryBlobCgBuilder canModifyBlob(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canModifyBlob", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can modify the blob with Web IDE.
     */
    public RepositoryBlobCgBuilder canModifyBlobWithWebIde() {
        return $_field("canModifyBlobWithWebIde");
    }

    /**
     * Whether the current user can modify the blob with Web IDE.
     */
    public RepositoryBlobCgBuilder canModifyBlobWithWebIde(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canModifyBlobWithWebIde", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path for code navigation.
     */
    public RepositoryBlobCgBuilder codeNavigationPath() {
        return $_field("codeNavigationPath");
    }

    /**
     * Web path for code navigation.
     */
    public RepositoryBlobCgBuilder codeNavigationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeNavigationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of code owners for the blob.
     */
    public RepositoryBlobCgBuilder codeOwners(Consumer<UserCoreCgBuilder> selection) {
        return $_field("codeOwners", new UserCoreCgBuilder(), selection);
    }

    /**
     * List of code owners for the blob.
     */
    public RepositoryBlobCgBuilder codeOwners(UserCoreCgBuilder selection) {
        return $_field("codeOwners", selection);
    }

    /**
     * List of code owners for the blob.
     */
    public RepositoryBlobCgBuilder codeOwners(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeOwners", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of code owners for the blob.
     */
    public RepositoryBlobCgBuilder codeOwners(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeOwners", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to edit the blob in the old-style editor.
     */
    public RepositoryBlobCgBuilder editBlobPath() {
        return $_field("editBlobPath");
    }

    /**
     * Web path to edit the blob in the old-style editor.
     */
    public RepositoryBlobCgBuilder editBlobPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editBlobPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to blob on an environment.
     */
    public RepositoryBlobCgBuilder environmentExternalUrlForRouteMap() {
        return $_field("environmentExternalUrlForRouteMap");
    }

    /**
     * Web path to blob on an environment.
     */
    public RepositoryBlobCgBuilder environmentExternalUrlForRouteMap(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentExternalUrlForRouteMap", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment on which the blob is available.
     */
    public RepositoryBlobCgBuilder environmentFormattedExternalUrl() {
        return $_field("environmentFormattedExternalUrl");
    }

    /**
     * Environment on which the blob is available.
     */
    public RepositoryBlobCgBuilder environmentFormattedExternalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentFormattedExternalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External storage being used, if enabled (for instance, 'LFS').
     */
    public RepositoryBlobCgBuilder externalStorage() {
        return $_field("externalStorage");
    }

    /**
     * External storage being used, if enabled (for instance, 'LFS').
     */
    public RepositoryBlobCgBuilder externalStorage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStorage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to download the raw blob via external storage, if enabled.
     */
    public RepositoryBlobCgBuilder externalStorageUrl() {
        return $_field("externalStorageUrl");
    }

    /**
     * Web path to download the raw blob via external storage, if enabled.
     */
    public RepositoryBlobCgBuilder externalStorageUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStorageUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expected format of the blob based on the extension.
     */
    public RepositoryBlobCgBuilder fileType() {
        return $_field("fileType");
    }

    /**
     * Expected format of the blob based on the extension.
     */
    public RepositoryBlobCgBuilder fileType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to find file.
     */
    public RepositoryBlobCgBuilder findFilePath() {
        return $_field("findFilePath");
    }

    /**
     * Web path to find file.
     */
    public RepositoryBlobCgBuilder findFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to edit the blob using a forked project.
     */
    public RepositoryBlobCgBuilder forkAndEditPath() {
        return $_field("forkAndEditPath");
    }

    /**
     * Web path to edit the blob using a forked project.
     */
    public RepositoryBlobCgBuilder forkAndEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkAndEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to view the blob using a forked project.
     */
    public RepositoryBlobCgBuilder forkAndViewPath() {
        return $_field("forkAndViewPath");
    }

    /**
     * Web path to view the blob using a forked project.
     */
    public RepositoryBlobCgBuilder forkAndViewPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkAndViewPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the blob within Ona.
     */
    public RepositoryBlobCgBuilder gitpodBlobUrl() {
        return $_field("gitpodBlobUrl");
    }

    /**
     * URL to the blob within Ona.
     */
    public RepositoryBlobCgBuilder gitpodBlobUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitpodBlobUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to blob history page.
     */
    public RepositoryBlobCgBuilder historyPath() {
        return $_field("historyPath");
    }

    /**
     * Web path to blob history page.
     */
    public RepositoryBlobCgBuilder historyPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("historyPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the blob.
     */
    public RepositoryBlobCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the blob.
     */
    public RepositoryBlobCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to edit the blob in the Web IDE.
     */
    public RepositoryBlobCgBuilder ideEditPath() {
        return $_field("ideEditPath");
    }

    /**
     * Web path to edit the blob in the Web IDE.
     */
    public RepositoryBlobCgBuilder ideEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ideEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to edit the blob in the Web IDE using a forked project.
     */
    public RepositoryBlobCgBuilder ideForkAndEditPath() {
        return $_field("ideForkAndEditPath");
    }

    /**
     * Web path to edit the blob in the Web IDE using a forked project.
     */
    public RepositoryBlobCgBuilder ideForkAndEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ideForkAndEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob language.
     */
    public RepositoryBlobCgBuilder language() {
        return $_field("language");
    }

    /**
     * Blob language.
     */
    public RepositoryBlobCgBuilder language(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("language", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LFS OID of the blob.
     */
    public RepositoryBlobCgBuilder lfsOid() {
        return $_field("lfsOid");
    }

    /**
     * LFS OID of the blob.
     */
    public RepositoryBlobCgBuilder lfsOid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsOid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob mode.
     */
    public RepositoryBlobCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Blob mode.
     */
    public RepositoryBlobCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob name.
     */
    public RepositoryBlobCgBuilder name() {
        return $_field("name");
    }

    /**
     * Blob name.
     */
    public RepositoryBlobCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * OID of the blob.
     */
    public RepositoryBlobCgBuilder oid() {
        return $_field("oid");
    }

    /**
     * OID of the blob.
     */
    public RepositoryBlobCgBuilder oid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the blob.
     */
    public RepositoryBlobCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the blob.
     */
    public RepositoryBlobCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to blob permalink.
     */
    public RepositoryBlobCgBuilder permalinkPath() {
        return $_field("permalinkPath");
    }

    /**
     * Web path to blob permalink.
     */
    public RepositoryBlobCgBuilder permalinkPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permalinkPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to edit .gitlab-ci.yml file.
     */
    public RepositoryBlobCgBuilder pipelineEditorPath() {
        return $_field("pipelineEditorPath");
    }

    /**
     * Web path to edit .gitlab-ci.yml file.
     */
    public RepositoryBlobCgBuilder pipelineEditorPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineEditorPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob plain highlighted data.
     */
    public RepositoryBlobCgBuilder plainData() {
        return $_field("plainData");
    }

    /**
     * Blob plain highlighted data.
     */
    public RepositoryBlobCgBuilder plainData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plainData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path for the root of the blob.
     */
    public RepositoryBlobCgBuilder projectBlobPathRoot() {
        return $_field("projectBlobPathRoot");
    }

    /**
     * Web path for the root of the blob.
     */
    public RepositoryBlobCgBuilder projectBlobPathRoot(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectBlobPathRoot", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw content of the blob.
     */
    public RepositoryBlobCgBuilder rawBlob() {
        return $_field("rawBlob");
    }

    /**
     * Raw content of the blob.
     */
    public RepositoryBlobCgBuilder rawBlob(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawBlob", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to download the raw blob.
     */
    public RepositoryBlobCgBuilder rawPath() {
        return $_field("rawPath");
    }

    /**
     * Web path to download the raw blob.
     */
    public RepositoryBlobCgBuilder rawPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size (in bytes) of the blob, or the blob target if stored externally.
     */
    public RepositoryBlobCgBuilder rawSize() {
        return $_field("rawSize");
    }

    /**
     * Size (in bytes) of the blob, or the blob target if stored externally.
     */
    public RepositoryBlobCgBuilder rawSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw content of the blob, if the blob is text data.
     */
    public RepositoryBlobCgBuilder rawTextBlob() {
        return $_field("rawTextBlob");
    }

    /**
     * Raw content of the blob, if the blob is text data.
     */
    public RepositoryBlobCgBuilder rawTextBlob(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawTextBlob", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to replace the blob content.
     */
    public RepositoryBlobCgBuilder replacePath() {
        return $_field("replacePath");
    }

    /**
     * Web path to replace the blob content.
     */
    public RepositoryBlobCgBuilder replacePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("replacePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content rich viewer.
     */
    public RepositoryBlobCgBuilder richViewer(Consumer<BlobViewerCgBuilder> selection) {
        return $_field("richViewer", new BlobViewerCgBuilder(), selection);
    }

    /**
     * Blob content rich viewer.
     */
    public RepositoryBlobCgBuilder richViewer(BlobViewerCgBuilder selection) {
        return $_field("richViewer", selection);
    }

    /**
     * Blob content rich viewer.
     */
    public RepositoryBlobCgBuilder richViewer(Consumer<BlobViewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richViewer", new BlobViewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content rich viewer.
     */
    public RepositoryBlobCgBuilder richViewer(BlobViewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richViewer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicator to show Duo Agent Platform action.
     */
    public RepositoryBlobCgBuilder showDuoWorkflowAction() {
        return $_field("showDuoWorkflowAction");
    }

    /**
     * Indicator to show Duo Agent Platform action.
     */
    public RepositoryBlobCgBuilder showDuoWorkflowAction(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showDuoWorkflowAction", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content simple viewer.
     */
    public RepositoryBlobCgBuilder simpleViewer(Consumer<BlobViewerCgBuilder> selection) {
        return $_field("simpleViewer", new BlobViewerCgBuilder(), selection);
    }

    /**
     * Blob content simple viewer.
     */
    public RepositoryBlobCgBuilder simpleViewer(BlobViewerCgBuilder selection) {
        return $_field("simpleViewer", selection);
    }

    /**
     * Blob content simple viewer.
     */
    public RepositoryBlobCgBuilder simpleViewer(Consumer<BlobViewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("simpleViewer", new BlobViewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content simple viewer.
     */
    public RepositoryBlobCgBuilder simpleViewer(BlobViewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("simpleViewer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size (in bytes) of the blob.
     */
    public RepositoryBlobCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size (in bytes) of the blob.
     */
    public RepositoryBlobCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the blob's content is stored externally (for instance, in LFS).
     */
    public RepositoryBlobCgBuilder storedExternally() {
        return $_field("storedExternally");
    }

    /**
     * Whether the blob's content is stored externally (for instance, in LFS).
     */
    public RepositoryBlobCgBuilder storedExternally(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storedExternally", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the blob.
     */
    public RepositoryBlobCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the blob.
     */
    public RepositoryBlobCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>blame</code>. The required ones are always parameters of the method.
     */
    public static class BlameArgs extends CgFieldBuilder<BlameArgs> {

        public BlameArgs $_addAllArgs() {
            $_arg("fromLine");
            $_arg("ignoreRevs");
            $_arg("toLine");
            return this;
        }

        /**
         * Range starting from the line. Cannot be less than 1 or greater than `to_line`.
         */
        public BlameArgs fromLine() {
            return $_arg("fromLine");
        }

        /**
         * Range starting from the line. Cannot be less than 1 or greater than `to_line`.
         */
        public BlameArgs fromLine(Consumer<CgArgBuilder> options) {
            return $_arg("fromLine", options);
        }

        /**
         * Enable to ignore revisions in the `.git-ignore-revs-file` when fetching the blame.
         */
        public BlameArgs ignoreRevs() {
            return $_arg("ignoreRevs");
        }

        /**
         * Enable to ignore revisions in the `.git-ignore-revs-file` when fetching the blame.
         */
        public BlameArgs ignoreRevs(Consumer<CgArgBuilder> options) {
            return $_arg("ignoreRevs", options);
        }

        /**
         * Range ending on the line. Cannot be smaller than `from_line` or greater than or equal to `from_line` + the maximum line range cap (1000 when `blame_line_range_cap_1000` is enabled, 100 otherwise).
         */
        public BlameArgs toLine() {
            return $_arg("toLine");
        }

        /**
         * Range ending on the line. Cannot be smaller than `from_line` or greater than or equal to `from_line` + the maximum line range cap (1000 when `blame_line_range_cap_1000` is enabled, 100 otherwise).
         */
        public BlameArgs toLine(Consumer<CgArgBuilder> options) {
            return $_arg("toLine", options);
        }
    }
}
