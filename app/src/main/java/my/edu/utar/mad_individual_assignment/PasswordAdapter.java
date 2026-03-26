package my.edu.utar.mad_individual_assignment;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PasswordAdapter extends RecyclerView.Adapter<PasswordAdapter.ViewHolder> {
    private List<PasswordEntry> entries;
    private final Context context;

    public PasswordAdapter(Context context, List<PasswordEntry> entries) {
        this.context = context;
        this.entries = entries;
    }

    public void setEntries(List<PasswordEntry> entries) {
        this.entries = entries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_password, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PasswordEntry entry = entries.get(position);
        holder.textSite.setText(entry.getSiteName());
        holder.textUser.setText(entry.getUsername());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PasswordActivity.class);
            intent.putExtra("ENTRY", entry);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textSite, textUser;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textSite = itemView.findViewById(R.id.textSite);
            textUser = itemView.findViewById(R.id.textUser);
        }
    }
}