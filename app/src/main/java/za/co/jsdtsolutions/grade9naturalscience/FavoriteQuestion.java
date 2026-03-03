package za.co.jsdtsolutions.grade9naturalscience;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_questions")
public class FavoriteQuestion {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int questionImageResId;
    public int answerImageResId;

    public FavoriteQuestion(int questionImageResId, int answerImageResId) {
        this.questionImageResId = questionImageResId;
        this.answerImageResId = answerImageResId;
    }
}
