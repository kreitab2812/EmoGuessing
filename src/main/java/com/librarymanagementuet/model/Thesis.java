package com.librarymanagementuet.model;

public class Thesis extends Document {
    private String fieldOfStudy;
    private String supervisor;

    public Thesis(String documentId, String title, String author, int publicationYear, int quantity, String fieldOfStudy, String supervisor) {
        super(documentId, title, author, publicationYear, quantity);
        this.fieldOfStudy = fieldOfStudy;
        this.supervisor = supervisor;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public String getSupervisor() {
        return supervisor;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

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

    @Override
    public void updateDetails(Document source) {
        super.updateDetails(source);

        if (source instanceof Thesis) {
            Thesis sourceThesis = (Thesis) source;

            if (sourceThesis.getFieldOfStudy() != null && !sourceThesis.getFieldOfStudy().isEmpty()) {
                this.setFieldOfStudy(sourceThesis.getFieldOfStudy());
            }
            if (sourceThesis.getSupervisor() != null && !sourceThesis.getSupervisor().isEmpty()) {
                this.setSupervisor(sourceThesis.getSupervisor());
            }
        }
    }
}
