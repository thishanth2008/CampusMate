package campusmate;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class CampusMateGUI {

    static final String ASSIGNMENT_FILE = "assignments.txt";
    static final String PLANNER_FILE = "studyplanner.txt";
    static final String NOTES_FILE = "studynotes.txt";
    static final String PROFILE_FILE = "studentprofile.txt";

    public static void main(String[] args) {

        JFrame frame = new JFrame("CampusMate - Student Dashboard");
        frame.setSize(700, 620);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(15, 15));
        frame.getContentPane().setBackground(new Color(240, 244, 250));

        JLabel heading = new JLabel("CAMPUSMATE", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(new Color(30, 55, 100));

        JLabel subtitle = new JLabel(
            "YOUR SMART STUDENT ASSISTANT", JLabel.CENTER
        );

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(new Color(240, 244, 250));
        header.add(heading);
        header.add(subtitle);

        JPanel panel = new JPanel(new GridLayout(6, 1, 12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));
        panel.setBackground(new Color(240, 244, 250));

        JButton profile = new JButton("Student Profile");
        JButton timetable = new JButton("College Timetable");
        JButton assignment = new JButton("Assignment Manager");
        JButton planner = new JButton("Study Planner");
        JButton notes = new JButton("Study Notes");
        JButton exit = new JButton("Exit");

        JButton[] buttons = {
            profile, timetable, assignment, planner, notes, exit
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 17));
            button.setBackground(new Color(45, 85, 145));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            panel.add(button);
        }

        // Student Profile
        profile.addActionListener(e -> {

            String[] options = {
                "Add / Edit Profile",
                "View Profile",
                "Cancel"
            };

            int choice = JOptionPane.showOptionDialog(
                frame, "Choose an option",
                "Student Profile",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]
            );

            if (choice == 0) {

                String name = JOptionPane.showInputDialog(
                    frame, "Enter student name:"
                );
                if (name == null || name.trim().isEmpty()) return;

                String department = JOptionPane.showInputDialog(
                    frame, "Enter department:"
                );
                if (department == null || department.trim().isEmpty()) return;

                String year = JOptionPane.showInputDialog(
                    frame, "Enter year:"
                );
                if (year == null || year.trim().isEmpty()) return;

                String semester = JOptionPane.showInputDialog(
                    frame, "Enter semester:"
                );
                if (semester == null || semester.trim().isEmpty()) return;

                try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter(PROFILE_FILE))) {

                    bw.write("Student Name: " + name);
                    bw.newLine();
                    bw.write("Department: " + department);
                    bw.newLine();
                    bw.write("Year: " + year);
                    bw.newLine();
                    bw.write("Semester: " + semester);
                    bw.newLine();

                    JOptionPane.showMessageDialog(
                        frame, "Student Profile saved successfully!"
                    );

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Error saving profile!"
                    );
                }

            } else if (choice == 1) {

                viewRecords(frame, PROFILE_FILE, "Student Profile");
            }
        });

        // College Timetable
        timetable.addActionListener(e -> {

            String schedule =
                "MONDAY: Java, DBMS\n" +
                "TUESDAY: Maths, DS\n" +
                "WEDNESDAY: Java, DS\n" +
                "THURSDAY: DBMS, Maths\n" +
                "FRIDAY: Java, English";

            JOptionPane.showMessageDialog(
                frame, schedule, "College Timetable",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Assignment Manager
        assignment.addActionListener(e -> {

            String[] options = {
                "Add Assignment",
                "View Assignments",
                "Edit Assignment",
                "Delete Assignment",
                "Cancel"
            };

            int choice = JOptionPane.showOptionDialog(
                frame, "Choose an option",
                "Assignment Manager",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]
            );

            if (choice == 0) {
                addRecord(frame, ASSIGNMENT_FILE,
                    "Enter assignment name:", "Enter deadline:");
            } else if (choice == 1) {
                viewRecords(frame, ASSIGNMENT_FILE, "Saved Assignments");
            } else if (choice == 2) {
                editRecord(frame, ASSIGNMENT_FILE, "Edit Assignment");
            } else if (choice == 3) {
                deleteRecord(frame, ASSIGNMENT_FILE, "Delete Assignment");
            }
        });

        // Study Planner
        planner.addActionListener(e -> {

            String[] options = {
                "Add Study Task",
                "View Study Tasks",
                "Cancel"
            };

            int choice = JOptionPane.showOptionDialog(
                frame, "Choose an option",
                "Study Planner",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]
            );

            if (choice == 0) {
                addRecord(frame, PLANNER_FILE,
                    "Enter study task:", "Enter study time:");
            } else if (choice == 1) {
                viewRecords(frame, PLANNER_FILE, "Saved Study Tasks");
            }
        });

        // Study Notes
        notes.addActionListener(e -> {

            String[] options = {
                "Add Notes",
                "View Notes",
                "Cancel"
            };

            int choice = JOptionPane.showOptionDialog(
                frame, "Choose an option",
                "Study Notes",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]
            );

            if (choice == 0) {
                addRecord(frame, NOTES_FILE,
                    "Enter subject name:", "Enter your notes:");
            } else if (choice == 1) {
                viewRecords(frame, NOTES_FILE, "Saved Study Notes");
            }
        });

        // Exit
        exit.addActionListener(e -> System.exit(0));

        JLabel footer = new JLabel(
            "Organize your studies. Manage your time. Achieve your goals.",
            JLabel.CENTER
        );

        footer.setFont(new Font("Arial", Font.ITALIC, 12));

        frame.add(header, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(footer, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Add Record
    static void addRecord(JFrame frame, String file,
                          String firstQuestion, String secondQuestion) {

        String first = JOptionPane.showInputDialog(frame, firstQuestion);
        if (first == null || first.trim().isEmpty()) return;

        String second = JOptionPane.showInputDialog(frame, secondQuestion);
        if (second == null || second.trim().isEmpty()) return;

        try (BufferedWriter bw = new BufferedWriter(
            new FileWriter(file, true))) {

            bw.write(first + " | " + second);
            bw.newLine();

            JOptionPane.showMessageDialog(frame, "Saved successfully!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving information!");
        }
    }

    // View Records
    static void viewRecords(JFrame frame, String file, String title) {

        StringBuilder data = new StringBuilder();

        try (BufferedReader br = new BufferedReader(
            new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {
                data.append(line).append("\n");
            }

        } catch (IOException ex) {
            data.append("No saved information yet.");
        }

        JOptionPane.showMessageDialog(
            frame, data.toString(), title,
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Read Records
    static ArrayList<String> readRecords(String file) throws IOException {

        ArrayList<String> records = new ArrayList<>();

        File f = new File(file);

        if (!f.exists()) return records;

        try (BufferedReader br = new BufferedReader(
            new FileReader(f))) {

            String line;

            while ((line = br.readLine()) != null) {
                records.add(line);
            }
        }

        return records;
    }

    // Edit Assignment
    static void editRecord(JFrame frame, String file, String title) {

        try {
            ArrayList<String> records = readRecords(file);

            if (records.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No assignments found.");
                return;
            }

            String selected = (String) JOptionPane.showInputDialog(
                frame, "Select assignment to edit:",
                title, JOptionPane.QUESTION_MESSAGE,
                null, records.toArray(), records.get(0)
            );

            if (selected == null) return;

            int index = records.indexOf(selected);
            if (index == -1) return;

            String updated = JOptionPane.showInputDialog(
                frame, "Enter updated assignment and deadline:",
                selected
            );

            if (updated == null || updated.trim().isEmpty()) return;

            records.set(index, updated);
            writeRecords(file, records);

            JOptionPane.showMessageDialog(frame, "Assignment updated!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error editing assignment!");
        }
    }

    // Delete Assignment
    static void deleteRecord(JFrame frame, String file, String title) {

        try {
            ArrayList<String> records = readRecords(file);

            if (records.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No assignments found.");
                return;
            }

            String selected = (String) JOptionPane.showInputDialog(
                frame, "Select assignment to delete:",
                title, JOptionPane.QUESTION_MESSAGE,
                null, records.toArray(), records.get(0)
            );

            if (selected == null) return;

            int confirm = JOptionPane.showConfirmDialog(
                frame, "Delete this assignment?\n" + selected,
                title, JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                records.remove(selected);
                writeRecords(file, records);

                JOptionPane.showMessageDialog(frame, "Assignment deleted!");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error deleting assignment!");
        }
    }

    // Write Records
    static void writeRecords(String file, ArrayList<String> records)
            throws IOException {

        try (BufferedWriter bw = new BufferedWriter(
            new FileWriter(file))) {

            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
        }
    }
}