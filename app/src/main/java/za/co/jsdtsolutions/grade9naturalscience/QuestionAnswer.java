package za.co.jsdtsolutions.grade9naturalscience;

public class QuestionAnswer {
    private final int questionImageResId;
    private final int answerImageResId;
    private boolean isAnswerVisible;
    private boolean isFavorite; // New field for favorite status

    public QuestionAnswer(int questionImageResId, int answerImageResId) {
        this.questionImageResId = questionImageResId;
        this.answerImageResId = answerImageResId;
        this.isAnswerVisible = false;
        this.isFavorite = false; // Default favorite status
    }

    public int getQuestionImageResId() {
        return questionImageResId;
    }

    public int getAnswerImageResId() {
        return answerImageResId;
    }

    public boolean isAnswerVisible() {
        return isAnswerVisible;
    }

    public void setAnswerVisible(boolean answerVisible) {
        isAnswerVisible = answerVisible;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
