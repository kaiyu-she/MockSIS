package model;

import org.json.JSONObject;

import persistence.Writable;

/* 
 * Represents a student in a system
 * Grades are accessed through the SIS and Course classes
 */
public class Student implements Writable {
    private String name;
    private int id;
    
    /*
     * REQUIRES: name is neither empty nor blank and student id is a positive integer
     * EFFECTS: contructs a student with given name and student id
     */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("id", id);
        return json;
    }

    @Override
    public String toString() {
        return name;
    }
}
