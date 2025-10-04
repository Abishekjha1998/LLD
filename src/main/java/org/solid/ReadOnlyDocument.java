package org.solid;

public class ReadOnlyDocument extends Document {
    public ReadOnlyDocument(String data){
        super(data);
    }
    @Override
    public void save(String data){
        throw  new UnsupportedOperationException("can not save the read only document");
    }
}
