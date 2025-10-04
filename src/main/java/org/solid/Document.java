package org.solid;

public class Document {
    private String data;
    public Document(String data){
        this.data=data;
    }
    public void save(String data){
        this.data=data;
        System.out.println("Document Saved");
    }
    public void open(){
        System.out.println("Document Opened "+ data.substring(0, Math.min(data.length(), 20)) );
    }
    public String getData(){
        return this.data;
    }
}
