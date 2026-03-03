package za.co.jsdtsolutions.grade9naturalscience;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class QuestionAnswerAdapter extends RecyclerView.Adapter<QuestionAnswerAdapter.QuestionAnswerViewHolder> {

    private final List<QuestionAnswer> questionAnswerList;
    private final AppDatabase db;
    private final Context context;
    private final OnFavoriteChangeListener favoriteChangeListener;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public QuestionAnswerAdapter(Context context, List<QuestionAnswer> questionAnswerList, OnFavoriteChangeListener listener) {
        this.questionAnswerList = questionAnswerList;
        this.db = AppDatabase.getDatabase(context);
        this.context = context;
        this.favoriteChangeListener = listener;
        loadFavorites();
    }

    @NonNull
    @Override
    public QuestionAnswerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_question_answer, parent, false);
        return new QuestionAnswerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionAnswerViewHolder holder, int position) {
        QuestionAnswer questionAnswer = questionAnswerList.get(position);

        // Set images for question and answer
        holder.questionImage.setImageResource(questionAnswer.getQuestionImageResId());
        holder.answerImage.setImageResource(questionAnswer.getAnswerImageResId());

        // Set visibility for answer section
        holder.answerImage.setVisibility(questionAnswer.isAnswerVisible() ? View.VISIBLE : View.GONE);
        holder.hideAnswerButton.setVisibility(questionAnswer.isAnswerVisible() ? View.VISIBLE : View.GONE);
        holder.viewAnswerButton.setVisibility(questionAnswer.isAnswerVisible() ? View.GONE : View.VISIBLE);

        // Set favorite button icon based on favorite status
        holder.favoriteButton.setImageResource(
                questionAnswer.isFavorite() ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_border);

        // Answer visibility toggle
        holder.viewAnswerButton.setOnClickListener(v -> {
            questionAnswer.setAnswerVisible(true);
            notifyItemChanged(position);
        });

        holder.hideAnswerButton.setOnClickListener(v -> {
            questionAnswer.setAnswerVisible(false);
            notifyItemChanged(position);
        });

        // Favorite button toggle
        holder.favoriteButton.setOnClickListener(v -> {
            boolean newFavoriteStatus = !questionAnswer.isFavorite();
            questionAnswer.setFavorite(newFavoriteStatus);
            holder.favoriteButton.setImageResource(newFavoriteStatus ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_border);

            String message = newFavoriteStatus ? "Added to favorites" : "Removed from favorites";
            Toast.makeText(v.getContext(), message, Toast.LENGTH_SHORT).show();

            if (newFavoriteStatus) {
                addToFavorites(questionAnswer);
            } else {
                removeFromFavorites(questionAnswer);
            }
        });
    }

    @Override
    public int getItemCount() {
        return questionAnswerList.size();
    }

    // Method to update data in the adapter
    public void updateData(List<QuestionAnswer> newQuestionAnswerList) {
        // Calculate the difference between the current and new data sets
        int oldSize = questionAnswerList.size();
        int newSize = newQuestionAnswerList.size();

        // Clear the old data and add the new data
        questionAnswerList.clear();
        questionAnswerList.addAll(newQuestionAnswerList);

        // Notify the adapter of what has changed
        if (newSize > oldSize) {
            // New items have been added
            notifyItemRangeInserted(oldSize, newSize - oldSize);
        } else if (newSize < oldSize) {
            // Items have been removed
            notifyItemRangeRemoved(newSize, oldSize - newSize);
        } else {
            // Data set has changed but size remains the same
            notifyItemRangeChanged(0, newSize);
        }
    }


    // ViewHolder class
    static class QuestionAnswerViewHolder extends RecyclerView.ViewHolder {
        ImageView questionImage, answerImage;
        Button viewAnswerButton, hideAnswerButton;
        ImageButton favoriteButton;

        public QuestionAnswerViewHolder(@NonNull View itemView) {
            super(itemView);
            questionImage = itemView.findViewById(R.id.question_image);
            answerImage = itemView.findViewById(R.id.answer_image);
            viewAnswerButton = itemView.findViewById(R.id.view_answer_button);
            hideAnswerButton = itemView.findViewById(R.id.hide_answer_button);
            favoriteButton = itemView.findViewById(R.id.button_favorite);
        }
    }

    // Add to favorites in the database
    private void addToFavorites(QuestionAnswer questionAnswer) {
        executor.execute(() -> db.favoriteQuestionDao().insert(
                new FavoriteQuestion(questionAnswer.getQuestionImageResId(), questionAnswer.getAnswerImageResId())
        ));
    }

    // Remove from favorites in the database
    private void removeFromFavorites(QuestionAnswer questionAnswer) {
        executor.execute(() -> {
            db.favoriteQuestionDao().deleteByImageResIds(questionAnswer.getQuestionImageResId(), questionAnswer.getAnswerImageResId());
            new Handler(Looper.getMainLooper()).post(() -> {
                if (favoriteChangeListener != null) {
                    favoriteChangeListener.onFavoriteChanged();
                }
            });
        });
    }

    // Load favorites from the database
    private void loadFavorites() {
        executor.execute(() -> {
            List<FavoriteQuestion> favorites = db.favoriteQuestionDao().getAllFavorites();
            for (FavoriteQuestion favorite : favorites) {
                for (QuestionAnswer questionAnswer : questionAnswerList) {
                    if (questionAnswer.getQuestionImageResId() == favorite.questionImageResId) {
                        questionAnswer.setFavorite(true);
                        break;
                    }
                }
            }
            new Handler(Looper.getMainLooper()).post(this::notifyDataSetChanged);
        });
    }

    // Interface for favorite change listener
    public interface OnFavoriteChangeListener {
        void onFavoriteChanged();
    }
}
