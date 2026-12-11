package resumescreening;

public class Candidate extends Person {
    private int id;
    private String skills;
    private String resumePath;
    private double score;

    public Candidate(int id, String name, String email, String skills,
                     String resumePath, double score) {
        super(name, email);
        this.id = id;
        this.skills = skills;
        this.resumePath = resumePath;
        this.score = score;
    }

    public int getId() { return id; }
    public String getSkills() { return skills; }
    public String getResumePath() { return resumePath; }
    public double getScore() { return score; }
}
