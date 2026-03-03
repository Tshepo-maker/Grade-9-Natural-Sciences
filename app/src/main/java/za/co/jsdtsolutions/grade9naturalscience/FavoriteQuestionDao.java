package za.co.jsdtsolutions.grade9naturalscience;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface FavoriteQuestionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long insert(FavoriteQuestion favoriteQuestion);

    @Query("DELETE FROM favorite_questions WHERE questionImageResId = :questionImageResId AND answerImageResId = :answerImageResId")
    int deleteByImageResIds(int questionImageResId, int answerImageResId);

    @Query("SELECT * FROM favorite_questions")
    List<FavoriteQuestion> getAllFavorites();
}
