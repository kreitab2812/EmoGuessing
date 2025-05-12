package com.librarymanagementuet.model;

public class Thesis extends Document {
    private String fieldOfStudy; // Lĩnh vực nghiên cứu
    private String supervisor;   // Giảng viên hướng dẫn

    public Thesis(String documentId, String title, String author, int publicationYear, int quantity, String fieldOfStudy, String supervisor) {
        super(documentId, title, author, publicationYear, quantity); // Gọi constructor của lớp cha Document
        this.fieldOfStudy = fieldOfStudy;
        this.supervisor = supervisor;
    }

    // Getters cho các thuộc tính riêng của Thesis
    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public String getSupervisor() {
        return supervisor;
    }

    // Setters cho các thuộc tính riêng của Thesis
    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

    /**
     * Ghi đè phương thức getInfo() để cung cấp thông tin chi tiết của Luận văn.
     */
    @Override
    public String getInfo() {
        return "Thesis {\n" +
                "  Document ID: " + getDocumentId() + "\n" +
                "  Title: '" + getTitle() + "'\n" +
                "  Author: '" + getAuthor() + "'\n" +
                "  Publication Year: " + getPublicationYear() + "\n" +
                "  Quantity: " + getQuantity() + "\n" +
                "  Field of Study: '" + getFieldOfStudy() + "'\n" +
                "  Supervisor: '" + getSupervisor() + "'\n" +
                "}";
    }

    /**
     * Ghi đè phương thức updateDetails để cập nhật các thông tin chung từ Document
     * và các thông tin riêng của Thesis.
     */
    @Override
    public void updateDetails(Document source) {
        super.updateDetails(source); // Gọi phương thức của lớp cha để cập nhật các trường chung

        // Kiểm tra xem source có phải là một đối tượng Thesis không
        if (source instanceof Thesis) {
            Thesis sourceThesis = (Thesis) source; // Ép kiểu source thành Thesis

            // Cập nhật các trường riêng của Thesis
            if (sourceThesis.getFieldOfStudy() != null && !sourceThesis.getFieldOfStudy().isEmpty()) {
                this.setFieldOfStudy(sourceThesis.getFieldOfStudy());
            }
            if (sourceThesis.getSupervisor() != null && !sourceThesis.getSupervisor().isEmpty()) {
                this.setSupervisor(sourceThesis.getSupervisor());
            }
        }
    }
}