package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class Course implements Writable {
    private String name;
    private List<Student> students;
    private List<WeightedBin> bins;

    /*
     * REQUIRES: name is neither null nor empty
     * Effects: contructs a course with given name and grade level
     */
    public Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.bins = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a student to this course if they aren't in it already
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    /*
     * EFFECTS: returns all students enrolled in this course
     */
    public List<Student> getStudents() {
        return students;
    }

    /*
     * EFFECTS: returns whether the given student is in the course or not
     */
    public boolean isStudentInCourse(Student student) {
        return students.contains(student);
    }

    /*
     * MODIFIES: this, bin
     * EFFECTS: adds a weighted bin to this course
     */
    public void addBin(WeightedBin bin) {
        bins.add(bin);
    }

    /*
     * EFFECTS: returns a list of weighted bins for this course
     */
    public List<WeightedBin> getBins() {
        return bins;
    }
    
    /*
    * EFFECTS: returns whether a bin with given name exists in course
    */
    public boolean hasBinByName(String name) {
        for (WeightedBin bin : bins) {
            if (bin.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    /*
     * REQUIRES: given name exists for some bin in this course
     * EFFECTS: returns the bin with given name
     */
    public WeightedBin getBinByName(String binName) {
        WeightedBin foundBin = null;
        for (WeightedBin bin : bins) {
            if (bin.getName().equals(binName)) {
                foundBin = bin;
                break;
            }
        }
        return foundBin;
    }
    
    /*
     * REQUIRES: given bin is in course
     * MODIFIES: this
     * EFFECTS: removes the grading bin from this course, along with all
     * assignments in it
     */
    public void removeBin(WeightedBin bin) {
        bins.remove(bin);
    }
    
    /*
    * EFFECTS: calculates class average for all assignments
     */
    public double getAvgGrade() {
        if (!bins.isEmpty()) {
            double total = 0.0;
            double totalWeight = 0.0;
            for (WeightedBin bin : bins) {
                total += bin.getWeight() * bin.getAvgGrade();
                totalWeight += bin.getWeight();
            }
            return total / totalWeight;
        }
        return 0.0;
    }

    /*
     * EFFECTS: returns the class average as a percent
     */
    public int getAvgPercentGrade() {
        return (int)(getAvgGrade() * 100 + 0.5);
    }

    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's grade for this course
     */
    public double getStudentGrade(Student student) {
        if (!bins.isEmpty()) {
            double total = 0.0;
            double totalWeight = 0.0;
            for (WeightedBin bin : bins) {
                if (bin.hasStudentGrade(student)) {
                    total += bin.getWeight() * bin.getStudentGrade(student);
                    totalWeight += bin.getWeight();
                }
            }
            if (totalWeight > 0.0) {
                return total / totalWeight;
            }
        }
        return 0.0;
    }

    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's percent grade for this course
     */
    public int getStudentPercentGrade(Student student) {
        return (int)(getStudentGrade(student) * 100 + 0.5);
    }

    /*
     * REQUIRES: student is enrolled in this course
     * EFFECTS: returns the given student's letter grade for this course
     * The letter grades order follows BC's specification:
     *  A   86 - 100
     *  B   73 - 85
     *  C+  67 - 72
     *  C   60 - 66
     *  C-  50 - 59
     *  F   0  - 49
     */
    public String getStudentLetterGrade(Student student) {
        int percentGrade = getStudentPercentGrade(student);
        if (percentGrade >= 86) {
            return "A";
        } else if (percentGrade >= 73) {
            return "B";
        } else if (percentGrade >= 67) {
            return "C+";
        } else if (percentGrade >= 60) {
            return "C";
        } else if (percentGrade >= 50) {
            return "C-";
        } else {
            return "F";
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("studentIDs", studentIDsToJson());
        json.put("bins", binsToJson());
        return json;
    }

    /*
     * EFFECTS: returns student IDs in this Course as a JSON array
     */
    private JSONArray studentIDsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Student student : students) {
            jsonArray.put(student.getId());
        }
        return jsonArray;
    }

    /*
     * EFFECTS: returns bins in this Course as a JSON array
     */
    private JSONArray binsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (WeightedBin bin : bins) {
            jsonArray.put(bin.toJson());
        }
        return jsonArray;
    }
}
