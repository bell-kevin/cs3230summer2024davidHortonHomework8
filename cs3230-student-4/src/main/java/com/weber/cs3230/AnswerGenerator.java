package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public abstract class AnswerGenerator {
    protected static final Random RANDOM = new Random();
    protected AlexaIntent intent;

    public abstract List<String> getAnswers();

    public String generateAnswer() throws NoAvailableAnswerException {
        List<String> answers = getAnswers();
        if (answers.isEmpty()) {
            throw new NoAvailableAnswerException(intent);
        }
        return answers.get(RANDOM.nextInt(answers.size()));
    }

    public void setIntent(AlexaIntent intent) {
        this.intent = intent;
    }
}