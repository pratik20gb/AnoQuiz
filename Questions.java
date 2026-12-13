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
        if(options==null || options.length !=4){
            throw new IllegalArgumentException(
                    "A question must  have exactly 4 options."
            );
        }
        if(correctAnswer == null || !correctAnswer.matches("[ABCD]")){
            throw new IllegalArgumentException(
                    "Correct answer must be A,B,C or D."
            );
        }
        if(text==null||text.isBlank()){
            throw new IllegalArgumentException(
                    "Text must not be empty."
            );
        }
        for(String str:options){
            if(str==null || str.isBlank()){
                throw new IllegalArgumentException(
                        "Option must not be empty."
                );
            }
        }
        this.text = text;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }
}
