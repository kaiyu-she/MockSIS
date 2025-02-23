package persistence;

import java.io.FileNotFoundException;

import model.SISystem;

/*
 * Represents a writer to write a JSON representation of SISystem to a file
 */
public class JsonWriter {

    /*
     * EFFECTS: constructs a writer to write to given path
     */
    public JsonWriter(String path) {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: opens the writer
     * throws FileNotFoundException if file at path can't be opened to write
     */
    public void open() throws FileNotFoundException {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes the state of given SISystem to the JSON file
     */
    public void write(SISystem sis) {
        // TODO: stub
    }

    /*
     * MODIFIES: this
     * EFFECTS: closes the writer
     */
    public void close() {
        // TODO: stub
    }
}
