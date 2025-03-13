package persistence;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import org.json.JSONObject;

import java.io.File;

import model.SISystem;

/*
 * Represents a writer to write a JSON representation of SISystem to a file
 */
public class JsonWriter {
    private static final int TABSIZE = 2;
    private PrintWriter writer;
    private String path;

    /*
     * EFFECTS: constructs a writer to write to given path
     */
    public JsonWriter(String path) {
        this.path = path;
    }

    /*
     * MODIFIES: this
     * EFFECTS: opens the writer
     * throws FileNotFoundException if file at path can't be opened to write
     */
    public void open() throws FileNotFoundException {
        try {
            writer = new PrintWriter(new File(path));
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Unable to open save file");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes the state of given SISystem to the JSON file
     */
    public void write(SISystem sis) {
        JSONObject json = sis.toJson();
        writer.print(json.toString(TABSIZE));
    }

    /*
     * MODIFIES: this
     * EFFECTS: closes the writer
     */
    public void close() {
        writer.close();
    }

    /*
     * MODIFIES: this
     * EFFECTS: writes the state of given SISystem to file. Handles open() and close()
     */
    public void writeSIS(SISystem sis) throws FileNotFoundException {
        open();
        write(sis);
        close();
    }
}
