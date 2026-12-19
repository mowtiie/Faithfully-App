package com.mowtiie.faithfully.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.mowtiie.faithfully.R;

/** The closable note above the chapters, from settings/home.lettersBanner. Empty when there is no text. */
public class LettersBannerAdapter extends RecyclerView.Adapter<LettersBannerAdapter.BannerViewHolder> {

    public interface OnCloseListener {
        void onClose(String message);
    }

    private final OnCloseListener listener;
    @Nullable private String message;

    public LettersBannerAdapter(OnCloseListener listener) {
        this.listener = listener;
    }

    public void setMessage(@Nullable String newMessage) {
        boolean had = message != null;
        boolean has = newMessage != null;
        message = newMessage;
        if (had && has) notifyItemChanged(0);
        else if (has) notifyItemInserted(0);
        else if (had) notifyItemRemoved(0);
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_letters_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        holder.tvMessage.setText(message);
        holder.btnClose.setOnClickListener(v -> {
            String closed = message;
            setMessage(null);
            if (closed != null) listener.onClose(closed);
        });
    }

    @Override
    public int getItemCount() {
        return message == null ? 0 : 1;
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        final TextView tvMessage;
        final View btnClose;

        BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMessage = itemView.findViewById(R.id.tv_letters_banner);
            btnClose = itemView.findViewById(R.id.btn_letters_banner_close);
        }
    }
}
