package za.co.jsdtsolutions.grade9naturalscience;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;



import java.util.ArrayList;
import java.util.List;

public class Favorite extends AppCompatActivity implements QuestionAnswerAdapter.OnFavoriteChangeListener {

    private RecyclerView recyclerView;
    private QuestionAnswerAdapter adapter;
    private List<QuestionAnswer> questionAnswerList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        questionAnswerList = new ArrayList<>();
        loadFavoritesFromDatabase();
    }

    private void loadFavoritesFromDatabase() {
        new Thread(() -> {
            AppDatabase db = AppDatabase.getDatabase(getApplicationContext());
            List<FavoriteQuestion> favoriteQuestions = db.favoriteQuestionDao().getAllFavorites();

            questionAnswerList.clear();
            for (FavoriteQuestion fq : favoriteQuestions) {
                questionAnswerList.add(new QuestionAnswer(fq.questionImageResId, fq.answerImageResId));
            }

            runOnUiThread(() -> {
                adapter = new QuestionAnswerAdapter(this, questionAnswerList, this);
                recyclerView.setAdapter(adapter);
            });
        }).start();
    }

    @Override
    public void onFavoriteChanged() {
        loadFavoritesFromDatabase();  // Reload favorites to refresh the RecyclerView
    }
}
