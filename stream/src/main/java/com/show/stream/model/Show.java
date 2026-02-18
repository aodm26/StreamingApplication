package com.show.stream.model;

    import jakarta.persistence.*;

    @Entity
    public class Show {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String title;
        private String platform;   // e.g. Netflix, Prime, etc.
        private Integer seasons;
        private Boolean completed;

        public Show() {}

        public Show(String title, String platform, Integer seasons, Boolean completed) {
            this.title = title;
            this.platform = platform;
            this.seasons = seasons;
            this.completed = completed;
        }

        // getters and setters

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getPlatform() {
            return platform;
        }

        public void setPlatform(String platform) {
            this.platform = platform;
        }

        public Integer getSeasons() {
            return seasons;
        }

        public void setSeasons(Integer seasons) {
            this.seasons = seasons;
        }

        public Boolean getCompleted() {
            return completed;
        }

        public void setCompleted(Boolean completed) {
            this.completed = completed;
        }
    }

