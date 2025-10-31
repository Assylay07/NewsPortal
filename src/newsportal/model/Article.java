package newsportal.model;

public final class Article {
    private final String category;
    private final String headline;
    private final String content;

    private Article(Builder builder) {
        this.category = builder.category;
        this.headline = builder.headline;
        this.content = builder.content;
    }

    public String getCategory() {
        return category;
    }

    public String getHeadline() {
        return headline;
    }

    public String getContent() {
        return content;
    }


    public String getPreview() {
        if (content == null) return "";
        return content.length() <= 80 ? content : content.substring(0, 77) + "...";
    }

    public static class Builder {
        private String category = "General";
        private String headline;
        private String content = "";

        public Builder setCategory(String category) {
            if (category != null && !category.isBlank()) {
                this.category = category.trim();
            }
            return this;
        }

        public Builder setHeadline(String headline) {
            this.headline = headline == null ? "" : headline.trim();
            return this;
        }

        public Builder setContent(String content) {
            this.content = content == null ? "" : content.trim();
            return this;
        }

        public Article build() {
            if (headline == null || headline.isBlank()) {
                throw new IllegalStateException("Headline must not be empty");
            }
            return new Article(this);
        }
    }
}