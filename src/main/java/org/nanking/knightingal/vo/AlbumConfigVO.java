package org.nanking.knightingal.vo;

import org.nanking.knightingal.bean.Flow1000Section;
import org.nanking.knightingal.bean.PicIndex;

import java.util.List;

public class AlbumConfigVO {
    private Long id;
    private String name;
    private boolean encrypted;
    private String encryptedPath;
    private String sourcePath;
    private String baseUrl;
    private Flow1000Section coverSection;
    List<PicIndex> preLoadPicSections;

    public AlbumConfigVO(
            Long id,
            String name,
            boolean encrypted,
            String encryptedPath,
            String sourcePath,
            String baseUrl,
            Flow1000Section coverSection,
            List<PicIndex> preLoadPicSections
    ) {
        this.id = id;
        this.name = name;
        this.encrypted = encrypted;
        this.encryptedPath = encryptedPath;
        this.sourcePath = sourcePath;
        this.baseUrl = baseUrl;
        this.coverSection = coverSection;
        this.preLoadPicSections = preLoadPicSections;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isEncrypted() {
        return encrypted;
    }

    public void setEncrypted(boolean encrypted) {
        this.encrypted = encrypted;
    }

    public String getEncryptedPath() {
        return encryptedPath;
    }

    public void setEncryptedPath(String encryptedPath) {
        this.encryptedPath = encryptedPath;
    }

    public String getSourcePath() {
        return sourcePath;
    }

    public void setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Flow1000Section getCoverSection() {
        return coverSection;
    }

    public void setCoverSection(Flow1000Section coverSection) {
        this.coverSection = coverSection;
    }

    public List<PicIndex> getPreLoadPicSections() {
        return preLoadPicSections;
    }

    public void setPreLoadPicSections(List<PicIndex> preLoadPicSections) {
        this.preLoadPicSections = preLoadPicSections;
    }
}
