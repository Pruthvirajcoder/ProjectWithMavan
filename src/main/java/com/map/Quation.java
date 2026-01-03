package com.map;


import javax.persistence.*;
import java.util.List;

@Entity
public class Quation {
    @Id
    @Column(name = "quation_id")
    private int quationId;
    private String quation;
    @OneToMany
    private List<Answer> answers;

    public int getQuationId() {
        return quationId;
    }

    public void setQuationId(int quationId) {
        this.quationId = quationId;
    }

    public String getQuation() {
        return quation;
    }

    public void setQuation(String quation) {
        this.quation = quation;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public Quation(int quationId, String quation, List<Answer> answers) {
        this.quationId = quationId;
        this.quation = quation;
        this.answers = answers;
    }

    public Quation() {
        super();
    }
}
