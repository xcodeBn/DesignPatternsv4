package com.designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Document class demonstrating deep copy vs shallow copy.
 * This is a common pitfall with Prototype pattern!
 *
 * @author Hassan Bazzoun
 */
public class Document implements Cloneable {
    private String title;
    private String content;
    private List<String> tags;

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
        this.tags = new ArrayList<>();
    }

    /**
     * Shallow copy - DANGEROUS!
     * The cloned object shares the same 'tags' list as the original
     */
    public Document shallowCopy() {
        try {
            return (Document) super.clone(); // Default clone is shallow!
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Deep copy - CORRECT way!
     * Creates a completely independent copy
     */
    public Document deepCopy() {
        try {
            Document cloned = (Document) super.clone();
            // Manually clone mutable fields
            cloned.tags = new ArrayList<>(this.tags);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void addTag(String tag) {
        this.tags.add(tag);
    }

    @Override
    public String toString() {
        return "Document{" +
               "title='" + title + '\'' +
               ", content='" + content + '\'' +
               ", tags=" + tags +
               '}';
    }

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public List<String> getTags() { return tags; }
}
