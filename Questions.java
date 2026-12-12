public class Questions {
    private String text;
    private String[] options;
    private String correctAnswer;

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public Questions(String text, String[] options, String correctAnswer){
        this.text = text;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }
}
