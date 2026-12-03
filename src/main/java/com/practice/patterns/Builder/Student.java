package com.practice.patterns.Builder;

public class Student {

  public   int id;
    public String name;
    int rollNo;
    String mobileNumber;

    String className;

    String section;

    private Student(Builder builder){
        this.id = builder.getId();
        this.name = builder.getName();
        this.rollNo = builder.getRollNo();
        this.mobileNumber = builder.getMobileNumber();
        this.className = builder.getClassName();
        this.section = builder.getSection();
    }

    public static class Builder {

        private int id;
        private String name;
        private int rollNo;
        private String mobileNumber;
        private String className;
        private String section;

        public Student build() {
            return new Student(this);
        }

        public Builder(int id, String name) {
            this.id = id;
            this.name=name;
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder rollNo(int rollNo) {
            this.rollNo = rollNo;
            return this;
        }

        public Builder mobileNumber(String mobileNumber) {
            this.mobileNumber = mobileNumber;
            return this;
        }

        public Builder className(String className) {
            this.className = className;
            return this;
        }

        public Builder section(String section) {
            this.section = section;
            return this;
        }


        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public int getRollNo() {
            return this.rollNo;
        }

        public String getMobileNumber() {
            return this.mobileNumber;
        }

        public String getClassName() {
            return this.className;
        }

        public String getSection() {
            return this.section;
        }
    }

}
